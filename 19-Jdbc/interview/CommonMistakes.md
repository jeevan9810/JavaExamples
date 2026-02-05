# Common Mistakes with JDBC

## 1. Not Closing Resources

### Mistake
```java
public void getUsers() {
    try {
        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM users");
        
        while (rs.next()) {
            // Process results
        }
        // Not closing resources
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Not closing database connections, statements, and result sets causes resource leaks.

### Solution
```java
public void getUsers() {
    try (Connection conn = DriverManager.getConnection(url, user, password);
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
        
        while (rs.next()) {
            // Process results
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Always use try-with-resources for automatic resource cleanup.

## 2. SQL Injection Vulnerability

### Mistake
```java
public User getUser(String username) {
    String sql = "SELECT * FROM users WHERE username = '" + username + "'";
    try (Connection conn = DriverManager.getConnection(url, user, password);
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        
        if (rs.next()) {
            return mapToUser(rs);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Concatenating SQL strings with user input allows SQL injection attacks.

### Solution
```java
public User getUser(String username) {
    String sql = "SELECT * FROM users WHERE username = ?";
    try (Connection conn = DriverManager.getConnection(url, user, password);
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, username);
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return mapToUser(rs);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Always use parameterized queries to prevent SQL injection.

## 3. Not Using Connection Pooling

### Mistake
```java
public class UserService {
    public User getUser(int id) {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            // Creating new connection for each query
            String sql = "SELECT * FROM users WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return mapToUser(rs);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

### Problem
Creating new connections for each query is inefficient and causes performance issues.

### Solution
```java
public class UserService {
    private final DataSource dataSource;
    
    public UserService(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    public User getUser(int id) {
        try (Connection conn = dataSource.getConnection()) {
            String sql = "SELECT * FROM users WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        return mapToUser(rs);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

### Best Practice
Use connection pooling for production applications to improve performance.

## 4. Not Handling Transactions Properly

### Mistake
```java
public void transferFunds(String fromUser, String toUser, double amount) {
    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        // Not using transactions
        deductFunds(conn, fromUser, amount);
        addFunds(conn, toUser, amount);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Not using transactions can lead to inconsistent data state.

### Solution
```java
public void transferFunds(String fromUser, String toUser, double amount) {
    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        conn.setAutoCommit(false);
        
        try {
            deductFunds(conn, fromUser, amount);
            addFunds(conn, toUser, amount);
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Always use transactions for operations that modify multiple rows.

## 5. Not Using Batch Processing

### Mistake
```java
public void insertUsers(List<User> users) {
    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
        
        for (User user : users) {
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, user.getName());
                pstmt.setString(2, user.getEmail());
                pstmt.setInt(3, user.getAge());
                pstmt.executeUpdate();
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Executing individual statements for bulk operations is inefficient.

### Solution
```java
public void insertUsers(List<User> users) {
    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            conn.setAutoCommit(false);
            
            for (User user : users) {
                pstmt.setString(1, user.getName());
                pstmt.setString(2, user.getEmail());
                pstmt.setInt(3, user.getAge());
                pstmt.addBatch();
            }
            
            int[] results = pstmt.executeBatch();
            conn.commit();
            
            System.out.println("Inserted " + results.length + " users");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Use batch processing for bulk operations to improve performance.

## 6. Not Handling Large Result Sets

### Mistake
```java
public List<User> getAllUsers() {
    List<User> users = new ArrayList<>();
    try (Connection conn = DriverManager.getConnection(url, user, password);
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
        
        while (rs.next()) {
            users.add(mapToUser(rs));
            // Loading all rows into memory
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return users;
}
```

### Problem
Loading large result sets into memory can cause OutOfMemoryError.

### Solution
```java
public List<User> getAllUsers() {
    List<User> users = new ArrayList<>();
    try (Connection conn = DriverManager.getConnection(url, user, password);
         Statement stmt = conn.createStatement(
             ResultSet.TYPE_FORWARD_ONLY,
             ResultSet.CONCUR_READ_ONLY);
         ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
        
        while (rs.next()) {
            users.add(mapToUser(rs));
            
            // Process in chunks
            if (users.size() % 1000 == 0) {
                // Process chunk or write to file
                users.clear();
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return users;
}
```

### Best Practice
Use forward-only, read-only result sets and process in chunks for large data.

## 7. Not Using Proper Exception Handling

### Mistake
```java
public User getUser(int id) {
    try {
        Connection conn = DriverManager.getConnection(url, user, password);
        String sql = "SELECT * FROM users WHERE id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        
        if (rs.next()) {
            return mapToUser(rs);
        }
        
        // Not closing resources
    } catch (SQLException e) {
        // Generic exception handling
        e.printStackTrace();
    }
}
```

### Problem
Poor exception handling can hide important errors and cause resource leaks.

### Solution
```java
public User getUser(int id) throws SQLException {
    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapToUser(rs);
                }
            }
        }
    } catch (SQLException e) {
        throw new SQLException("Failed to get user with id: " + id, e);
    }
}
```

### Best Practice
Handle specific exceptions and propagate meaningful error messages.

## 8. Not Using Database Metadata

### Mistake
```java
public void printTableInfo(String tableName) {
    try (Connection conn = DriverManager.getConnection(url, user, password);
         Statement stmt = conn.createStatement()) {
        
        // Hardcoded table structure
        System.out.println("Table: " + tableName);
        System.out.println("Columns: id, name, email, age");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Hardcoded table structure makes code inflexible and error-prone.

### Solution
```java
public void printTableInfo(String tableName) {
    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        DatabaseMetaData metaData = conn.getMetaData();
        
        // Get table information
        ResultSet tables = metaData.getTables(null, null, null, new String[]{"TABLE"});
        while (tables.next()) {
            if (tables.getString("TABLE_NAME").equals(tableName)) {
                System.out.println("Table: " + tableName);
                
                // Get column information
                ResultSet columns = metaData.getColumns(null, null, tableName, null);
                System.out.println("Columns:");
                while (columns.next()) {
                    System.out.println("  " + columns.getString("COLUMN_NAME") + 
                                     " (" + columns.getString("TYPE_NAME") + ")" +
                                     " Size: " + columns.getInt("COLUMN_SIZE") +
                                     " Nullable: " + columns.getBoolean("NULLABLE"));
                }
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Use database metadata to dynamically discover table structure.

## 9. Not Configuring Connection Properly

### Mistake
```java
public Connection getConnection() throws SQLException {
    // Using default configuration
    return DriverManager.getConnection(url, user, password);
}
```

### Problem
Default configuration may not be optimal for production use.

### Solution
```java
public Connection getConnection() throws SQLException {
    Properties props = new Properties();
    props.setProperty("user", user);
    props.setProperty("password", password);
    props.setProperty("useSSL", "false");
    props.setProperty("autoReconnect", "true");
    props.setProperty("maxReconnects", "3");
    props.setProperty("connectTimeout", "5000");
    
    return DriverManager.getConnection(url, props);
}
```

### Best Practice
Configure connection properties for production environments.

## 10. Not Using Appropriate Isolation Levels

### Mistake
```java
public void processOrders() {
    try (Connection conn = getConnection()) {
        // Using default isolation level
        updateOrderStatus(conn, orderId, "PROCESSED");
        updateInventory(conn, productId, -1);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Default isolation level may cause concurrency issues.

### Solution
```java
public void processOrders() {
    try (Connection conn = getConnection()) {
        // Use appropriate isolation level
        conn.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
        
        conn.setAutoCommit(false);
        try {
            updateOrderStatus(conn, orderId, "PROCESSED");
            updateInventory(conn, productId, -1);
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Choose appropriate isolation levels based on application requirements.

## 11. Not Monitoring Performance

### Mistake
```java
public class UserService {
    public User getUser(int id) {
        // No performance monitoring
        long startTime = System.currentTimeMillis();
        
        User user = getUserFromDatabase(id);
        
        long endTime = System.currentTimeMillis();
        System.out.println("Query took: " + (endTime - startTime) + "ms");
        
        return user;
    }
}
```

### Problem
No systematic performance monitoring makes optimization difficult.

### Solution
```java
public class UserService {
    private final PerformanceMonitor monitor;
    
    public UserService(PerformanceMonitor monitor) {
        this.monitor = monitor;
    }
    
    public User getUser(int id) {
        long startTime = System.nanoTime();
        
        try {
            User user = getUserFromDatabase(id);
            
            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            
            monitor.recordQuery("getUser", duration);
            return user;
        } catch (SQLException e) {
            monitor.recordError("getUser", e);
            throw e;
        }
    }
}
```

### Best Practice
Implement comprehensive performance monitoring for database operations.

## 12. Not Handling Connection Failures

### Mistake
```java
public class UserService {
    public User getUser(int id) {
        try {
            return getUserFromDatabase(id);
        } catch (SQLException e) {
            // No retry logic
            throw new RuntimeException("Failed to get user", e);
        }
    }
}
```

### Problem
No retry logic makes application fragile to temporary failures.

### Solution
```java
public class UserService {
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY = 1000;
    
    public User getUser(int id) {
        SQLException lastException = null;
        
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                return getUserFromDatabase(id);
            } catch (SQLException e) {
                lastException = e;
                
                if (attempt < MAX_RETRIES) {
                    try {
                        Thread.sleep(RETRY_DELAY);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException("Interrupted during retry", ie);
                    }
                }
            }
        }
        
        throw new RuntimeException("Failed to get user after " + MAX_RETRIES + " attempts", lastException);
    }
}
```

### Best Practice
Implement retry logic with exponential backoff for transient failures.

## 13. Not Using Stored Procedures

### Mistake
```java
public void processOrder(int orderId) {
    try (Connection conn = getConnection()) {
        // Complex business logic in Java
        checkInventory(conn, orderId);
        calculateShipping(conn, orderId);
        updateOrderStatus(conn, orderId, "PROCESSED");
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Complex business logic in Java can be inefficient and hard to maintain.

### Solution
```java
public void processOrder(int orderId) {
    try (Connection conn = getConnection()) {
        try (CallableStatement cstmt = conn.prepareCall("{call process_order(?)}")) {
            cstmt.setInt(1, orderId);
            
            try (ResultSet rs = cstmt.executeQuery()) {
                if (rs.next()) {
                    String status = rs.getString("status");
                    System.out.println("Order processed: " + status);
                }
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Use stored procedures for complex business logic.

## 14. Not Validating Input

### Mistake
```java
public User createUser(String name, String email, int age) {
    String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
    
    try (Connection conn = getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, name);
        pstmt.setString(2, email);
        pstmt.setInt(3, age);
        
        pstmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
No input validation can lead to invalid data and security issues.

### Solution
```java
public User createUser(String name, String email, int age) {
    // Validate input
    if (name == null || name.trim().isEmpty()) {
        throw new IllegalArgumentException("Name cannot be empty");
    }
    
    if (email == null || !email.contains("@")) {
        throw new IllegalArgumentException("Invalid email format");
    }
    
    if (age < 0 || age > 120) {
        throw new IllegalArgumentException("Invalid age");
    }
    
    String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
    
    try (Connection conn = getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, name.trim());
        pstmt.setString(2, email.toLowerCase().trim());
        pstmt.setInt(3, age);
        
        pstmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Always validate input before database operations.

## 15. Not Using Appropriate Data Types

### Mistake
```java
public void processMoney(double amount) {
    String sql = "INSERT INTO transactions (amount) VALUES (?)";
    
    try (Connection conn = getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setDouble(1, amount);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Problem
Using double for monetary values can cause precision issues.

### Solution
```java
public void processMoney(BigDecimal amount) {
    String sql = "INSERT INTO transactions (amount) VALUES (?)";
    
    try (Connection conn = getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setBigDecimal(1, amount);
        pstmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
```

### Best Practice
Use appropriate data types (BigDecimal for money, Date for dates).

## Prevention Strategies

### Code Review Checklist
- [ ] Resources always closed with try-with-resources
- [ ] Parameterized queries used to prevent SQL injection
- [ ] Connection pooling implemented for production
- [ ] Transactions used for multi-row operations
- [ ] Batch processing used for bulk operations
- [ ] Large result sets processed in chunks
- [ ] Specific exception handling implemented
- [ ] Database metadata used for dynamic operations
- [ ] Connection properties configured properly
- [ ] Appropriate isolation levels used
- [ ] Performance monitoring implemented
- [ ] Retry logic implemented for failures
- [ ] Stored procedures used for complex logic
- [ ] Input validation implemented
- [ ] Appropriate data types used

### Testing Strategies
1. **Unit Testing**: Test all database operations
2. **Integration Testing**: Test with actual database
3. **Performance Testing**: Test with realistic data volumes
4. **Load Testing**: Test under high load
5. **Failure Testing**: Test failure scenarios

### Development Best Practices
1. **Connection Pooling**: Use connection pools in production
2. **Resource Management**: Always close resources properly
3. **Security**: Use parameterized queries and input validation
4. **Performance**: Use batch processing and appropriate data types
5. **Monitoring**: Implement comprehensive performance monitoring
6. **Error Handling**: Handle specific exceptions appropriately
7. **Transactions**: Use transactions for data consistency
8. **Testing**: Test with realistic data volumes and scenarios

### Refactoring Guidelines
1. **Extract Common Patterns**: Create reusable database utilities
2. **Implement DAO Pattern**: Separate data access logic
3. **Use Connection Pooling**: Replace direct connection creation
4. **Add Monitoring**: Add performance and error monitoring
5. **Improve Error Handling**: Add specific exception handling and retry logic

By avoiding these common mistakes and following best practices, you can create robust, secure, and high-performance database applications with JDBC.
