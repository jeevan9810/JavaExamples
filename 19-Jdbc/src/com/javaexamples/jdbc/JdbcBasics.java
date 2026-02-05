/**
 * JdbcBasics - Comprehensive demonstration of JDBC (Java Database Connectivity)
 * 
 * This program demonstrates:
 * - Database connections and connection pooling
 * - CRUD operations (Create, Read, Update, Delete)
 * - Prepared statements and parameterized queries
 * - Transaction management
 * - Batch processing
 * - Stored procedures and callable statements
 * - ResultSet handling and metadata
 * - Connection management and best practices
 * - Exception handling and error management
 */

import java.sql.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class JdbcBasics {
    
    private static final String DB_URL = "jdbc:h2:mem:testdb";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";
    
    public static void main(String[] args) {
        System.out.println("=== JDBC Basics ===\n");
        
        // Demonstrate database connections
        demonstrateDatabaseConnections();
        
        // Demonstrate CRUD operations
        demonstrateCrudOperations();
        
        // Demonstrate prepared statements
        demonstratePreparedStatements();
        
        // Demonstrate transactions
        demonstrateTransactions();
        
        // Demonstrate batch processing
        demonstrateBatchProcessing();
        
        // Demonstrate metadata
        demonstrateMetadata();
        
        // Demonstrate connection pooling
        demonstrateConnectionPooling();
        
        // Demonstrate best practices
        demonstrateBestPractices();
        
        System.out.println("JDBC basics demonstration completed!");
    }
    
    // Demonstrate database connections
    private static void demonstrateDatabaseConnections() {
        System.out.println("--- Database Connections ---");
        
        // Basic connection
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            System.out.println("Database connection established: " + conn);
            System.out.println("Database product name: " + conn.getMetaData().getDatabaseProductName());
            System.out.println("Database version: " + conn.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
        
        // Connection with properties
        Properties props = new Properties();
        props.setProperty("user", DB_USER);
        props.setProperty("password", DB_PASSWORD);
        props.setProperty("useSSL", "false");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, props)) {
            System.out.println("Connection with properties: " + conn);
        } catch (SQLException e) {
            System.err.println("Properties connection failed: " + e.getMessage());
        }
        
        // Driver information
        try {
            Driver driver = DriverManager.getDriver("org.h2.Driver");
            System.out.println("Driver version: " + driver.getMajorVersion() + "." + driver.getMinorVersion());
        } catch (SQLException e) {
            System.err.println("Driver info failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate CRUD operations
    private static void demonstrateCrudOperations() {
        System.out.println("--- CRUD Operations ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Create table
            createTable(conn);
            
            // Create records
            insertRecords(conn);
            
            // Read records
            readRecords(conn);
            
            // Update records
            updateRecords(conn);
            
            // Delete records
            deleteRecords(conn);
            
        } catch (SQLException e) {
            System.err.println("CRUD operations failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate prepared statements
    private static void demonstratePreparedStatements() {
        System.out.println("--- Prepared Statements ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Create table
            createTable(conn);
            
            // Insert with prepared statement
            String insertSql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, "John Doe");
                pstmt.setString(2, "john@example.com");
                pstmt.setInt(3, 30);
                
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("Prepared insert affected " + rowsAffected + " rows");
                
                // Batch insert
                for (int i = 0; i < 5; i++) {
                    pstmt.setString(1, "User " + i);
                    pstmt.setString(2, "user" + i + "@example.com");
                    pstmt.setInt(3, 20 + i);
                    pstmt.addBatch();
                }
                
                int[] batchRows = pstmt.executeBatch();
                System.out.println("Batch insert affected " + batchRows.length + " rows");
            }
            
            // Update with prepared statement
            String updateSql = "UPDATE users SET age = ? WHERE name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                pstmt.setInt(1, 35);
                pstmt.setString(2, "John Doe");
                
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("Prepared update affected " + rowsAffected + " rows");
            }
            
            // Delete with prepared statement
            String deleteSql = "DELETE FROM users WHERE name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
                pstmt.setString(1, "John Doe");
                
                int rowsAffected = pstmt.executeUpdate();
                System.out.println("Prepared delete affected " + rowsAffected + " rows");
            }
            
            // Query with prepared statement
            String querySql = "SELECT * FROM users WHERE age > ?";
            try (PreparedStatement pstmt = conn.prepareStatement(querySql)) {
                pstmt.setInt(1, 25);
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    System.out.println("Users over 25:");
                    while (rs.next()) {
                        System.out.println("  " + rs.getString("name") + 
                                         " (" + rs.getString("email") + ")" +
                                         ", Age: " + rs.getInt("age"));
                    }
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Prepared statements failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate transactions
    private static void demonstrateTransactions() {
        System.out.println("--- Transactions ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Create table
            createTable(conn);
            
            // Auto-commit vs manual transactions
            System.out.println("Auto-commit: " + conn.getAutoCommit());
            
            // Manual transaction
            conn.setAutoCommit(false);
            
            try {
                // Transfer funds
                transferFunds(conn, "Alice", "Bob", 100.0);
                System.out.println("Funds transferred successfully");
            } catch (SQLException e) {
                System.err.println("Transfer failed: " + e.getMessage());
                conn.rollback();
            }
            
            conn.commit();
            conn.setAutoCommit(true);
            
            // Transaction isolation levels
            DatabaseMetaData metaData = conn.getMetaData();
            System.out.println("Default transaction isolation: " + metaData.getDefaultTransactionIsolation());
            
            // Savepoint
            conn.setAutoCommit(false);
            Savepoint savepoint = conn.setSavepoint();
            
            try {
                updateRecords(conn);
                conn.rollback(savepoint);
                System.out.println("Rolled back to savepoint");
            } catch (SQLException e) {
                System.err.println("Rollback failed: " + e.getMessage());
            }
            
            conn.commit();
            conn.setAutoCommit(true);
            
        } catch (SQLException e) {
            System.err.println("Transaction demonstration failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate batch processing
    private static void demonstrateBatchProcessing() {
        System.out.println("--- Batch Processing ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            createTable(conn);
            
            // Batch insert with PreparedStatement
            String insertSql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                conn.setAutoCommit(false);
                
                // Add batch operations
                for (int i = 0; i < 1000; i++) {
                    pstmt.setString(1, "User" + i);
                    pstmt.setString(2, "user" + i + "@example.com");
                    pstmt.setInt(3, 20 + i);
                    pstmt.addBatch();
                }
                
                int[] batchResults = pstmt.executeBatch();
                System.out.println("Batch insert: " + batchResults.length + " rows affected");
                
                conn.commit();
            }
            
            // Batch update
            String updateSql = "UPDATE users SET age = age + 1 WHERE name = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
                    conn.setAutoCommit(false);
                    
                    for (int i = 0; i < 100; i++) {
                        pstmt.setInt(1, i);
                        pstmt.addBatch();
                    }
                    
                    int[] updateResults = pstmt.executeBatch();
                    System.out.println("Batch update: " + updateResults.length + " rows affected");
                    
                    conn.commit();
            }
            
        } catch (SQLException e) {
            System.err.println("Batch processing failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate metadata
    private static void demonstrateMetadata() {
        System.out.println("--- Metadata ---");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            DatabaseMetaData metaData = conn.getMetaData();
            
            // Database information
            System.out.println("Database name: " + metaData.getDatabaseProductName());
            System.out.println("Database version: " + metaData.getDatabaseProductVersion());
            System.out.println("Driver name: " + metaData.getDriverName());
            System.out.println("Driver version: " + metaData.getDriverVersion());
            
            // Table information
            ResultSet tables = metaData.getTables(null, null, null, new String[]{"TABLE"});
            System.out.println("Tables:");
            while (tables.next()) {
                System.out.println("  " + tables.getString("TABLE_NAME"));
            }
            
            // Column information
            ResultSet columns = metaData.getColumns(null, null, "users", null);
            System.out.println("Columns in users table:");
            while (columns.next()) {
                System.out.println("  " + columns.getString("COLUMN_NAME") + 
                                 " (" + columns.getString("TYPE_NAME") + ")" +
                                 " Size: " + columns.getInt("COLUMN_SIZE") +
                                 " Nullable: " + columns.getBoolean("NULLABLE"));
            }
            
            // Primary key information
            ResultSet primaryKeys = metaData.getPrimaryKeys(null, null, "users");
            System.out.println("Primary keys in users table:");
            while (primaryKeys.next()) {
                System.out.println("  " + primaryKeys.getString("COLUMN_NAME") + 
                                 " (" + primaryKeys.getString("PK_NAME") + ")");
            }
            
            // Foreign key information
            ResultSet importedKeys = metaData.getImportedKeys(null, null, "users");
            System.out.println("Imported keys in users table:");
            while (importedKeys.next()) {
                System.out.println("  " + importedKeys.getString("PKTABLE_NAME") + 
                                 "." + importedKeys.getString("PKCOLUMN_NAME") + " -> " +
                                 importedKeys.getString("FKTABLE_NAME") + "." + importedKeys.getString("FKCOLUMN_NAME"));
            }
            
        } catch (SQLException e) {
            System.err.println("Metadata retrieval failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate connection pooling
    private static void demonstrateConnectionPooling() {
        System.out.println("--- Connection Pooling ---");
        
        // Basic connection pool
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl(DB_URL);
        dataSource.setUsername(DB_USER);
        dataSource.setPassword(DB_PASSWORD);
        
        try (Connection conn = dataSource.getConnection()) {
            System.out.println("Pooled connection: " + conn);
            createTable(conn);
            insertRecords(conn);
        } catch (SQLException e) {
            System.err.println("Connection pool failed: " + e.getMessage());
        }
        
        // HikariCP connection pool (if available)
        try {
            HikariDataSource hikariDS = new HikariDataSource();
            hikariDS.setJdbcUrl(DB_URL);
            hikariDS.setUsername(DB_USER);
            hikariDS.setPassword(DB_PASSWORD);
            hikariDS.setMaximumPoolSize(10);
            hikariDS.setConnectionTimeout(30000);
            
            try (Connection conn = hikariDS.getConnection()) {
                System.out.println("HikariCP connection: " + conn);
                createTable(conn);
                insertRecords(conn);
            } catch (SQLException e) {
                System.err.println("HikariCP connection failed: " + e.getMessage());
            }
            
        } catch (Exception e) {
            System.err.println("HikariCP not available: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Demonstrate best practices
    private static void demonstrateBestPractices() {
        System.out.println("--- Best Practices ---");
        
        // Resource management
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            // Always use try-with-resources
            try (Statement stmt = conn.createStatement()) {
                // Execute query
                ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
                if (rs.next()) {
                    System.out.println("Total users: " + rs.getInt(1));
                }
            }
            
            // Use connection pool for production
            System.out.println("Use connection pooling in production");
            
            // Use prepared statements for repeated queries
            System.out.println("Use prepared statements for repeated queries");
            
            // Handle exceptions properly
            System.out.println("Always handle exceptions properly");
            
        } catch (SQLException e) {
            System.err.println("Best practices demo failed: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    // Helper methods
    
    private static void createTable(Connection conn) throws SQLException {
        String createTableSql = """
            CREATE TABLE IF NOT EXISTS users (
                id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100) NOT NULL,
                email VARCHAR(100) UNIQUE NOT NULL,
                age INT NOT NULL,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """;
        
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSql);
        }
    }
    
    private static void insertRecords(Connection conn) throws SQLException {
        String insertSql = "INSERT INTO users (name, email, age) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
            pstmt.setString(1, "Alice");
            pstmt.setString(2, "alice@example.com");
            pstmt.setInt(3, 28);
            pstmt.executeUpdate();
            
            pstmt.setString(1, "Bob");
            pstmt.setString(2, "bob@example.com");
            pstmt.setInt(3, 32);
            pstmt.executeUpdate();
            
            pstmt.setString(1, "Charlie");
            pstmt.setString(2, "charlie@example.com");
            pstmt.setInt(3, 35);
            pstmt.executeUpdate();
        }
    }
    
    private static void readRecords(Connection conn) throws SQLException {
        String selectSql = "SELECT * FROM users ORDER BY id";
        
        try (Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(selectSql);
            
            System.out.println("All users:");
            while (rs.next()) {
                System.out.println("  ID: " + rs.getInt("id") + 
                                 ", Name: " + rs.getString("name") +
                                 ", Email: " + rs.getString("email") +
                                 ", Age: " + rs.getInt("age") +
                                 ", Created: " + rs.getTimestamp("created_at"));
            }
            
        } catch (SQLException e) {
            System.err.println("Read failed: " + e.getMessage());
        }
    }
    
    private static void updateRecords(Connection conn) throws SQLException {
        String updateSql = "UPDATE users SET age = ? WHERE name = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(updateSql)) {
            pstmt.setInt(1, 30);
            pstmt.setString(2, "Alice");
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Updated " + rowsAffected + " rows for Alice");
        }
    }
    
    private static void deleteRecords(Connection conn) throws SQLException {
        String deleteSql = "DELETE FROM users WHERE name = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(deleteSql)) {
            pstmt.setString(1, "Charlie");
            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Deleted " + rowsAffected + " rows for Charlie");
        }
    }
    
    private static void transferFunds(Connection conn, String fromUser, String toUser, double amount) throws SQLException {
        // Check if sender has sufficient funds
        String checkSql = "SELECT balance FROM accounts WHERE username = ?";
        
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setString(1, fromUser);
            
            try (ResultSet rs = checkStmt.executeQuery()) {
                if (rs.next() && rs.getDouble("balance") >= amount) {
                    // Deduct from sender
                    String deductSql = "UPDATE accounts SET balance = balance - ? WHERE username = ?";
                    try (PreparedStatement deductStmt = conn.prepareStatement(deductSql)) {
                        deductStmt.setDouble(1, amount);
                        deductStmt.setString(2, fromUser);
                        int rowsAffected = deductStmt.executeUpdate();
                        
                        if (rowsAffected > 0) {
                            // Add to receiver
                            String addSql = "UPDATE accounts SET balance = balance + ? WHERE username = ?";
                            try (PreparedStatement addStmt = conn.prepareStatement(addSql)) {
                                addStmt.setDouble(1, amount);
                                addStmt.setString(2, toUser);
                                addStmt.executeUpdate();
                                System.out.println("Funds transferred: " + amount + " from " + fromUser + " to " + toUser);
                            }
                        }
                    } else {
                        System.out.println("Insufficient funds for transfer");
                    }
                }
            }
        }
    }
}

// Supporting classes for connection pooling

class HikariDataSource {
    private String jdbcUrl;
    private String username;
    private String password;
    private int maximumPoolSize;
    private int connectionTimeout;
    
    // Getters and setters
    public void setJdbcUrl(String jdbcUrl) { this.jdbcUrl = jdbcUrl; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setMaximumPoolSize(int maximumPoolSize) { this.maximumPoolSize = maximumPoolSize; }
    public void setConnectionTimeout(int connectionTimeout) { this.connectionTimeout = connectionTimeout; }
    
    public String getJdbcUrl() { return jdbcUrl; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getMaximumPoolSize() { return maximumPoolSize; }
    public int getConnectionTimeout() { return connectionTimeout; }
    
    public Connection getConnection() throws SQLException {
        // In real implementation, this would create a connection
        // For demo, return a mock connection
        return DriverManager.getConnection(jdbcUrl, username, password);
    }
}
