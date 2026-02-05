<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.sql.*, javax.sql.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>

<!DOCTYPE html>
<html>
<head>
    <title>Database Integration</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { background: white; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .btn { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; }
        .form-group { margin-bottom: 15px; }
        .form-control { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        .table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background: #f4f4f4; }
        .error { color: red; }
        .success { color: green; }
    </style>
</head>
<body>
    <h1>Database Integration</h1>
    
    <!-- JSTL SQL Setup -->
    <sql:setDataSource var="dataSource" 
                       driver="org.h2.Driver"
                       url="jdbc:h2:mem:testdb"
                       user="sa"
                       password="" />
    
    <sql:query var="users" dataSource="${dataSource}">
        SELECT * FROM users ORDER BY id
    </sql:query>
    
    <div class="card">
        <h2>Database Connection Information</h2>
        <p>Database URL: jdbc:h2:mem:testdb</p>
        <p>Driver: org.h2.Driver</p>
        <p>User: sa</p>
        <p>Connection Status: 
            <%
                Connection conn = null;
                try {
                    Class.forName("org.h2.Driver");
                    conn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
                    out.println("<span class='success'>Connected</span>");
                    
                    // Create table if not exists
                    Statement stmt = conn.createStatement();
                    stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                                "name VARCHAR(100), " +
                                "email VARCHAR(100), " +
                                "age INT, " +
                                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
                    
                    // Insert sample data if table is empty
                    ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
                    if (rs.next() && rs.getInt(1) == 0) {
                        stmt.execute("INSERT INTO users (name, email, age) VALUES " +
                                   "('John Doe', 'john@example.com', 30), " +
                                   "('Jane Smith', 'jane@example.com', 25), " +
                                   "('Bob Johnson', 'bob@example.com', 35)");
                    }
                    rs.close();
                    stmt.close();
                    
                } catch (Exception e) {
                    out.println("<span class='error'>Error: " + e.getMessage() + "</span>");
                } finally {
                    if (conn != null) {
                        try {
                            conn.close();
                        } catch (SQLException e) {
                            // Ignore
                        }
                    }
                }
            %>
        </p>
    </div>
    
    <div class="card">
        <h2>Users Table (JSTL SQL)</h2>
        <table class="table">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Age</th>
                <th>Created At</th>
            </tr>
            <c:forEach var="user" items="${users.rows}">
                <tr>
                    <td>${user.id}</td>
                    <td>${user.name}</td>
                    <td>${user.email}</td>
                    <td>${user.age}</td>
                    <td>${user.created_at}</td>
                </tr>
            </c:forEach>
        </table>
    </div>
    
    <div class="card">
        <h2>Add New User</h2>
        <form method="post" action="database.jsp">
            <div class="form-group">
                <label>Name:</label>
                <input type="text" name="name" class="form-control" required />
            </div>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" class="form-control" required />
            </div>
            <div class="form-group">
                <label>Age:</label>
                <input type="number" name="age" class="form-control" required />
            </div>
            <button type="submit" name="action" value="add" class="btn">Add User</button>
        </form>
        
        <%
            String action = request.getParameter("action");
            if ("add".equals(action)) {
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String ageStr = request.getParameter("age");
                
                if (name != null && email != null && ageStr != null) {
                    try {
                        int age = Integer.parseInt(ageStr);
                        
                        Class.forName("org.h2.Driver");
                        try (Connection dbConn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
                             PreparedStatement pstmt = dbConn.prepareStatement(
                                 "INSERT INTO users (name, email, age) VALUES (?, ?, ?)")) {
                            
                            pstmt.setString(1, name);
                            pstmt.setString(2, email);
                            pstmt.setInt(3, age);
                            
                            int rowsAffected = pstmt.executeUpdate();
                            if (rowsAffected > 0) {
                                out.println("<p class='success'>User added successfully!</p>");
                            } else {
                                out.println("<p class='error'>Failed to add user</p>");
                            }
                        }
                    } catch (Exception e) {
                        out.println("<p class='error'>Error: " + e.getMessage() + "</p>");
                    }
                }
            }
        %>
    </div>
    
    <div class="card">
        <h2>Update User</h2>
        <form method="post" action="database.jsp">
            <div class="form-group">
                <label>User ID:</label>
                <input type="number" name="updateId" class="form-control" required />
            </div>
            <div class="form-group">
                <label>New Name:</label>
                <input type="text" name="updateName" class="form-control" required />
            </div>
            <div class="form-group">
                <label>New Email:</label>
                <input type="email" name="updateEmail" class="form-control" required />
            </div>
            <button type="submit" name="action" value="update" class="btn">Update User</button>
        </form>
        
        <%
            if ("update".equals(action)) {
                String updateIdStr = request.getParameter("updateId");
                String updateName = request.getParameter("updateName");
                String updateEmail = request.getParameter("updateEmail");
                
                if (updateIdStr != null && updateName != null && updateEmail != null) {
                    try {
                        int updateId = Integer.parseInt(updateIdStr);
                        
                        Class.forName("org.h2.Driver");
                        try (Connection dbConn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
                             PreparedStatement pstmt = dbConn.prepareStatement(
                                 "UPDATE users SET name = ?, email = ? WHERE id = ?")) {
                            
                            pstmt.setString(1, updateName);
                            pstmt.setString(2, updateEmail);
                            pstmt.setInt(3, updateId);
                            
                            int rowsAffected = pstmt.executeUpdate();
                            if (rowsAffected > 0) {
                                out.println("<p class='success'>User updated successfully!</p>");
                            } else {
                                out.println("<p class='error'>User not found</p>");
                            }
                        }
                    } catch (Exception e) {
                        out.println("<p class='error'>Error: " + e.getMessage() + "</p>");
                    }
                }
            }
        %>
    </div>
    
    <div class="card">
        <h2>Delete User</h2>
        <form method="post" action="database.jsp">
            <div class="form-group">
                <label>User ID:</label>
                <input type="number" name="deleteId" class="form-control" required />
            </div>
            <button type="submit" name="action" value="delete" class="btn" 
                    style="background: #dc3545;" onclick="return confirm('Are you sure?')">Delete User</button>
        </form>
        
        <%
            if ("delete".equals(action)) {
                String deleteIdStr = request.getParameter("deleteId");
                
                if (deleteIdStr != null) {
                    try {
                        int deleteId = Integer.parseInt(deleteIdStr);
                        
                        Class.forName("org.h2.Driver");
                        try (Connection dbConn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
                             PreparedStatement pstmt = dbConn.prepareStatement(
                                 "DELETE FROM users WHERE id = ?")) {
                            
                            pstmt.setInt(1, deleteId);
                            
                            int rowsAffected = pstmt.executeUpdate();
                            if (rowsAffected > 0) {
                                out.println("<p class='success'>User deleted successfully!</p>");
                            } else {
                                out.println("<p class='error'>User not found</p>");
                            }
                        }
                    } catch (Exception e) {
                        out.println("<p class='error'>Error: " + e.getMessage() + "</p>");
                    }
                }
            }
        %>
    </div>
    
    <div class="card">
        <h2>Database Operations with JDBC</h2>
        <%
            try {
                Class.forName("org.h2.Driver");
                try (Connection dbConn = DriverManager.getConnection("jdbc:h2:mem:testdb", "sa", "");
                     Statement stmt = dbConn.createStatement()) {
                    
                    // Get database metadata
                    DatabaseMetaData metaData = dbConn.getMetaData();
                    out.println("<p><strong>Database Product:</strong> " + metaData.getDatabaseProductName() + "</p>");
                    out.println("<p><strong>Database Version:</strong> " + metaData.getDatabaseProductVersion() + "</p>");
                    out.println("<p><strong>Driver Name:</strong> " + metaData.getDriverName() + "</p>");
                    
                    // Get table information
                    ResultSet tables = metaData.getTables(null, null, "USERS", new String[]{"TABLE"});
                    if (tables.next()) {
                        out.println("<p><strong>Table USERS exists</strong></p>");
                        
                        // Get column information
                        ResultSet columns = metaData.getColumns(null, null, "USERS", null);
                        out.println("<p><strong>Columns:</strong></p><ul>");
                        while (columns.next()) {
                            out.println("<li>" + columns.getString("COLUMN_NAME") + 
                                      " (" + columns.getString("TYPE_NAME") + 
                                      " " + columns.getInt("COLUMN_SIZE") + ")</li>");
                        }
                        out.println("</ul>");
                    }
                    
                    // Get row count
                    ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
                    if (rs.next()) {
                        out.println("<p><strong>Total Users:</strong> " + rs.getInt(1) + "</p>");
                    }
                    rs.close();
                }
            } catch (Exception e) {
                out.println("<p class='error'>Database error: " + e.getMessage() + "</p>");
            }
        %>
    </div>
</body>
</html>
