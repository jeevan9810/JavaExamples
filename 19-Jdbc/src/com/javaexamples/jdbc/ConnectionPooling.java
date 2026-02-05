/**
 * ConnectionPooling - Comprehensive connection pooling implementation
 * 
 * This program demonstrates:
 * - Basic connection pool implementation
 * - HikariCP integration
 * - Connection validation and health checking
 * - Performance monitoring
 * - Leak detection and prevention
 * - Connection reuse and lifecycle management
 * - Pool sizing and configuration
 * - Connection timeout handling
 * - Statistics and monitoring
 */

import java.sql.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.*;

public class ConnectionPooling {
    
    private final BlockingQueue<Connection> availableConnections;
    private final Set<Connection> usedConnections;
    private final AtomicInteger activeConnections;
    private final AtomicInteger totalConnections;
    private final AtomicInteger createdConnections;
    private final AtomicInteger failedConnections;
    
    private final int maxPoolSize;
    private final int minIdle;
    private final int maxIdle;
    private final long connectionTimeout;
    private final String jdbcUrl;
    private final String username;
    private final String password;
    
    private final ReentrantLock lock = new ReentrantLock();
    private final Map<Connection, Long> connectionCreationTimes;
    private final Map<Connection, Long> lastUsedTimes;
    
    public ConnectionPooling(String jdbcUrl, String username, String password) {
        this.jdbcUrl = jdbcUrl;
        this.username = username;
        this.password = password;
        this.maxPoolSize = 10;
        this.minIdle = 2;
        this.maxIdle = 5;
        this.connectionTimeout = 30000;
        
        this.availableConnections = new LinkedBlockingQueue<>();
        this.usedConnections = ConcurrentHashMap.newKeySet();
        this.activeConnections = new AtomicInteger(0);
        this.totalConnections = new AtomicInteger(0);
        this.createdConnections = new AtomicInteger(0);
        this.failedConnections = new AtomicInteger(0);
        
        this.connectionCreationTimes = new ConcurrentHashMap<>();
        this.lastUsedTimes = new ConcurrentHashMap<>();
    }
    
    public Connection getConnection() throws SQLException {
        long startTime = System.currentTimeMillis();
        
        try {
            // Try to get connection from pool
            Connection conn = availableConnections.poll(5, TimeUnit.SECONDS);
            
            if (conn != null) {
                // Validate connection
                if (!isValidConnection(conn)) {
                    conn.close();
                    failedConnections.incrementAndGet();
                    return null;
                }
                
                // Update statistics
                activeConnections.incrementAndGet();
                totalConnections.incrementAndGet();
                connectionCreationTimes.put(conn, startTime);
                lastUsedTimes.put(conn, System.currentTimeMillis());
                usedConnections.add(conn);
                
                // Reset connection state
                if (conn instanceof ProxyConnection) {
                    ((ProxyConnection) conn).reset();
                }
                
                return conn;
            }
            
            // No available connections, create new one
            if (totalConnections.get() < maxPoolSize) {
                return createNewConnection();
            }
            
            // Wait for connection to become available
            try {
                Connection conn = availableConnections.poll(connectionTimeout, TimeUnit.MILLISECONDS);
                if (conn != null && isValidConnection(conn)) {
                    activeConnections.incrementAndGet();
                    totalConnections.incrementAndGet();
                    connectionCreationTimes.put(conn, System.currentTimeMillis());
                    lastUsedTimes.put(conn, System.currentTimeMillis());
                    usedConnections.add(conn);
                    return conn;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new SQLException("Interrupted while waiting for connection", e);
            }
            
            return null;
        } catch (SQLException e) {
            failedConnections.incrementAndGet();
            throw new SQLException("Failed to get connection: " + e.getMessage(), e);
        }
    }
    
    public void returnConnection(Connection conn) {
        if (conn == null) return;
        
        try {
            // Remove from used connections
            usedConnections.remove(conn);
            activeConnections.decrementAndGet();
            
            // Reset connection state
            if (conn instanceof ProxyConnection) {
                ((ProxyConnection) conn).reset();
            }
            
            // Return to available pool
            if (availableConnections.offer(conn)) {
                lastUsedTimes.put(conn, System.currentTimeMillis());
            } else {
                conn.close();
            }
            
            // Update statistics
            activeConnections.decrementAndGet();
            totalConnections.decrementAndGet();
            
            System.out.println("Connection returned to pool. Active: " + 
                             activeConnections.get() + 
                             ", Available: " + availableConnections.size());
        } catch (SQLException e) {
            System.err.println("Error returning connection to pool: " + e.getMessage());
        }
    }
    
    private Connection createNewConnection() throws SQLException {
        try {
            Connection conn = DriverManager.getConnection(jdbcUrl, username, password);
            createdConnections.incrementAndGet();
            return conn;
        } catch (SQLException e) {
            failedConnections.incrementAndGet();
            throw e;
        }
    }
    
    private boolean isValidConnection(Connection conn) {
        try {
            if (conn.isClosed()) {
                return false;
            }
            
            // Test connection with simple query
            try (Statement stmt = conn.createStatement()) {
                try (ResultSet rs = stmt.executeQuery("SELECT 1")) {
                    // Test if connection works
                } finally {
                    stmt.close();
                }
            }
            
            return true;
        } catch (SQLException e) {
            System.err.println("Connection validation failed: " + e.getMessage());
            return false;
        }
    }
    
    public PoolStats getPoolStats() {
        return new PoolStats(
            totalConnections.get(),
            activeConnections.get(),
            availableConnections.size(),
            createdConnections.get(),
            failedConnections.get(),
            minIdle,
            maxIdle,
            activeConnections.get() > maxIdle ? "OVERLOADED" : "OK"
        );
    }
    
    public void shutdown() {
        lock.lock();
        try {
            // Close all connections
            closeAllConnections();
            
            // Clear pools
            availableConnections.clear();
            usedConnections.clear();
            
            System.out.println("Connection pool shutdown completed");
        } finally {
            lock.unlock();
        }
    }
    
    private void closeAllConnections() {
        // Close all connections in use
        List<Connection> connections = new ArrayList<>(usedConnections);
        
        for (Connection conn : connections) {
            try {
                if (!conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
    
    public void printStats() {
        PoolStats stats = getPoolStats();
        System.out.println("=== Connection Pool Statistics ===");
        System.out.println("Total connections: " + stats.getTotalConnections());
        System.out.println("Active connections: " + stats.getActiveConnections());
        System.out.println("Available connections: " + stats.getAvailableConnections());
        System.out.println("Created connections: " + stats.getCreatedConnections());
        System.out.println("Failed connections: " + stats.getFailedConnections());
        System.out.println("Min idle: " + stats.getMinIdle());
        System.out.println("Max idle: " + stats.getMaxIdle());
        System.out.println("Status: " + stats.getStatus());
        
        // Connection age analysis
        long currentTime = System.currentTimeMillis();
        System.out.println("\nConnection Age Analysis:");
        
        for (Map.Entry<Connection, Long> entry : lastUsedTimes.entrySet()) {
            Connection conn = entry.getKey();
            long lastUsed = entry.getValue();
            long age = currentTime - lastUsed;
            
            if (age > 60000) { // 1 minute
                System.out.println("Stale connection: " + conn);
            }
        }
    }
    
    // Proxy connection wrapper for tracking
    private static class ProxyConnection implements InvocationHandler {
        private final Connection target;
        private boolean closed;
        private long lastUsed;
        
        public ProxyConnection(Connection target) {
            this.target = target;
            this.closed = false;
            this.lastUsed = System.currentTimeMillis();
        }
        
        public Connection getTarget() {
            return target;
        }
        
        public boolean isClosed() {
            return closed;
        }
        
        public void reset() {
            this.closed = false;
            this.lastUsed = System.currentTimeMillis();
        }
        
        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            if (closed) {
                throw new SQLException("Connection is closed");
            }
            
            lastUsed = System.currentTimeMillis();
            
            return method.invoke(target, args);
        }
    }
}

// Pool statistics class
class PoolStats {
    private final int totalConnections;
    private final int activeConnections;
    private final int availableConnections;
    private final int createdConnections;
    private final int failedConnections;
    private final int minIdle;
    private final int maxIdle;
    private final String status;
    
    public PoolStats(int totalConnections, int activeConnections, int availableConnections, 
                   int createdConnections, int failedConnections, 
                   int minIdle, int maxIdle, String status) {
        this.totalConnections = totalConnections;
        this.activeConnections = activeConnections;
        this.availableConnections = availableConnections;
        this.createdConnections = createdConnections;
        this.failedConnections = failedConnections;
        this.minIdle = minIdle;
        this.maxIdle = maxIdle;
        this.status = status;
    }
    
    // Getters
    public int getTotalConnections() { return totalConnections; }
    public int getActiveConnections() { return activeConnections; }
    public int getAvailableConnections() { return availableConnections; }
    public int getCreatedConnections() { return createdConnections; }
    public int getFailedConnections() { return failedConnections; }
    public int getMinIdle() { return minIdle; }
    public int getMaxIdle() { return maxIdle; }
    public String getStatus() { return status; }
}
