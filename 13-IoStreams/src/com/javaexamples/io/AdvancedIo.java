/**
 * AdvancedIo - Advanced I/O and Stream concepts
 * 
 * This program demonstrates:
 * - NIO.2 channels and buffers
 * - Asynchronous I/O
 * - Memory-mapped files
 * - Directory watching (WatchService)
 * - Custom stream processing
 * - Large file processing
 * - Network I/O basics
 * - Compression and decompression
 */

import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.zip.*;

public class AdvancedIo {
    
    public static void main(String[] args) {
        System.out.println("=== Advanced I/O ===\n");
        
        // Demonstrate NIO.2 channels
        demonstrateNioChannels();
        
        // Demonstrate asynchronous I/O
        demonstrateAsyncIO();
        
        // Demonstrate memory-mapped files
        demonstrateMemoryMappedFiles();
        
        // Demonstrate directory watching
        demonstrateDirectoryWatching();
        
        // Demonstrate custom stream processing
        demonstrateCustomStreamProcessing();
        
        // Demonstrate large file processing
        demonstrateLargeFileProcessing();
        
        // Demonstrate network I/O
        demonstrateNetworkIO();
        
        // Demonstrate compression
        demonstrateCompression();
        
        System.out.println("Advanced I/O demonstration completed!");
    }
    
    // Demonstrate NIO.2 channels
    private static void demonstrateNioChannels() {
        System.out.println("--- NIO.2 Channels ---");
        
        try {
            // File channel for reading/writing
            String fileName = "channel_test.txt";
            String content = "Hello, NIO.2 Channels!\nThis is a test file for channel operations.";
            
            // Write using FileChannel
            try (FileChannel writeChannel = FileChannel.open(
                    Paths.get(fileName), 
                    StandardOpenOption.CREATE, 
                    StandardOpenOption.WRITE)) {
                
                ByteBuffer buffer = ByteBuffer.wrap(content.getBytes(StandardCharsets.UTF_8));
                writeChannel.write(buffer);
                System.out.println("Written " + buffer.limit() + " bytes using FileChannel");
            }
            
            // Read using FileChannel
            try (FileChannel readChannel = FileChannel.open(Paths.get(fileName))) {
                ByteBuffer buffer = ByteBuffer.allocate((int) readChannel.size());
                readChannel.read(buffer);
                buffer.flip();
                
                byte[] bytesRead = new byte[buffer.limit()];
                buffer.get(bytesRead);
                String readContent = new String(bytesRead, StandardCharsets.UTF_8);
                System.out.println("Read using FileChannel: " + readContent);
            }
            
            // Seek and read
            try (FileChannel seekChannel = FileChannel.open(Paths.get(fileName))) {
                ByteBuffer buffer = ByteBuffer.allocate(10);
                seekChannel.position(content.indexOf("Channels") + 1);
                seekChannel.read(buffer);
                buffer.flip();
                
                byte[] seekedBytes = new byte[buffer.limit()];
                buffer.get(seekedBytes);
                String seekedContent = new String(seekedBytes, StandardCharsets.UTF_8);
                System.out.println("Seeked content: " + seekedContent);
            }
            
        } catch (IOException e) {
            System.out.println("Channel operations error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate asynchronous I/O
    private static void demonstrateAsyncIO() {
        System.out.println("--- Asynchronous I/O ---");
        
        try {
            String fileName = "async_test.txt";
            String content = "Asynchronous I/O test content";
            
            // Asynchronous file channel
            try (AsynchronousFileChannel asyncChannel = AsynchronousFileChannel.open(
                    Paths.get(fileName), 
                    StandardOpenOption.CREATE, 
                    StandardOpenOption.WRITE)) {
                
                ByteBuffer buffer = ByteBuffer.wrap(content.getBytes(StandardCharsets.UTF_8));
                Future<Integer> writeResult = asyncChannel.write(buffer);
                
                System.out.println("Async write initiated");
                
                // Do other work while writing
                for (int i = 0; i < 5; i++) {
                    System.out.println("  Doing other work... " + (i + 1));
                    Thread.sleep(100);
                }
                
                // Get result
                Integer bytesWritten = writeResult.get();
                System.out.println("Async write completed: " + bytesWritten + " bytes");
            }
            
            // Asynchronous file reading
            try (AsynchronousFileChannel readChannel = AsynchronousFileChannel.open(Paths.get(fileName))) {
                
                ByteBuffer buffer = ByteBuffer.allocate((int) readChannel.size());
                Future<Integer> readResult = readChannel.read(buffer);
                
                Integer bytesRead = readResult.get();
                buffer.flip();
                
                byte[] readBytes = new byte[bytesRead];
                buffer.get(readBytes);
                String readContent = new String(readBytes, StandardCharsets.UTF_8);
                
                System.out.println("Async read completed: " + readContent);
            }
            
        } catch (IOException | InterruptedException e) {
            System.out.println("Async I/O error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate memory-mapped files
    private static void demonstrateMemoryMappedFiles() {
        System.out.println("--- Memory-Mapped Files ---");
        
        try {
            String fileName = "mmap_test.txt";
            String content = "Memory-mapped file content\nThis demonstrates memory-mapped I/O.";
            
            // Write content to file first
            Files.write(Paths.get(fileName), content.getBytes(StandardCharsets.UTF_8));
            
            // Memory-mapped file for reading
            try (FileChannel channel = FileChannel.open(Paths.get(fileName))) {
                MappedByteBuffer mappedBuffer = channel.map(
                    FileChannel.MapMode.READ_ONLY, 
                    0, 
                    channel.size());
                
                System.out.println("Memory-mapped buffer created");
                System.out.println("Buffer capacity: " + mappedBuffer.capacity());
                System.out.println("Buffer limit: " + mappedBuffer.limit());
                
                // Read from memory-mapped buffer
                StringBuilder sb = new StringBuilder();
                while (mappedBuffer.hasRemaining()) {
                    sb.append((char) mappedBuffer.get());
                }
                
                System.out.println("Content from memory-mapped file: " + sb.toString());
                
                // Demonstrate random access
                int position = content.indexOf("memory") + 1;
                if (position < mappedBuffer.limit()) {
                    mappedBuffer.position(position);
                    byte[] bytes = new byte[6];
                    mappedBuffer.get(bytes);
                    String word = new String(bytes, StandardCharsets.UTF_8);
                    System.out.println("Random access word: " + word);
                }
            }
            
        } catch (IOException e) {
            System.out.println("Memory-mapped file error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate directory watching
    private static void demonstrateDirectoryWatching() {
        System.out.println("--- Directory Watching ---");
        
        try {
            Path watchDir = Paths.get(".");
            WatchService watchService = FileSystems.getDefault().newWatchService();
            
            // Register for directory events
            watchDir.register(watchService, watchDir, 
                StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_DELETE,
                StandardWatchEventKinds.ENTRY_MODIFY);
            
            System.out.println("Watching directory: " + watchDir.toAbsolutePath());
            System.out.println("Create a new file to see events (or wait for existing ones)...");
            
            // Watch for events
            for (int i = 0; i < 10; i++) {
                WatchKey key = watchService.poll(2, TimeUnit.SECONDS);
                
                if (key != null) {
                    for (WatchEvent<?> event : key.pollEvents()) {
                        WatchEvent.Kind<?> kind = event.kind();
                        Path filename = event.context();
                        
                        System.out.println("Event: " + kind + " - " + filename);
                    }
                } else {
                    System.out.println("No events in last 2 seconds");
                }
            }
            
            watchService.close();
            
        } catch (IOException | InterruptedException e) {
            System.out.println("Directory watching error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate custom stream processing
    private static void demonstrateCustomStreamProcessing() {
        System.out.println("--- Custom Stream Processing ---");
        
        // Custom spliterator
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        CustomSpliterator<Integer> spliterator = new CustomSpliterator<>(numbers);
        
        Stream<Integer> customStream = StreamSupport.stream(spliterator, false);
        List<Integer> result = customStream
            .map(n -> n * 2)
            .collect(Collectors.toList());
        
        System.out.println("Custom stream processing: " + result);
        
        // Custom collector
        List<String> words = Arrays.asList("custom", "stream", "processing");
        String joined = words.stream()
            .collect(CustomCollector.joining("-"));
        
        System.out.println("Custom collector result: " + joined);
        
        // Stream builder
        Stream.Builder<String> builder = Stream.builder();
        builder.add("Stream");
        builder.add("Builder");
        builder.add("Example");
        
        Stream<String> builtStream = builder.build();
        System.out.println("Built stream: " + builtStream.collect(Collectors.toList()));
        
        System.out.println();
    }
    
    // Demonstrate large file processing
    private static void demonstrateLargeFileProcessing() {
        System.out.println("--- Large File Processing ---");
        
        try {
            // Create a large test file
            String fileName = "large_file.txt";
            List<String> lines = new ArrayList<>();
            
            // Generate test data
            for (int i = 1; i <= 10000; i++) {
                lines.add("Line " + i + ": This is a test line for large file processing demonstration.");
            }
            
            // Write large file
            Files.write(Paths.get(fileName), lines, StandardCharsets.UTF_8);
            System.out.println("Created large file with " + lines.size() + " lines");
            
            // Process large file with stream (memory efficient)
            long startTime = System.currentTimeMillis();
            
            try (Stream<String> stream = Files.lines(Paths.get(fileName))) {
                long lineCount = stream
                    .filter(line -> line.contains("test"))
                    .count();
                
                System.out.println("Lines containing 'test': " + lineCount);
            }
            
            long streamTime = System.currentTimeMillis() - startTime;
            
            // Process with buffered reader
            startTime = System.currentTimeMillis();
            long bufferedCount = 0;
            
            try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.contains("test")) {
                        bufferedCount++;
                    }
                }
            }
            
            long bufferedTime = System.currentTimeMillis() - startTime;
            
            System.out.println("Stream processing time: " + streamTime + "ms");
            System.out.println("Buffered processing time: " + bufferedTime + "ms");
            
            // Clean up
            Files.deleteIfExists(Paths.get(fileName));
            
        } catch (IOException e) {
            System.out.println("Large file processing error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate network I/O
    private static void demonstrateNetworkIO() {
        System.out.println("--- Network I/O ---");
        
        try {
            // Simple HTTP client using traditional I/O
            String url = "http://httpbin.org/get";
            
            // Using URLConnection
            URLConnection connection = new URL(url).openConnection();
            connection.setRequestProperty("User-Agent", "Java AdvancedIO Demo");
            
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()))) {
                
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println("HTTP Response: " + line);
                }
            }
            
            // Using NIO.2 for non-blocking I/O
            SocketChannel socketChannel = SocketChannel.open();
            socketChannel.connect(new InetSocketAddress("httpbin.org", 80));
            
            // Simple HTTP GET request
            String request = "GET /get HTTP/1.1\r\n" +
                              "Host: httpbin.org\r\n" +
                              "User-Agent: Java AdvancedIO Demo\r\n" +
                              "\r\n";
            
            ByteBuffer requestBuffer = ByteBuffer.wrap(request.getBytes());
            socketChannel.write(requestBuffer);
            
            // Read response
            ByteBuffer responseBuffer = ByteBuffer.allocate(1024);
            socketChannel.read(responseBuffer);
            responseBuffer.flip();
            
            byte[] responseBytes = new byte[responseBuffer.limit()];
            responseBuffer.get(responseBytes);
            String response = new String(responseBytes, StandardCharsets.UTF_8);
            
            System.out.println("Network response: " + response.substring(0, Math.min(100, response.length())));
            
            socketChannel.close();
            
        } catch (IOException e) {
            System.out.println("Network I/O error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate compression
    private static void demonstrateCompression() {
        System.out.println("--- Compression ---");
        
        try {
            String content = "This is a test string for compression demonstration.\n".repeat(100);
            String fileName = "compression_test.txt";
            String compressedFile = fileName + ".zip";
            
            // Write original file
            Files.write(Paths.get(fileName), content.getBytes(StandardCharsets.UTF_8));
            
            // Compress file
            try (FileOutputStream fos = new FileOutputStream(compressedFile);
                 ZipOutputStream zos = new ZipOutputStream(fos)) {
                
                ZipEntry entry = new ZipEntry(fileName);
                zos.putEntry(entry);
                
                try (BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(zos, StandardCharsets.UTF_8))) {
                    
                    writer.write(content);
                }
                
                zos.closeEntry();
            }
            
            long originalSize = Files.size(Paths.get(fileName));
            long compressedSize = Files.size(Paths.get(compressedFile));
            
            System.out.println("Original file size: " + originalSize + " bytes");
            System.out.println("Compressed file size: " + compressedSize + " bytes");
            System.out.println("Compression ratio: " + 
                             String.format("%.2f", (double) compressedSize / originalSize));
            
            // Decompress file
            try (ZipFile zipFile = new ZipFile(compressedFile);
                 ZipInputStream zis = new ZipInputStream(
                        new BufferedInputStream(new FileInputStream(compressedFile)))) {
                
                ZipEntry entry = zis.getNextEntry();
                if (entry != null && entry.getName().equals(fileName)) {
                    try (BufferedReader reader = new BufferedReader(
                            new InputStreamReader(zis, StandardCharsets.UTF_8))) {
                        
                        String line;
                        int lineCount = 0;
                        while ((line = reader.readLine()) != null && lineCount < 3) {
                            System.out.println("Decompressed line " + (++lineCount) + ": " + line);
                        }
                    }
                }
            }
            
            // Clean up
            Files.deleteIfExists(Paths.get(fileName));
            Files.deleteIfExists(Paths.get(compressedFile));
            
        } catch (IOException e) {
            System.out.println("Compression error: " + e.getMessage());
        }
        
        System.out.println();
    }
}

// Custom spliterator
class CustomSpliterator<T> implements Spliterator<T> {
    private final List<T> list;
    private int current;
    
    public CustomSpliterator(List<T> list) {
        this.list = list;
        this.current = 0;
    }
    
    @Override
    public boolean tryAdvance(Consumer<? super T> action) {
        if (current < list.size()) {
            action.accept(list.get(current++));
            return true;
        }
        return false;
    }
    
    @Override
    public Spliterator<T> trySplit() {
        int remaining = list.size() - current;
        if (remaining <= 1) {
            return null;
        }
        
        int splitPos = current + remaining / 2;
        CustomSpliterator<T> splitSpliterator = new CustomSpliterator<>(
            list.subList(splitPos, list.size()));
        
        current = splitPos;
        return splitSpliterator;
    }
    
    @Override
    public long estimateSize() {
        return list.size() - current;
    }
    
    @Override
    public int characteristics() {
        return Spliterator.ORDERED | Spliterator.SIZED;
    }
    
    @Override
    public void forEachRemaining(Consumer<? super T> action) {
        while (current < list.size()) {
            action.accept(list.get(current++));
        }
    }
}

// Custom collector
class CustomCollector {
    
    public static Collector<String, ?, String> joining(String delimiter) {
        return Collector.of(
            StringBuilder::new,
            (sb, str) -> {
                if (sb.length() > 0) {
                    sb.append(delimiter);
                }
                sb.append(str);
            },
            StringBuilder::append,
            StringBuilder::toString
        );
    }
}
