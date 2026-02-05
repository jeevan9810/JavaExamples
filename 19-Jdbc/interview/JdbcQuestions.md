# JDBC Interview Questions

## Basic Questions

### 1. What is JDBC?
JDBC (Java Database Connectivity) is an API for connecting Java applications to databases. It provides:
- Database-independent API
- Uniform access to different database systems
- Connection pooling and management
- Transaction management
- Batch processing capabilities
- Metadata access

### 2. What are the main JDBC interfaces?
**Core interfaces**:
- `Connection`: Database connection interface
- `Statement`: SQL statement execution
- `PreparedStatement`: Precompiled SQL statements
- `CallableStatement`: Stored procedure calls
- `ResultSet`: Query result handling
- `DatabaseMetaData`: Database metadata access

### 3. How do you establish a database connection?
```java
// Basic connection
Connection conn = DriverManager.getConnection(url, user, password);

// With properties
Properties props = new Properties();
props.setProperty("user", "username");
props.setProperty("password", "password");
Connection conn = DriverManager.getConnection(url, props);

// With DataSource
DataSource dataSource = new BasicDataSource();
dataSource.setUrl(url);
dataSource.setUsername(user);
dataSource.setPassword(password);
Connection conn = dataSource.getConnection();
```

### 4. What is the difference between Statement and PreparedStatement?
**Statement**:
- Simple SQL statement execution
- SQL injection vulnerable
- Not precompiled
- Poor performance for repeated queries

**PreparedStatement**:
- Precompiled SQL statements
- SQL injection protection
- Better performance for repeated queries
- Parameter binding

### 5. What is a DataSource?
DataSource interface provides:
- Connection pooling
- Connection management
- Configuration capabilities
- JNDI integration support
- Application server integration

## Intermediate Questions

### 6. How do you handle SQLException?
```java
try {
    Connection conn = DriverManager.getConnection(url, user, password);
    // Database operations
} catch (SQLException e) {
    // Handle specific error types
    if (e instanceof SQLSyntaxErrorException) {
        System.err.println("SQL syntax error: " + e.getMessage());
    } else if (e instanceof SQLIntegrityConstraintViolationException) {
        System.err.println("Constraint violation: " + e.getMessage());
    } else if (e instanceof SQLTimeoutException) {
        System.err.println("Query timeout: " + e.getMessage());
    } else {
        System.err.println("SQL error: " + e.getMessage());
    }
}
```

### 7. What are the different types of ResultSets?
**ResultSet types**:
- **TYPE_FORWARD_ONLY**: Forward-only cursor
- **TYPE_SCROLL_INSENSITIVE**: Scrollable, updatable
- **TYPE_SCROLL_SENSITIVE**: Scrollable, updatable
- **TYPE_FORWARD_ONLY**: Forward-only, not updatable

### 8. How do you navigate a ResultSet?
```java
try (ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
    while (rs.next()) {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        // Process row
    }
}

// Using absolute positioning
rs.absolute(10); // Move to 10th row
rs.previous(); // Move back to 9th row
```

### 9. What is the difference between executeQuery() and executeUpdate()?
**executeQuery()**: Used for SELECT queries
**executeUpdate()**: Used for INSERT, UPDATE, DELETE operations

### 10. How do you handle transactions in JDBC?
```java
try (Connection conn = DriverManager.getConnection(url, user, password)) {
    conn.setAutoCommit(false);
    
    try {
        // Multiple operations
        updateAccount(conn, 100.0);
        withdraw(conn, 50.0);
        
        conn.commit();
    } catch (SQLException e) {
        conn.rollback();
        throw e;
    } finally {
        conn.setAutoCommit(true);
    }
}
```

## Advanced Questions

### 11. What is connection pooling and why is it important?
Connection pooling provides:
- **Performance**: Reusing connections reduces overhead
- **Scalability**: Manages connection resources
- **Reliability**: Handles connection failures
- **Resource Management**: Prevents connection leaks

### 12. How do you implement a connection pool?
```java
public class ConnectionPool {
    private final BlockingQueue<Connection> availableConnections;
    private final Set<Connection> usedConnections;
    
    public Connection getConnection() throws SQLException {
        Connection conn = availableConnections.poll();
        if (conn != null && isValidConnection(conn)) {
            return conn;
        }
        // Create new connection if needed
        return createNewConnection();
    }
    
    private boolean isValidConnection(Connection conn) {
        try {
            if (conn.isClosed()) return false;
            // Test connection with simple query
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery("SELECT 1");
                return rs.next();
            }
        } catch (SQLException e) {
            return false;
        }
        return true;
    }
}
```

### 13. What are savepoints in transactions?
Savepoints allow you to rollback to a specific point:
```java
Savepoint savepoint = conn.setSavepoint("savepoint1");
// Perform operations
conn.rollback(savepoint1);
```

### 14. How do you handle batch processing?
```java
String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
    // Add parameters
    for (User user : users) {
        pstmt.setString(1, user.getName());
        pstmt.setString(2, user.getEmail());
        pstmt.setInt(3, user.getAge());
        pstmt.addBatch();
    }
    
    // Execute batch
    int[] results = pstmt.executeBatch();
    System.out.println("Inserted " + results.length + " records");
    
    conn.commit();
} catch (SQLException e) {
    System.err.println("Batch failed: " + e.getMessage());
}
```

### 15. What are stored procedures?
Stored procedures are database objects:
- **Advantages**: Precompiled, better performance, security
- **Usage**: CallableStatement interface
```java
CallableStatement cstmt = conn.prepareCall("{call get_user_name(?)}");
cstmt.setString(1, "john");
ResultSet rs = cstmt.executeQuery();
if (rs.next()) {
    String name = rs.getString(1);
    // Use name
}
```

### 16. How do you handle database metadata?
```java
DatabaseMetaData metaData = conn.getMetaData();
ResultSet tables = metaData.getTables(null, null, new String[]{"TABLE"});
while (tables.next()) {
    String tableName = tables.getString("TABLE_NAME");
    ResultSet columns = metaData.getColumns(null, null, tableName);
    // Process table structure
}
```

### 17. What is the difference between auto-commit and manual commit?
**Auto-commit**:
```java
conn.setAutoCommit(true); // Each statement is committed automatically
```

**Manual commit**:
```java
conn.setAutoCommit(false); // Must commit manually
conn.commit(); // Commit transaction
```

### 18. What are the different isolation levels?
**Isolation levels**:
- **TRANSACTION_NONE**: No transaction support
- **TRANSACTION_READ_UNCOMMITTED**: Read committed, uncommitted changes not visible
- **TRANSACTION_READ_COMMITTED**: Read committed, uncommitted changes visible
- **TRANSACTION_REPEATABLE**: Repeatable reads, phantom reads possible
- **SERIALIZABLE**: Full serializable
- **SNAPSHOT**: Consistent snapshot
- **READ_UNCOMMITTED**: Read committed, uncommitted changes not visible

### 19. How do you handle database-specific features?
```java
// Database-specific SQL
String sql = "SELECT * FROM users WHERE name LIKE ?";
try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
    pstmt.setString(1, pattern);
    ResultSet rs = pstmt.executeQuery();
    // Process results
}
```

## Practical Questions

### 20. How would you implement a DAO pattern?
```java
public interface UserDao {
    User findById(int id) throws SQLException;
    List<User> findAll() throws SQLException;
    void save(User user) throws SQLException;
    void update(User user) throws SQLException;
    void delete(int id) throws SQLException;
}

public class JdbcUserDao implements UserDao {
    private final DataSource dataSource;
    
    public JdbcUserDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    @Override
    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        try (PreparedStatement pstmt = dataSource.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToUser(rs);
                }
            }
            pstmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find user", e);
        }
    }
    
    @Override
    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM users ORDER BY id";
        try (Statement stmt = dataSource.getConnection().createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            List<User> users = new ArrayList<>();
            while (rs.next()) {
                users.add(mapResultSetToUser(rs));
            }
            stmt.close();
            return users;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to find all users", e);
        }
    }
    
    @Override
    public void save(User user) throws SQLException {
        String sql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = dataSource.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setInt(3, user.getAge());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to save user", e);
        }
    }
    
    @Override
    public void update(User user) throws SQLException {
        String sql = "UPDATE users SET name = ?, age = ? WHERE id = ?";
        try (PreparedStatement pstmt = dataSource.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setInt(2, user.getAge());
            pstmt.setInt(3, user.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update user", e);
        }
    }
    
    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        try (PreparedStatement pstmt = dataSource.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete user", e);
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
```

### 21. How would you implement connection failover?
```java
public class FailoverConnectionPool {
    private final DataSource primaryDataSource;
    private final DataSource backupDataSource;
    private boolean useBackup = false;
    
    public FailoverConnectionPool(DataSource primary, DataSource backup) {
        this.primaryDataSource = primary;
        this.backupDataSource = backup;
        this.useBackup = false;
    }
    
    public Connection getConnection() throws SQLException {
        try {
            return primaryDataSource.getConnection();
        } catch (SQLException e) {
            if (useBackup && backupDataSource != null) {
                System.out.println("Falling back to backup database");
                return backupDataSource.getConnection();
            }
            throw e;
        }
    }
}
```

### 22. How do you implement database migration?
```java
public class DatabaseMigrator {
    public void migrate(String fromDb, String toDb) {
        // Export from source database
        String exportScript = exportDatabase(fromDb);
        
        // Import to target database
        importScript = adaptScriptForTarget(exportScript, toDb);
        
        // Execute migration script
        executeScript(toDb, importScript);
    }
    
    private String exportDatabase(String dbName) {
        // Generate database export script
        StringBuilder script = new StringBuilder();
        
        // Export schema
        script.append("-- Database Export: " + dbName + "\n");
        
        // Export tables
        List<String> tables = getTableNames(dbName);
        for (String table : tables) {
            script.append("DROP TABLE IF EXISTS " + table + ";\n");
            exportTable(dbName, table, script);
        }
        
        // Export data
        for (String table : tables) {
            exportTableData(dbName, table, script);
        }
        
        return script.toString();
    }
    
    private void exportTable(String dbName, String tableName, StringBuilder script) {
        try (Connection conn = DriverManager.getConnection(DB_URL + dbName, DB_USER, DB_PASSWORD)) {
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName);
                ResultSetMetaData metaData = rs.getMetaData();
                int columnCount = metaData.getColumnCount();
                
                // Export column definitions
                script.append("CREATE TABLE " + tableName + " (\n");
                for (int i = 1; i <= columnCount; i++) {
                    String columnName = metaData.getColumnName(i);
                    String typeName = metaData.getColumnTypeName(i);
                    int size = metaData.getColumnDisplaySize(i);
                    String nullable = metaData.isNullable(i) ? "NULL" : "NOT NULL");
                    script.append("  " + columnName + " " + typeName + 
                             (size > 0 ? "(" + size + ")" : "") + " " + nullable + ")");
                }
                script.append(");\n");
                
                // Export data
                script.append("INSERT INTO " + tableName + " (");
                
                // Get column names
                List<String> columns = new ArrayList<>();
                for (int i = 1; i <= columnCount; i++) {
                    columns.add(metaData.getColumnName(i));
                }
                
                // Generate INSERT statement
                script.append("(" + String.join(", ", ", columns) + ")");
                script.append(") VALUES\n");
                
                // Add data
                String selectSql = "SELECT " + String.join(", ", columns) + ") FROM " + tableName;
                try (ResultSet rs = stmt.executeQuery(selectSql)) {
                    while (rs.next()) {
                        script.append("(");
                        for (int i = 0; i < columns.size(); i++) {
                            if (i > 0) {
                                script.append(", ");
                            }
                            Object value = rs.getObject(i);
                            script.append(value != null ? "'" + value + "'" : "NULL");
                        }
                        }
                        if (i < columns.size() - 1) {
                            script.append(", ");
                        }
                        Object lastValue = rs.getObject(columns.size() - 1);
                        script.append(lastValue != null ? "'" + lastValue + "'" : "NULL") + ")");
                    }
                    script.append(");\n");
                }
                
                rs.close();
            }
            
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Error exporting table " + tableName + ": " + e.getMessage());
        }
    }
    
    private List<String> getTableNames(String dbName) {
        List<String> tables = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(DB_URL + dbName, DB_USER, DB_PASSWORD)) {
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet tables = metaData.getTables(null, null, new String[]{"TABLE"});
            while (tables.next()) {
                tables.add(tables.getString("TABLE_NAME"));
            }
        } catch (SQLException e) {
            System.err.println("Error getting table names: " + e.getMessage());
        }
        return tables;
    }
    
    private void exportTableData(String dbName, String tableName, StringBuilder script) {
        try (Connection conn = DriverManager.getConnection(DB_URL + dbName, DB_USER, DB_PASSWORD)) {
            String selectSql = "SELECT * FROM " + tableName;
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery(selectSql);
                
                while (rs.next()) {
                    script.append("(");
                    for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                        Object value = rs.getObject(i);
                        script.append(value != null ? "'" + value + "'" : "NULL");
                        if (i < rs.getMetaData().getColumnCount() - 1) {
                            script.append(", ");
                        }
                    }
                    
                    Object lastValue = rs.getObject(rs.getMetaData().getColumnCount());
                    script.append(lastValue != null ? "'" + lastValue + "'" : "NULL") + ")");
                }
                }
                
                rs.close();
            }
            
            stmt.close();
        } catch (SQLException e) {
            System.err.println("Error exporting table data: " + e.getMessage());
        }
    }
    
    private String adaptScriptForTarget(String exportScript, String targetDb) {
        // Adapt script for target database
        return exportScript
                .replace("CREATE TABLE", "CREATE TABLE")
                .replace("INSERT INTO", "INSERT OR REPLACE INTO")
                .replace("INTEGER PRIMARY KEY", "BIGINT PRIMARY KEY AUTO_INCREMENT")
                .replace("VARCHAR(255)", "TEXT")
                .replace("INT", "INTEGER")
                .replace("TIMESTAMP", "TIMESTAMP DEFAULT CURRENT_TIMESTAMP"))
                .replace("BOOLEAN", "BOOLEAN DEFAULT FALSE"));
    }
}
    
    private void executeScript(String dbName, String script) {
        try (Connection conn = DriverManager.getConnection(DB_URL + dbName, DB_USER, DB_PASSWORD)) {
            try (Statement stmt = conn.createStatement()) {
                String[] statements = script.split(";");
                
                for (String statement : statements) {
                    stmt.execute(statement);
                }
                
                conn.commit();
            } catch (SQLException e) {
                    System.err.println("Error executing migration script: " + e.getMessage());
                }
        } catch (SQLException e) {
            System.err.println("Migration failed: " + e.getMessage());
        }
    }
}
```

### 23. How do you handle connection timeouts?
```java
// Set connection timeout
Properties props = new Properties();
props.setProperty("socketTimeout", "5000");
Connection conn = DriverManager.getConnection(DB_URL, props);

// HikariCP configuration
HikariConfig config = new HikariConfig();
config.setJdbcUrl(DB_URL);
config.setUsername(DB_USER);
config.setPassword(DB_PASSWORD);
config.setConnectionTimeout(5000);
config.setMaximumPoolSize(20);
config.setMinimumIdle(5);
config.setMaximumPoolSize(20);
HikariDataSource dataSource = new HikariDataSource(config);
```

### 24. How do you handle large result sets?
```java
try (Statement stmt = conn.createStatement()) {
    ResultSet rs = stmt.executeQuery("SELECT * FROM large_table");
    
    // Process in chunks
    int chunkSize = 1000;
        int offset = 0;
        
        do {
            String sql = "SELECT * FROM large_table LIMIT " + chunkSize + " OFFSET " + offset;
            try (ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    // Process chunk
                }
                offset += chunkSize;
            }
            
            rs.close();
        } while (offset < totalRows);
        }
    } catch (SQLException e) {
            System.err.println("Large result set processing failed: " + e.getMessage());
        }
```

### 25. How do you implement connection testing?
```java
public class ConnectionTester {
    public static void testConnection(Connection conn) {
        try {
            // Test basic operations
            testBasicOperations(conn);
            testTransaction(conn);
            testBatchProcessing(conn);
            testPreparedStatement(conn);
            
            System.out.println("Connection test passed: " + conn.isValid());
        } catch (SQLException e) {
            System.err.println("Connection test failed: " + e.getMessage());
        }
    }
    
    private static void testBasicOperations(Connection conn) throws SQLException {
        // Test query execution
        try (Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
            if (rs.next()) {
                int count = rs.getInt(1);
                System.out.println("Total users: " + count);
            }
            
            // Test metadata
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("Database: " + metaData.getDatabaseProductName());
            System.out.println("Version: " + metaData.getDatabaseProductVersion());
            System.out.println("Driver: " + metaData.getDriverName());
        }
        
        } catch (SQLException e) {
            System.err.println("Basic operations failed: " + e.getMessage());
        }
    }
    
    private static void testTransaction(Connection conn) throws SQLException {
        conn.setAutoCommit(false);
        
        try {
            // Start transaction
            updateAccount(conn, 100.0);
            withdraw(conn, 50.0);
            
            // Commit transaction
            conn.commit();
            
            // Verify results
            Account alice = getAccount(conn, "Alice");
            Account bob = getAccount(conn, "Bob");
            
            System.out.println("Transaction test: " + 
                             (alice.getBalance() == 50.0 && 
                              bob.getBalance() == 150.0));
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Transaction rollback: " + ex.getMessage());
            }
        } finally {
            conn.setAutoCommit(true);
        }
    }
    
    private static void testBatchProcessing(Connection conn) throws SQLException {
        String insertSql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
            // Add batch parameters
            for (int i = 0; i < 1000; i++) {
                pstmt.setString(1, "User" + i);
                pstmt.setString(2, "user" + i + "@example.com");
                pstmt.setInt(3, 20 + i);
                pstmt.addBatch();
            }
            
            // Execute batch
            int[] results = pstmt.executeBatch();
            System.out.println("Batch insert: " + results.length + " rows affected");
            
            conn.commit();
        } catch (SQLException e) {
            System.err.println("Batch processing failed: " + e.getMessage());
        }
    }
    
    private static void testPreparedStatement(Connection conn) throws SQLException {
        String sql = "SELECT * FROM users WHERE age > ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, 25);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int age = rs.getInt("age");
                    System.out.println("Adult user: " + age);
                }
            }
            
            // Test parameter binding
            pstmt.setInt(1, 30);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                int age = rs.getInt("age");
                System.out.println("Age parameter: " + age);
            }
            
            // Test metadata
            ParameterMetaData paramMeta = pstmt.getParameterMetaData();
            int paramCount = param.getParameterCount();
            System.out.println("Parameter count: " + paramCount);
            
            pstmt.close();
        } catch (SQLException e) {
            System.err.println("Prepared statement test failed: " + e.getMessage());
        }
    }
    
    private Account getAccount(Connection conn, String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Account(
                        rs.getString("username"),
                        rs.getDouble("balance")
                    );
                }
            }
            pstmt.close();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to get account: " + e.getMessage());
        }
    }
}
```

## Performance Questions

### 26. How do you optimize JDBC performance?
**Connection pooling**: Reuse connections to avoid creation overhead
**Prepared statements**: Precompile SQL for repeated execution
**Batch processing**: Group multiple operations
**Connection tuning**: Use appropriate connection parameters
**ResultSet optimization**: Use appropriate fetch size and cursor types
**Statement vs PreparedStatement**: Use PreparedStatement for repeated queries

### 27. What are the best practices for JDBC performance?
**Use connection pooling**: Always use connection pools in production
**Use prepared statements**: For repeated SQL queries
**Batch operations**: Group multiple operations
**Use appropriate fetch size**: Don't fetch too many rows at once
**Close resources**: Always close connections and statements
**Use appropriate isolation level**: Choose based on transaction requirements
**Monitor performance**: Use JMX and profiling tools

### 28. How do you monitor JDBC performance?
```java
// Using JMX beans
MemoryMXBean memoryMxBean = ManagementFactory.getMemoryMXBean();
ThreadMXBean threadMxBean = ManagementFactory.getThreadMXBean();
GarbageCollectorMXBean gcMxBean = ManagementFactory.getGarbageCollectorMXBean();
CompilationMXBean compilationMxBean = ManagementFactory.getCompilationMXBean();
```

### 29. What are the common JDBC performance issues?
**Connection leaks**: Not closing connections properly
**Resource leaks**: Not closing statements and result sets
**Memory leaks**: Large object creation in loops
**N+1 problem**: Excessive object creation
**Batch size**: Too large batch sizes
**Connection pool misconfiguration**: Inappropriate pool sizing
**No connection pooling**: Creating new connections repeatedly
```

### 30. How do you handle database failover?
**Multiple data sources**: Configure primary and backup databases
**Connection retry logic**: Implement exponential backoff
**Health checking**: Monitor connection health
**Graceful degradation**: Degrade functionality when primary database is unavailable
**Alerting**: Notify administrators of database issues

## Security Questions

### 31. What are SQL injection vulnerabilities?
SQL injection occurs when:
- Concatenating SQL strings with user input
- Not using parameterized queries
- Not validating user input
- Using dynamic SQL construction
- Not using stored procedures for security

### 32. How do you prevent SQL injection?
**Prepared statements**: Always use parameterized queries
**Input validation**: Validate all user inputs
**Stored procedures**: Use stored procedures for complex operations
**ORM frameworks**: Use ORM frameworks that handle SQL safely
**Input sanitization**: Remove or escape special characters
**Principle of least privilege**: Grant only necessary permissions

### 33. What are database security best practices?
**Principle of least privilege**: Grant minimum required permissions
**Input validation**: Validate all inputs
**Use parameterized queries**: Prevent SQL injection
**Connection encryption**: Use SSL/TLS for database connections
**Regular security updates**: Keep database systems patched
**Audit logging**: Log all database access
**Connection validation**: Verify database identity
**Password policies**: Enforce strong password policies

### 34. What is connection encryption?
```java
// SSL/TLS configuration
String url = "jdbc:postgresql://localhost:5432/testdb?ssl=true&sslmode=require";
Properties props = new Properties();
props.setProperty("ssl", "true");
props.setProperty("ssltrust", "true");
props.setProperty("sslTrustStore", "truststore");
props.setProperty("sslTrustStore", "path/to/truststore");
Connection conn = DriverManager.getConnection(url, props);
```

### 35. What is database authentication?
**Authentication types**:
- **Username/Password**: Basic authentication
- **Windows Authentication**: Integrated Windows authentication
- **Kerberos**: Network authentication
- **LDAP/Active Directory**: Directory Service Principal authentication
- **Certificate-based**: Client certificate authentication
- **OAuth**: Token-based authentication

## Real-World Scenarios

### 36. How would you implement a connection pool for high-traffic application?
```java
public class HighTrafficConnectionPool {
    private final HikariDataSource dataSource;
    private final int maxPoolSize = 100;
    private final int minIdle = 10;
    private final long connectionTimeout = 30000;
    
    public HighTrafficConnectionPool() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(DB_URL);
        config.setUsername(DB_USER);
        config.setPassword(DB_PASSWORD);
        config.setMaximumPoolSize(maxPoolSize);
        config.setMinimumIdle(minIdle);
        setHikariConfig(config);
        
        this.dataSource = new HikariDataSource(config);
    }
    
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
    
    public void shutdown() {
        if (dataSource instanceof HikariDataSource) {
            ((HikariDataSource) dataSource).close();
        }
    }
}
```

### 37. How would you implement database caching?
```java
public class DatabaseCache {
    private final Map<String, List<Object>> cache = new ConcurrentHashMap<>();
    private final long cacheTimeout = 300000; // 5 minutes
    
    public void cache(String key, Object value) {
        cache.put(key, value);
    }
    
    public Object getCached(String key) {
        CacheEntry entry = cache.get(key);
        if (entry != null && 
            (System.currentTimeMillis() - entry.timestamp) < cacheTimeout) {
                return entry.value;
            }
            cache.remove(key);
            return null;
        }
    }
    
    public void clearCache() {
        cache.clear();
    }
}
```

## Summary

JDBC is essential for database connectivity in Java applications. Key areas to master:
- **Connection Management**: Pooling, failover, health monitoring
- **Transaction Management**: ACID properties, isolation levels, savepoints
- **Performance**: Pooling, prepared statements, batch processing
- **Security**: SQL injection prevention, authentication, encryption
- **Data Migration**: Schema migration, data transfer
- **Error Handling**: Exception handling, connection recovery
- **Monitoring**: Performance monitoring, health checks
- **Best Practices**: Resource management, optimization techniques

Understanding JDBC internals is crucial for:
- Building robust database applications
- Ensuring data integrity and consistency
- Implementing proper error handling
- Optimizing database performance
- Securing database access
- Managing database connections effectively in production
