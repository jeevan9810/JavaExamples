/**
 * TicketBookingSystem - Comprehensive ticket booking system demonstrating multithreading concepts
 * 
 * This program demonstrates:
 * - Thread pools for handling concurrent bookings
 * - Synchronization for seat management
 * - Producer-consumer pattern for booking requests
 * - Atomic operations for counters
 * - BlockingQueue for request processing
 * - CountDownLatch for system initialization
 * - CyclicBarrier for batch processing
 * - Thread-safe collections
 * - Lock and Condition for advanced synchronization
 */

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class TicketBookingSystem {
    
    // System components
    private final Map<String, Show> shows = new ConcurrentHashMap<>();
    private final AtomicLong bookingCounter = new AtomicLong(0);
    private final ExecutorService bookingExecutor;
    private final ExecutorService processingExecutor;
    private final BlockingQueue<BookingRequest> requestQueue;
    private final Map<String, AtomicInteger> showBookings = new ConcurrentHashMap<>();
    
    // Synchronization primitives
    private final Lock systemLock = new ReentrantLock();
    private final Condition bookingCondition = systemLock.newCondition();
    private volatile boolean systemRunning = true;
    
    public TicketBookingSystem(int bookingThreads, int processingThreads) {
        this.bookingExecutor = Executors.newFixedThreadPool(bookingThreads);
        this.processingExecutor = Executors.newFixedThreadPool(processingThreads);
        this.requestQueue = new LinkedBlockingQueue<>(1000);
        
        initializeShows();
        startProcessing();
    }
    
    // Initialize sample shows
    private void initializeShows() {
        shows.put("MOVIE1", new Show("Movie 1", 100));
        shows.put("MOVIE2", new Show("Movie 2", 80));
        shows.put("CONCERT1", new Show("Concert 1", 200));
        shows.put("PLAY1", new Show("Play 1", 50));
        
        for (String showId : shows.keySet()) {
            showBookings.put(showId, new AtomicInteger(0));
        }
        
        System.out.println("Initialized " + shows.size() + " shows");
    }
    
    // Start processing booking requests
    private void startProcessing() {
        for (int i = 0; i < 3; i++) {
            processingExecutor.submit(new BookingProcessor());
        }
        System.out.println("Started booking processors");
    }
    
    // Submit booking request
    public Future<BookingResult> submitBooking(BookingRequest request) {
        return bookingExecutor.submit(() -> {
            try {
                requestQueue.put(request);
                return processBooking(request);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new BookingResult(request.getBookingId(), false, 
                                     "Booking interrupted", null);
            }
        });
    }
    
    // Process individual booking
    private BookingResult processBooking(BookingRequest request) {
        Show show = shows.get(request.getShowId());
        if (show == null) {
            return new BookingResult(request.getBookingId(), false, 
                                 "Show not found", null);
        }
        
        // Try to book seats atomically
        List<Integer> bookedSeats = show.bookSeats(request.getSeats());
        
        if (bookedSeats.isEmpty()) {
            return new BookingResult(request.getBookingId(), false, 
                                 "Seats not available", null);
        }
        
        // Update booking counter
        long bookingId = bookingCounter.incrementAndGet();
        showBookings.get(request.getShowId()).incrementAndGet();
        
        Booking booking = new Booking(bookingId, request.getShowId(), 
                                   request.getUserId(), bookedSeats);
        
        // Signal booking completed
        systemLock.lock();
        try {
            bookingCondition.signalAll();
        } finally {
            systemLock.unlock();
        }
        
        return new BookingResult(bookingId, true, "Booking successful", booking);
    }
    
    // Batch booking with CyclicBarrier
    public Future<List<BookingResult>> submitBatchBooking(List<BookingRequest> requests) {
        return bookingExecutor.submit(() -> {
            CyclicBarrier barrier = new CyclicBarrier(requests.size());
            List<BookingResult> results = new CopyOnWriteArrayList<>();
            CountDownLatch completionLatch = new CountDownLatch(requests.size());
            
            for (BookingRequest request : requests) {
                bookingExecutor.submit(() -> {
                    try {
                        BookingResult result = processBooking(request);
                        results.add(result);
                    } finally {
                        completionLatch.countDown();
                        try {
                            barrier.await();
                        } catch (Exception e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                });
            }
            
            try {
                completionLatch.await(10, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            return new ArrayList<>(results);
        });
    }
    
    // Get system statistics
    public SystemStats getSystemStats() {
        Map<String, ShowStats> showStats = new HashMap<>();
        
        for (Map.Entry<String, Show> entry : shows.entrySet()) {
            String showId = entry.getKey();
            Show show = entry.getValue();
            int bookings = showBookings.get(showId).get();
            
            showStats.put(showId, new ShowStats(
                show.getName(),
                show.getTotalSeats(),
                show.getAvailableSeats(),
                bookings
            ));
        }
        
        return new SystemStats(
            bookingCounter.get(),
            requestQueue.size(),
            showStats
        );
    }
    
    // Wait for booking completion
    public void waitForBookings(int count, long timeout, TimeUnit unit) 
            throws InterruptedException {
        systemLock.lock();
        try {
            long targetBookings = bookingCounter.get() + count;
            while (bookingCounter.get() < targetBookings && systemRunning) {
                if (!bookingCondition.await(timeout, unit)) {
                    break;
                }
            }
        } finally {
            systemLock.unlock();
        }
    }
    
    // Shutdown system
    public void shutdown() {
        systemRunning = false;
        
        try {
            // Stop accepting new requests
            bookingExecutor.shutdown();
            processingExecutor.shutdown();
            
            // Wait for completion
            if (!bookingExecutor.awaitTermination(30, TimeUnit.SECONDS)) {
                bookingExecutor.shutdownNow();
            }
            
            if (!processingExecutor.awaitTermination(30, TimeUnit.SECONDS)) {
                processingExecutor.shutdownNow();
            }
            
        } catch (InterruptedException e) {
            bookingExecutor.shutdownNow();
            processingExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Ticket booking system shutdown completed");
    }
    
    // Inner classes
    private class BookingProcessor implements Runnable {
        @Override
        public void run() {
            while (systemRunning) {
                try {
                    BookingRequest request = requestQueue.take();
                    if (request != null) {
                        processBooking(request);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
    
    // Show class with thread-safe seat management
    static class Show {
        private final String name;
        private final int totalSeats;
        private final BitSet bookedSeats;
        private final AtomicInteger availableSeats;
        private final Lock seatLock = new ReentrantLock();
        
        public Show(String name, int totalSeats) {
            this.name = name;
            this.totalSeats = totalSeats;
            this.bookedSeats = new BitSet(totalSeats);
            this.availableSeats = new AtomicInteger(totalSeats);
        }
        
        public List<Integer> bookSeats(List<Integer> requestedSeats) {
            seatLock.lock();
            try {
                List<Integer> confirmedSeats = new ArrayList<>();
                
                for (int seat : requestedSeats) {
                    if (seat < 1 || seat > totalSeats) {
                        continue; // Invalid seat number
                    }
                    
                    if (!bookedSeats.get(seat - 1)) {
                        bookedSeats.set(seat - 1);
                        confirmedSeats.add(seat);
                        availableSeats.decrementAndGet();
                    }
                }
                
                return confirmedSeats;
            } finally {
                seatLock.unlock();
            }
        }
        
        public String getName() { return name; }
        public int getTotalSeats() { return totalSeats; }
        public int getAvailableSeats() { return availableSeats.get(); }
    }
    
    // Data classes
    static class BookingRequest {
        private final String bookingId;
        private final String showId;
        private final String userId;
        private final List<Integer> seats;
        private final long timestamp;
        
        public BookingRequest(String showId, String userId, List<Integer> seats) {
            this.bookingId = UUID.randomUUID().toString();
            this.showId = showId;
            this.userId = userId;
            this.seats = new ArrayList<>(seats);
            this.timestamp = System.currentTimeMillis();
        }
        
        // Getters
        public String getBookingId() { return bookingId; }
        public String getShowId() { return showId; }
        public String getUserId() { return userId; }
        public List<Integer> getSeats() { return seats; }
        public long getTimestamp() { return timestamp; }
    }
    
    static class Booking {
        private final long bookingId;
        private final String showId;
        private final String userId;
        private final List<Integer> seats;
        private final long timestamp;
        
        public Booking(long bookingId, String showId, String userId, List<Integer> seats) {
            this.bookingId = bookingId;
            this.showId = showId;
            this.userId = userId;
            this.seats = new ArrayList<>(seats);
            this.timestamp = System.currentTimeMillis();
        }
        
        // Getters
        public long getBookingId() { return bookingId; }
        public String getShowId() { return showId; }
        public String getUserId() { return userId; }
        public List<Integer> getSeats() { return seats; }
        public long getTimestamp() { return timestamp; }
        
        @Override
        public String toString() {
            return String.format("Booking[id=%d, show=%s, user=%s, seats=%s]",
                               bookingId, showId, userId, seats);
        }
    }
    
    static class BookingResult {
        private final long bookingId;
        private final boolean success;
        private final String message;
        private final Booking booking;
        
        public BookingResult(long bookingId, boolean success, String message, Booking booking) {
            this.bookingId = bookingId;
            this.success = success;
            this.message = message;
            this.booking = booking;
        }
        
        // Getters
        public long getBookingId() { return bookingId; }
        public boolean isSuccess() { return success; }
        public String getMessage() { return message; }
        public Booking getBooking() { return booking; }
        
        @Override
        public String toString() {
            if (success) {
                return String.format("SUCCESS: %s (ID: %d)", message, bookingId);
            } else {
                return String.format("FAILED: %s", message);
            }
        }
    }
    
    static class SystemStats {
        private final long totalBookings;
        private final int pendingRequests;
        private final Map<String, ShowStats> showStats;
        
        public SystemStats(long totalBookings, int pendingRequests, 
                         Map<String, ShowStats> showStats) {
            this.totalBookings = totalBookings;
            this.pendingRequests = pendingRequests;
            this.showStats = new HashMap<>(showStats);
        }
        
        // Getters
        public long getTotalBookings() { return totalBookings; }
        public int getPendingRequests() { return pendingRequests; }
        public Map<String, ShowStats> getShowStats() { return showStats; }
        
        public void display() {
            System.out.println("\n=== System Statistics ===");
            System.out.println("Total Bookings: " + totalBookings);
            System.out.println("Pending Requests: " + pendingRequests);
            System.out.println("\nShow Statistics:");
            
            for (ShowStats stats : showStats.values()) {
                System.out.printf("  %s: %d/%d seats available, %d bookings%n",
                               stats.getShowName(), stats.getAvailableSeats(),
                               stats.getTotalSeats(), stats.getBookings());
            }
            System.out.println("========================\n");
        }
    }
    
    static class ShowStats {
        private final String showName;
        private final int totalSeats;
        private final int availableSeats;
        private final int bookings;
        
        public ShowStats(String showName, int totalSeats, int availableSeats, int bookings) {
            this.showName = showName;
            this.totalSeats = totalSeats;
            this.availableSeats = availableSeats;
            this.bookings = bookings;
        }
        
        // Getters
        public String getShowName() { return showName; }
        public int getTotalSeats() { return totalSeats; }
        public int getAvailableSeats() { return availableSeats; }
        public int getBookings() { return bookings; }
    }
    
    // Main method for demonstration
    public static void main(String[] args) {
        System.out.println("=== Ticket Booking System Demo ===\n");
        
        // Create booking system
        TicketBookingSystem system = new TicketBookingSystem(5, 3);
        
        // Demonstrate individual bookings
        demonstrateIndividualBookings(system);
        
        // Demonstrate batch bookings
        demonstrateBatchBookings(system);
        
        // Demonstrate concurrent bookings
        demonstrateConcurrentBookings(system);
        
        // Show system statistics
        system.getSystemStats().display();
        
        // Shutdown
        system.shutdown();
    }
    
    private static void demonstrateIndividualBookings(TicketBookingSystem system) {
        System.out.println("--- Individual Bookings ---");
        
        List<Future<BookingResult>> futures = new ArrayList<>();
        
        // Submit individual booking requests
        futures.add(system.submitBooking(new BookingRequest("MOVIE1", "user1", 
                                                       Arrays.asList(1, 2, 3))));
        futures.add(system.submitBooking(new BookingRequest("MOVIE1", "user2", 
                                                       Arrays.asList(4, 5, 6))));
        futures.add(system.submitBooking(new BookingRequest("CONCERT1", "user3", 
                                                       Arrays.asList(1, 2, 3, 4))));
        
        // Wait for results
        for (Future<BookingResult> future : futures) {
            try {
                BookingResult result = future.get(5, TimeUnit.SECONDS);
                System.out.println("Booking: " + result);
            } catch (Exception e) {
                System.out.println("Booking failed: " + e.getMessage());
            }
        }
        
        System.out.println();
    }
    
    private static void demonstrateBatchBookings(TicketBookingSystem system) {
        System.out.println("--- Batch Bookings ---");
        
        List<BookingRequest> batchRequests = Arrays.asList(
            new BookingRequest("MOVIE2", "user4", Arrays.asList(1, 2)),
            new BookingRequest("MOVIE2", "user5", Arrays.asList(3, 4)),
            new BookingRequest("PLAY1", "user6", Arrays.asList(1, 2, 3))
        );
        
        try {
            Future<List<BookingResult>> batchFuture = 
                system.submitBatchBooking(batchRequests);
            
            List<BookingResult> results = batchFuture.get(10, TimeUnit.SECONDS);
            
            System.out.println("Batch booking results:");
            for (BookingResult result : results) {
                System.out.println("  " + result);
            }
            
        } catch (Exception e) {
            System.out.println("Batch booking failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    private static void demonstrateConcurrentBookings(TicketBookingSystem system) {
        System.out.println("--- Concurrent Bookings ---");
        
        // Create multiple threads submitting bookings simultaneously
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch completionLatch = new CountDownLatch(10);
        List<Future<BookingResult>> concurrentFutures = new CopyOnWriteArrayList<>();
        
        for (int i = 0; i < 10; i++) {
            final int userId = i;
            Thread thread = new Thread(() -> {
                try {
                    startLatch.await(); // Wait for start signal
                    
                    // Submit booking
                    BookingRequest request = new BookingRequest(
                        "CONCERT1", 
                        "user" + userId,
                        Arrays.asList(userId + 1, userId + 2)
                    );
                    
                    Future<BookingResult> future = system.submitBooking(request);
                    concurrentFutures.add(future);
                    
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    completionLatch.countDown();
                }
            });
            thread.start();
        }
        
        // Start all threads simultaneously
        startLatch.countDown();
        
        // Wait for all threads to submit
        try {
            completionLatch.await(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        // Get results
        System.out.println("Concurrent booking results:");
        for (Future<BookingResult> future : concurrentFutures) {
            try {
                BookingResult result = future.get(5, TimeUnit.SECONDS);
                System.out.println("  " + result);
            } catch (Exception e) {
                System.out.println("  Booking failed: " + e.getMessage());
            }
        }
        
        System.out.println();
    }
}
