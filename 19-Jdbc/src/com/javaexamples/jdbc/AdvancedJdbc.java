/**
 * AdvancedJdbc - Advanced JDBC concepts and patterns
 * 
 * This program demonstrates:
 * - Advanced connection management
 * - Connection pooling with HikariCP
 * - Advanced transaction management
 * - Batch processing optimization
 * - Callable statements and stored procedures
 * - ResultSet optimization
 * - Database metadata analysis
 * - Performance monitoring
 * - Connection failover and retry logic
 * - Database migration patterns
 * - DAO pattern implementation
 */

import java.sql.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.stream.*;

public class AdvancedJdbc {
    
    private static final String DB_URL = "jdbc:h2:mem:testdb";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";
    
    public static void main(String[] args) {
        System.out.println("=== Advanced JDBC ===\n");
        
        // Demonstrate advanced connection management
        demonstrateAdvancedConnections();
        
        // Demonstrate HikariCP pooling
        demonstrateHikariCP();
        
        // Demonstrate advanced transactions
        demonstrateAdvancedTransactions();
        
        // Demonstrate batch optimization
        demonstrateBatchOptimization();
        
        // Demonstrate callable statements
        demonstrateCallableStatements();
        
        // Demonstrate ResultSet optimization
        demonstrateResultSetOptimization();
        
        // Demonstrate DAO pattern
        demonstrateDaoPattern();
        
        // Demonstrate performance monitoring
        demonstratePerformanceMonitoring();
        
        System.out.println("Advanced JDBC demonstration completed!");
    }
    
    // Demonstrate advanced connection management
    private static void demonstrateAdvancedConnections() {
        System.out.println("--- Advanced Connection Management ---");
        
        // Connection timeout handling
        try {
            DriverManager.setLoginTimeout(5);
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Connection with timeout: " + conn);
        } catch (SQLException e) {
            System.err.println("Connection with timeout failed: " + e.getMessage());
        }
        
        // Connection validation
        validateConnection();
        
        // Connection failover
        demonstrateConnectionFailover();
        
        // Connection health checking
        checkConnectionHealth();
        
        System.out.println();
    }
    
    // Demonstrate HikariCP pooling
    private static void demonstrateHikariCP() {
        System.out.println("--- HikariCP Connection Pooling ---");
        
        // HikariCP configuration
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(DB_URL);
        config.setUsername(DB_USER);
        config.setPassword(DB_PASSWORD);
        config.setMaximumPoolSize(20);
        config.setMinimumIdle(5);
        config.setMaximumPoolSize(20);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);
        config.setLeakDetectionThreshold(0);
        
        HikariDataSource dataSource = new HikariDataSource(config);
        
        try (Connection conn = dataSource.getConnection()) {
            System.out.println("HikariCP connection: " + conn);
            System.out.println("Connection pool stats: " + getPoolStats(dataSource));
            
            // Test connection reuse
            Connection conn2 = dataSource.getConnection();
            System.out.println("Second connection: " + conn2);
            
            conn.close();
            conn2.close();
            
        } catch (SQLException e) {
            System.err.println("HikariCP failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate advanced transactions
    private static void demonstrateAdvancedTransactions() {
        System.out.println("--- Advanced Transactions ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            createTable(conn);
            conn.setAutoCommit(false);
            
            // Nested transactions
            try {
                Savepoint savepoint1 = conn.setSavepoint("savepoint1");
                updateRecords(conn);
                
                try (Savepoint savepoint2 = conn.setSavepoint("savepoint2");
                    deleteRecords(conn);
                    conn.rollback(savepoint2);
                    System.out.println("Rolled back to savepoint2");
                } finally {
                    conn.rollback(savepoint1);
                    System.out.println("Rolled back to savepoint1");
                }
            } catch (SQLException e) {
                System.err.println("Nested transaction failed: " + e.getMessage());
            }
            
            conn.commit();
            
            // Transaction isolation levels
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("Supported isolation levels:");
            for (String level : metaData.supportsTransactionIsolationLevels()) {
                System.out.println("  " + level);
            }
            
            // Test different isolation levels
            testIsolationLevel(conn, Connection.TRANSACTION_READ_COMMITTED);
            testIsolationLevel(conn, Connection.TRANSACTION_REPEATABLE_READ);
            testIsolationLevel(conn, Connection.TRANSACTION_SERIALIZABLE);
            
        } catch (SQLException e) {
            System.out.println("Advanced transactions failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate batch optimization
    private static void demonstrateBatchOptimization() {
        System.out.println("--- Batch Processing Optimization ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, INSERT_DB_PASSWORD)) {
            createTable(conn);
            conn.setAutoCommit(false);
            
            // Large batch processing
            long startTime = System.currentTimeMillis();
            
            String insertSql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                // Disable auto-commit for batch
                conn.setAutoCommit(false);
                
                // Large batch (10,000 records)
                for (int i = 0; i < 10000; i++) {
                    pstmt.setString(1, "User" + i);
                    pstmt.setString(2, "user" + i + "@example.com");
                    pstmt.setInt(3, 20 + (i % 50));
                    pstmt.addBatch();
                    
                    if (i % 1000 == 0) {
                        System.out.println("Batch " + (i + 1) + " of 10");
                    }
                }
                
                // Execute batch
                int[] results = pstmt.executeBatch();
                long endTime = System.currentTimeMillis();
                
                System.out.println("Batch execution time: " + (endTime - startTime) + "ms");
                System.out.println("Records affected: " + Arrays.stream(results).sum());
                
                conn.commit();
            }
            
            // Batch with different statement types
            executeMixedBatch(conn);
            
        } catch (SQLException e) {
            System.err.println("Batch optimization failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate callable statements
    private static void demonstrateCallableStatements() {
        System.out.println("--- Callable Statements ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            createTable(conn);
            
            // Simple stored procedure
            CallableStatement callableStmt = conn.prepareCall("{? = call calculate_sum(?)}");
            callableStmt.registerOutParameter(1, Types.INTEGER);
            callableStmt.registerOutParameter(2, Types.INTEGER);
            callableStmt.registerOutParameter(3, Types.INTEGER);
            
            callableStmt.setInt(1, 10);
            callableStmt.setInt(2, 20);
            callableStmt.setInt(3, 5);
            
            try (ResultSet rs = callableStmt.executeQuery()) {
                if (rs.next()) {
                    int sum = rs.getInt(1);
                    System.out.println("Stored procedure result (10 + 20 + 5) = " + sum);
                }
            }
            
            // Function returning stored procedure
            CallableStatement functionStmt = conn.prepareCall("{? = call get_user_info(?)}");
            functionStmt.registerOutParameter(1, Types.VARCHAR);
            functionStmt.setString(1, "Alice");
            
            try (ResultSet rs = functionStmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("User info: " + rs.getString(1));
                }
            }
            
            // OUT parameter stored procedure
            CallableStatement outParamStmt = conn.prepareCall("{call set_user_status(?, ?)}");
            outParamStmt.registerOutParameter(1, Types.BOOLEAN);
            outParamStmt.registerOutParameter(2, Types.VARCHAR);
            
            outParamStmt.setBoolean(1, true);
            outParamStmt.setString(2, "Active");
            
            try (boolean result = outParamStmt.execute()) {
                System.out.println("User status set to: " + result);
            }
            
        } catch (SQLException e) {
            System.err.println("Callable statements failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate ResultSet optimization
    private static void demonstrateResultSetOptimization() {
        System.out.println("--- ResultSet Optimization ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            createTable(conn);
            insertRecords(conn);
            
            // Fetch size optimization
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            
            // Get row count first
            rs.last();
            int rowCount = rs.getRow();
            System.out.println("Total rows: " + rowCount);
            
            // Reset to before first
            rs.beforeFirst();
            
            // Process with optimized fetch size
            int fetchSize = 100;
            int processed = 0;
            
            while (rs.next() && processed < rowCount) {
                System.out.println("Processing row " + (processed + 1));
                processed++;
                
                // Skip to specific row
                if (processed == 50) {
                    rs.relative(10); // Skip 10 rows
                    processed += 10;
                }
            }
            
            // Type-specific getters
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                // Use column indexes for better performance
                System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
            }
            
        } catch (SQLException e) {
            System.err.println("ResultSet optimization failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate DAO pattern
    private static void demonstrateDaoPattern() {
        System.out.println("--- DAO Pattern ---");
        
        UserDao userDao = new UserDao();
        
        try {
            // Create user
            User user = new User("Alice", "alice@example.com", 28);
            userDao.create(user);
            System.out.println("Created user: " + user);
            
            // Read user
            User readUser = userDao.findById(1);
            System.out.println("Read user: " + readUser);
            
            // Update user
            user.setAge(29);
            userDao.update(user);
            System.out.println("Updated user: " + user);
            
            // Delete user
            userDao.delete(1);
            System.out.println("Deleted user with ID: 1");
            
            // Find users
            List<User> users = userDao.findByEmail("alice@example.com");
            System.out.println("Found users by email: " + users.size());
            
            // Count users
            int userCount = userDao.count();
            System.out.println("Total users: " + userCount);
            
        } catch (SQLException e) {
            System.err.println("DAO pattern failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate performance monitoring
    private static void demonstratePerformanceMonitoring() {
        System.out.println("--- Performance Monitoring ---");
        
        // Connection pool monitoring
        monitorConnectionPool();
        
        // Query performance monitoring
        monitorQueryPerformance();
        
        // Batch performance monitoring
        monitorBatchPerformance();
        
        // Memory usage monitoring
        monitorMemoryUsage();
        
        System.out.println();
    }
    
    // Helper methods
    
    private static void validateConnection() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Test basic operations
            DatabaseMetaData metaData = conn.getMetaData();
            
            // Test table access
            try (ResultSet rs = conn.getMetaData().getTables(null, null, null, new String[]{"TABLE"})) {
                if (rs.next()) {
                    String tableName = rs.getString("TABLE_NAME");
                    ResultSet columns = conn.getMetaData().getColumns(null, null, tableName, null);
                    
                    System.out.println("Table: " + tableName);
                    while (columns.next()) {
                        System.out.println("  Column: " + columns.getString("COLUMN_NAME"));
                    }
                }
            }
            
            // Test query execution
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery("SELECT 1");
                if (rs.next()) {
                    System.out.println("Query test passed");
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Connection validation failed: " + e.getMessage());
        }
    }
    
    private static void demonstrateConnectionFailover() {
        System.out.println("--- Connection Failover ---");
        
        String[] dbUrls = {
            "jdbc:h2:mem:testdb1",
            "jdbc:h2:mem:testdb2",
            "jdbc:h2:mem:testdb3"
        };
        
        for (String url : dbUrls) {
            try {
                Connection conn = DriverManager.getConnection(url, DB_USER, DB_PASSWORD);
                System.out.println("Connected to: " + url);
                createTable(conn);
                insertRecords(conn);
                conn.close();
            } catch (SQLException e) {
                System.err.println("Failed to connect to " + url + ": " + e.getMessage());
            }
        }
        
        System.out.println();
    }
    
    private static void checkConnectionHealth() {
        System.out.println("--- Connection Health Check ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Check if connection is valid
            if (conn.isValid()) {
                System.out.println("Connection is valid");
                
                // Check if connection is closed
                if (!conn.isClosed()) {
                    System.out.println("Connection is open");
                    
                    // Test basic query
                    try (Statement stmt = conn.createStatement()) {
                        ResultSet rs = stmt.executeQuery("SELECT 1");
                        if (rs.next()) {
                            System.out.println("Connection is responsive");
                        }
                    }
                }
            } else {
                System.out.println("Connection is closed");
            }
            
        } catch (SQLException e) {
            System.err.println("Health check failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    private static void testIsolationLevel(Connection conn, int level) throws SQLException {
        conn.setTransactionIsolation(level);
        
        try {
            conn.setAutoCommit(false);
            
            // Insert test data
            conn.createStatement().executeUpdate("INSERT INTO users (name) VALUES ('test')");
            
            // Check visibility
            Statement stmt1 = conn.createStatement();
            Statement stmt2 = conn.createStatement();
            
            ResultSet rs1 = stmt1.executeQuery("SELECT COUNT(*) FROM users");
            int count1 = rs1.getInt(1);
            
            ResultSet rs2 = stmt2.executeQuery("SELECT COUNT(*) FROM users");
            int count2 = rs2.getInt(1);
            
            conn.commit();
            
            System.out.println("Isolation level " + level + " - Count1: " + count1 + ", Count2: " + count2);
            
        } finally {
            conn.setAutoCommit(true);
        }
    }
    
    private static void executeMixedBatch(Connection conn) throws SQLException {
        conn.setAutoCommit(false);
        
        // Mixed batch with different operations
        Statement stmt = conn.createStatement();
        
        // Insert
        stmt.addBatch("INSERT INTO users (name, email, age) VALUES ('User1', 'user1@example.com', 25)");
        stmt.addBatch("INSERT INTO users (name, email, age) VALUES ('User2', 'user2@example.com', 30)");
        stmt.addBatch("UPDATE users SET age = age + 1 WHERE name = 'User1'");
        stmt.addBatch("DELETE FROM users WHERE name = 'User2'");
        
        int[] results = stmt.executeBatch();
        System.out.println("Mixed batch results: " + Arrays.toString(results));
        
        conn.commit();
    }
    
    private static String getPoolStats(HikariDataSource dataSource) {
        try {
            HikariPoolMXBean poolMXBean = dataSource.getHikariPoolMXBean();
            return String.format(
                "Active: %d, Idle: %d, Total: %d, Waiting: %d",
                poolMXBean.getActiveConnections(),
                poolMXBean.getIdleConnections(),
                poolMXBean.getTotalConnections(),
                poolMXBean.getThreadsAwaitingConnection()
            );
        } catch (Exception e) {
            return "Pool stats not available";
        }
    }
    
    private static void monitorConnectionPool() {
        System.out.println("Connection Pool Monitoring:");
        
        // Simulate pool monitoring
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Pool status: " + new Date());
            // In real implementation, monitor pool metrics
        }, 0, 30, TimeUnit.SECONDS);
    }
    
    private static void monitorQueryPerformance() {
        System.out.println("Query Performance Monitoring:");
        
        // Simulate query performance monitoring
        Map<String, Long> queryTimes = new ConcurrentHashMap<>();
        
        // Simulate query execution times
        for (int i = 0; i < 100; i++) {
            long startTime = System.currentTimeMillis();
            try {
                // Simulate query execution
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            long endTime = System.currentTimeMillis();
            
            String query = "SELECT * FROM users WHERE id = " + i;
            queryTimes.put(query, endTime - startTime);
        }
        
        // Find slow queries
        queryTimes.entrySet().stream()
            .sorted(Map.Entry.comparingByValue(Map.Entry::getValue).reversed())
            .limit(5)
            .forEach(entry -> 
                System.out.println("Slow query: " + entry.getKey() + 
                             " took " + entry.getValue() + "ms"));
    }
    
    private static void monitorBatchPerformance() {
        System.out.println("Batch Performance Monitoring:");
        
        // Simulate batch performance testing
        int[] batchSizes = {100, 500, 1000, 5000};
        
        for (int batchSize : batchSizes) {
            long startTime = System.currentTimeMillis();
            
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
                createTable(conn);
                conn.setAutoCommit(false);
                
                String insertSql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                    for (int i = 0; i < batchSize; i++) {
                        pstmt.setString(1, "BatchUser" + i);
                        pstmt.setString(2, "batch" + i + "@example.com");
                        pstmt.setInt(3, 20 + i);
                        pstmt.addBatch();
                    }
                    
                    int[] results = pstmt.executeBatch();
                    long endTime = System.currentTimeMillis();
                    
                    System.out.println("Batch size " + batchSize + 
                                     " - Time: " + (endTime - startTime) + "ms" +
                                     " - Rows: " + Arrays.stream(results).sum());
                }
                
                conn.commit();
            }
            
            } catch (SQLException e) {
                System.err.println("Batch performance test failed: " + e.getMessage());
            }
        }
    }
    
    private static void monitorMemoryUsage() {
        System.out.println("Memory Usage Monitoring:");
        
        Runtime runtime = Runtime.getRuntime();
        
        // Simulate memory monitoring
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(() -> {
            long totalMemory = runtime.totalMemory();
            long freeMemory = runtime.freeMemory();
            long usedMemory = totalMemory - freeMemory;
            
            System.out.println("Memory usage - Total: " + (totalMemory / 1024 / 1024) + "MB");
            System.out.println("Memory usage - Used: " + (usedMemory / 1024 / 1024) + "MB");
            System.out.println("Memory usage - Free: " + (freeMemory / 1024 / 1024) + "MB");
            
            // Check for memory leaks
            if (usedMemory > (totalMemory * 0.8)) {
                System.out.println("WARNING: High memory usage detected!");
            }
        }, 0, 10, TimeUnit.SECONDS);
    }
}

// DAO pattern implementation
interface UserDao {
    User create(User user) throws SQLException;
    User findById(int id) throws SQLException;
    List<User> findAll() throws SQLException;
    List<User> findByEmail(String email) throws SQLException;
    int count() throws SQLException;
    void update(User user) throws SQLException;
    void delete(int id) throws SQLException;
}

class UserDaoImpl implements UserDao {
    
    private final DataSource dataSource;
    
    public UserDaoImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    @Override
    public User create(User user) throws SQLException {
        String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setInt(3, user.getAge());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // Get generated ID
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        user.setId(rs.getInt(1));
                    }
                }
                return user;
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create user", e);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    @Override
    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        User user = mapResultSetToUser(rs);
                        return user;
                    }
                }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find user by ID", e);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    @Override
    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM users ORDER BY id";
        List<User> users = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    users.add(mapResultSetToUser(rs));
                }
                return users;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find all users", e);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    @Override
    public List<User> findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        List<User> users = new ArrayList<>();
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, email);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        users.add(mapResultSetToUser(rs));
                    }
                }
                return users;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find users by email", e);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    @Override
    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM users";
        
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                return 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to count users", e);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    @Override
    public void update(User user) throws SQLException {
        String sql = "UPDATE users SET name = ?, email = ?, age = ? WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, user.getName());
                pstmt.setString(2, user.getEmail());
                pstmt.setInt(3, user.getAge());
                
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("Updated " + rowsAffected + " rows for " + user.getName());
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update user", e);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("Deleted " + rowsAffected + " rows for ID " + id);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete user", e);
        } finally {
            if (conn != null) {
                conn.close();
            }
        }
    }
    
    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        return new User(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getInt("age")
        );
    }
}

// User entity class
class User {
    private int id;
    private String name;
    private String email;
    private int age;
    
    public User() {}
    
    public User(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
    
    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    @Override
    public String toString() {
        return String.format("User{id=%d, name='%s', email='%s', age=%d}", 
                           id, name, email, age);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User other = (User) obj;
        return Objects.equals(this.id, other.id) && 
               Objects.equals(this.name, other.name) &&
               Objects.equals(this.email, other.email) &&
               this.age == other.age;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, age);
    }
}
