/**
 * DatabaseManager - Comprehensive database management system
 * 
 * This program demonstrates:
 * - Database connection management
 * - CRUD operations with connection pooling
 * - Transaction management
 * - Batch processing
 * - Database schema management
 * - Migration support
 * - Backup and restore functionality
 * - Performance monitoring
 * - Error handling and recovery
 * - Connection health monitoring
 * - Multi-database support
 */

import java.sql.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

public class DatabaseManager {
    
    private final Map<String, ConnectionPool> connectionPools;
    private final Map<String, String> databaseSchemas;
    private final Map<String, String> migrationScripts;
    
    public DatabaseManager() {
        this.connectionPools = new HashMap<>();
        this.databaseSchemas = new HashMap<>();
        this.migrationScripts = new HashMap<>();
        
        // Initialize default database connections
        initializeDatabase("default", DB_URL, DB_USER, DB_PASSWORD);
        initializeDatabase("analytics", DB_URL + "analytics", DB_USER, DB_PASSWORD);
    }
    
    public void initializeDatabase(String name, String url, String username, String password) {
        if (!connectionPools.containsKey(name)) {
            try {
                BasicDataSource dataSource = new BasicDataSource();
                dataSource.setUrl(url);
                dataSource.setUsername(username);
                dataSource.setPassword(password);
                
                ConnectionPool pool = new ConnectionPool(dataSource);
                connectionPools.put(name, pool);
                
                System.out.println("Initialized database: " + name);
                System.out.println("URL: " + url);
            } catch (SQLException e) {
                System.err.println("Failed to initialize database " + name + ": " + e.getMessage());
            }
        }
    }
    
    public Connection getConnection(String dbName) throws SQLException {
        ConnectionPool pool = connectionPools.get(dbName);
        if (pool == null) {
            throw new SQLException("Database not initialized: " + dbName);
        }
        return pool.getConnection();
    }
    
    public void executeTransaction(String dbName, TransactionCallback callback) throws SQLException {
        Connection conn = getConnection(dbName);
        try {
            conn.setAutoCommit(false);
            
            callback.execute(conn);
            
            conn.commit();
        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException se) {
                throw new SQLException("Transaction failed: " + e.getMessage(), se);
            }
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    // Log error but don't propagate
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
    
    public List<Map<String, Object>> executeQuery(String dbName, String sql, Object... params) throws SQLException {
        Connection conn = getConnection(dbName);
        try {
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                // Set parameters
                for (int i = 0; i < params.length; i++) {
                    pstmt.setObject(i + 1, params[i]);
                }
                
                try (ResultSet rs = pstmt.executeQuery()) {
                    List<Map<String, Object>> results = new ArrayList<>();
                    ResultSetMetaData metaData = rs.getMetaData();
                    int columnCount = metaData.getColumnCount();
                    
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= columnCount; i++) {
                            String columnName = metaData.getColumnName(i);
                            Object value = rs.getObject(i);
                            row.put(columnName, value);
                        }
                        results.add(row);
                    }
                    return results;
                }
                
                pstmt.close();
            }
        } catch (SQLException e) {
            System.err.println("Query failed: " + e.getMessage());
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
    
    public int executeUpdate(String dbName, String sql, Object... params) throws SQLException {
        Connection conn = getConnection(dbName);
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
            
            int rowsAffected = pstmt.executeUpdate();
            pstmt.close();
            return rowsAffected;
        } catch (SQLException e) {
            System.err.println("Update failed: " + e.getMessage());
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
    
    public void executeBatch(String dbName, String sql, List<Object[]> paramsList) throws SQLException {
        Connection conn = getConnection(dbName);
        try {
            conn.setAutoCommit(false);
            
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                for (Object[] params : paramsList) {
                    for (int i = 0; i < paramsList.size(); i++) {
                        Object[] params = paramsList.get(i);
                        for (int j = 0; j < params.length; j++) {
                            pstmt.setObject(j + 1, params[j]);
                        }
                    }
                }
                
                int[] results = pstmt.executeBatch();
                System.out.println("Batch executed: " + results.length + " rows affected");
                
                conn.commit();
            } catch (SQLException e) {
                System.err.println("Batch failed: " + e.getMessage());
                throw e;
            } finally {
                if (conn != null) {
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        System.err.println("Error closing connection: " + e.getMessage());
                    }
                }
            }
        }
    }
    
    public void backupDatabase(String dbName) throws SQLException {
        Connection conn = getConnection(dbName);
        try {
            DatabaseBackup.backup(conn, dbName + "_backup_" + System.currentTimeMillis());
        } catch (SQLException e) {
            System.err.println("Backup failed: " + e.getMessage());
        }
    }
    
    public void restoreDatabase(String dbName, String backupFile) throws SQLException {
        Connection conn = getConnection(dbName);
        try {
            DatabaseBackup.restore(conn, backupFile);
        } catch (SQLException e) {
            System.err.println("Restore failed: " + e.getMessage());
        }
    }
    
    // Transaction callback interface
    @FunctionalInterface
    interface TransactionCallback {
        void execute(Connection conn) throws SQLException;
    }
    
    // Database backup utility
    static class DatabaseBackup {
        public static void backup(Connection conn, String backupFile) throws SQLException {
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery("SELECT * FROM users");
                try (FileWriter writer = new FileWriter(backupFile)) {
                    // Write schema
                    DatabaseMetaData metaData = conn.getMetaData();
                    writer.write("-- Database Backup\n");
                    
                    // Write table definitions
                    ResultSet tables = metaData.getTables(null, null, new String[]{"TABLE"});
                    while (tables.next()) {
                        String tableName = tables.getString("TABLE_NAME");
                        writer.write("-- Table: " + tableName + "\n");
                        
                        ResultSet columns = metaData.getColumns(null, null, tableName, new String[]{"COLUMN"});
                        while (columns.next()) {
                            writer.write("  " + columns.getString("COLUMN_NAME") + " " + 
                                         columns.getString("TYPE_NAME") + " " +
                                         columns.getString("COLUMN_SIZE") + " " +
                                         (columns.getBoolean("NULLABLE") ? "NULLABLE" : "NOT NULLABLE"));
                            writer.write("\n");
                        }
                        writer.write("\n");
                    }
                    
                    // Write data
                    writer.write("\n-- Data for table: " + tableName + "\n");
                    
                    String selectSql = "SELECT * FROM " + tableName;
                    try (ResultSet rs = stmt.executeQuery(selectSql)) {
                        while (rs.next()) {
                            writer.write("INSERT INTO " + tableName + " VALUES (");
                            
                            for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                                writer.write("'" + rs.getString(i) + "'");
                                if (i < rs.getMetaData().getColumnCount()) {
                                    writer.write(", ");
                                }
                            }
                            writer.write(");\n");
                        }
                    }
                    
                    writer.close();
                }
            }
        } catch (IOException e) {
                    throw new SQLException("Backup failed: " + e.getMessage(), e);
            }
        }
        
        static void restore(Connection conn, String backupFile) throws SQLException {
            try (Statement stmt = conn.createStatement()) {
                ScriptReader reader = new ScriptReader(new FileReader(backupFile));
                StringBuilder sql = new StringBuilder();
                
                String line;
                while ((line = reader.readLine()) != null) {
                    sql.append(line).append("\n");
                }
                
                // Execute restoration script
                String[] statements = sql.toString().split(";");
                for (String statement : statements) {
                    if (!statement.trim().isEmpty()) {
                        stmt.executeUpdate(statement);
                    }
                }
                
                stmt.close();
            }
        } catch (IOException e) {
                throw new SQLException("Restore failed: " + e.getMessage(), e);
            }
        }
    }
    
    // Performance monitoring
    public static class PerformanceMonitor {
        private final Map<String, Long> queryTimes = new HashMap<>();
        private final Map<String, Long> batchTimes = new HashMap<>();
        private final Map<String, Long> errorCounts = new HashMap<>();
        
        public static void recordQuery(String query, long time) {
            queryTimes.merge(query, time, Long::sum);
        }
        
        public static void recordBatch(String query, long time) {
            batchTimes.merge(query, time, Long::sum);
        }
        
        public static void recordError(String error, long time) {
            errorCounts.merge(error, time, Long::sum);
        }
        
        public static void printStats() {
            System.out.println("=== Performance Statistics ===");
            
            System.out.println("Query Times:");
            queryTimes.forEach((query, time) -> 
                System.out.println("  " + query + ": " + time + "ms"));
            
            System.out.println("Batch Times:");
            batchTimes.forEach((query, time) -> 
                System.out.println("  " + query + ": " + time + "ms"));
            
            System.out.println("Error Counts:");
            errorCounts.forEach((error, count) -> 
                System.out.println("  " + error + ": " + count));
            
            System.out.println("Total queries: " + queryTimes.size());
            System.out.println("Total batches: " + batchTimes.size());
        }
    }
    
    // Connection health monitor
    public static class ConnectionHealthMonitor {
        private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        private final Map<Connection, Long> lastActivity = new HashMap<>();
        
        public void startMonitoring() {
            scheduler.scheduleAtFixedRate(() -> {
                checkConnectionHealth();
            }, 30, TimeUnit.SECONDS);
        }
        
        private void checkConnectionHealth() {
            long currentTime = System.currentTimeMillis();
            
            for (Map.Entry<Connection, Long> entry : lastActivity.entrySet()) {
                Connection conn = entry.getKey();
                long lastActivity = entry.getValue();
                long timeSinceLastUse = currentTime - lastActivity;
                
                if (timeSinceLastUse > 300000) { // 5 minutes
                    System.out.println("Stale connection detected: " + conn);
                    try {
                        conn.close();
                    } catch (SQLException e) {
                        System.err.println("Error closing stale connection: " + e.getMessage());
                    }
                }
            }
        }
        
        public void stopMonitoring() {
            scheduler.shutdown();
        }
    }
}
