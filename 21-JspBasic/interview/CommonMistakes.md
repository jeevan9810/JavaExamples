# Common Mistakes with JSP

## 1. Overusing Scriptlets

### Mistake
```jsp
<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<html>
<body>
    <%
        // Business logic in JSP
        List<User> users = userService.getAllUsers();
        for (User user : users) {
            out.println("<div class='user'>");
            out.println("<h3>" + user.getName() + "</h3>");
            out.println("<p>" + user.getEmail() + "</p>");
            out.println("</div>");
        }
    %>
</body>
</html>
```

### Problem
Mixing business logic with presentation makes code hard to maintain and test.

### Solution
```jsp
<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<body>
    <c:forEach var="user" items="${users}">
        <div class="user">
            <h3>${user.name}</h3>
            <p>${user.email}</p>
        </div>
    </c:forEach>
</body>
</html>
```

### Best Practice
Use JSTL and Expression Language instead of scriptlets. Keep business logic in servlets or service classes.

## 2. Not Using Proper Scopes

### Mistake
```jsp
<%
    // Using application scope for user-specific data
    application.setAttribute("currentUser", user);
    application.setAttribute("userPreferences", preferences);
%>
```

### Problem
Using wrong scope can cause data leakage and performance issues.

### Solution
```jsp
<%
    // Use appropriate scope
    session.setAttribute("currentUser", user);
    session.setAttribute("userPreferences", preferences);
    
    // Or use request scope for page-specific data
    request.setAttribute("pageData", data);
%>
```

### Best Practice
Choose the right scope:
- **page**: Page-specific data
- **request**: Request-specific data
- **session**: User session data
- **application**: Application-wide data

## 3. Not Handling Null Values

### Mistake
```jsp
<%
    User user = (User) session.getAttribute("user");
%>
<p>Welcome, <%= user.getName() %>!</p>
<p>Your email: <%= user.getEmail() %></p>
```

### Problem
Not checking for null values can cause NullPointerException.

### Solution
```jsp
<%
    User user = (User) session.getAttribute("user");
    if (user != null) {
        request.setAttribute("userName", user.getName());
        request.setAttribute("userEmail", user.getEmail());
    }
%>
<p>Welcome, ${userName}!</p>
<p>Your email: ${userEmail}</p>
```

### Best Practice
Always check for null values and provide default values.

## 4. Not Validating Input

### Mistake
```jsp
<%
    String userId = request.getParameter("userId");
    int id = Integer.parseInt(userId);
    User user = userService.getUser(id);
%>
```

### Problem
Not validating input can cause NumberFormatException and security issues.

### Solution
```jsp
<%
    String userId = request.getParameter("userId");
    if (userId != null && userId.matches("\\d+")) {
        try {
            int id = Integer.parseInt(userId);
            User user = userService.getUser(id);
            if (user != null) {
                request.setAttribute("user", user);
            } else {
                request.setAttribute("error", "User not found");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid user ID format");
        }
    } else {
        request.setAttribute("error", "User ID is required");
    }
%>
```

### Best Practice
Always validate and sanitize input parameters.

## 5. Not Closing Resources

### Mistake
```jsp
<%
    Connection conn = DriverManager.getConnection(url, user, password);
    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery("SELECT * FROM users");
    
    while (rs.next()) {
        // Process results
    }
    
    // Not closing resources
%>
```

### Problem
Not closing database connections can cause resource leaks.

### Solution
```jsp
<%
    try (Connection conn = DriverManager.getConnection(url, user, password);
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
        
        while (rs.next()) {
            // Process results
        }
    } catch (SQLException e) {
        request.setAttribute("error", "Database error: " + e.getMessage());
    }
%>
```

### Best Practice
Always use try-with-resources for automatic resource cleanup.

## 6. Not Using Proper Error Handling

### Mistake
```jsp
<%
    try {
        // Risky operation
        String result = riskyOperation();
        out.println("Result: " + result);
    } catch (Exception e) {
        // Generic error handling
        out.println("Error occurred");
    }
%>
```

### Problem
Generic error handling doesn't provide useful information for debugging.

### Solution
```jsp
<%
    try {
        String result = riskyOperation();
        request.setAttribute("result", result);
    } catch (SQLException e) {
        request.setAttribute("error", "Database error: " + e.getMessage());
        request.setAttribute("errorType", "database");
    } catch (IllegalArgumentException e) {
        request.setAttribute("error", "Invalid input: " + e.getMessage());
        request.setAttribute("errorType", "validation");
    } catch (Exception e) {
        request.setAttribute("error", "Unexpected error: " + e.getMessage());
        request.setAttribute("errorType", "system");
    }
%>
```

### Best Practice
Handle specific exceptions appropriately and provide meaningful error messages.

## 7. Not Using Output Encoding

### Mistake
```jsp
<%
    String userInput = request.getParameter("comment");
%>
<p>Comment: <%= userInput %></p>
```

### Problem
Not encoding output can lead to XSS attacks.

### Solution
```jsp
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<p>Comment: <c:out value="${param.comment}" escapeXml="true" /></p>
```

### Best Practice
Always encode user input when displaying it to prevent XSS attacks.

## 8. Not Using Connection Pooling

### Mistake
```jsp
<%
    // Creating new connection for each request
    Connection conn = DriverManager.getConnection(url, user, password);
    // Database operations
%>
```

### Problem
Creating new connections for each request is inefficient.

### Solution
```jsp
<%
    // Use connection pool
    DataSource dataSource = (DataSource) application.getAttribute("dataSource");
    try (Connection conn = dataSource.getConnection()) {
        // Database operations
    }
%>
```

### Best Practice
Always use connection pooling for database access.

## 9. Not Implementing Proper Session Management

### Mistake
```jsp
<%
    // Storing large objects in session
    List<User> allUsers = userService.getAllUsers();
    session.setAttribute("allUsers", allUsers);
    
    // Not setting session timeout
    session.setMaxInactiveInterval(-1); // Never expires
%>
```

### Problem
Storing large objects in session and not setting timeout can cause memory issues.

### Solution
```jsp
<%
    // Store only necessary data
    String userId = (String) session.getAttribute("userId");
    if (userId != null) {
        User user = userService.getUserById(userId);
        session.setAttribute("currentUser", user);
        session.setMaxInactiveInterval(30 * 60); // 30 minutes
    }
%>
```

### Best Practice
Store only necessary data in sessions and set reasonable timeouts.

## 10. Not Using Proper File Upload Handling

### Mistake
```jsp
<%
    Part filePart = request.getPart("file");
    String fileName = filePart.getSubmittedFileName();
    
    // No validation
    String filePath = "/uploads/" + fileName;
    filePart.write(filePath);
%>
```

### Problem
Not validating file uploads can cause security vulnerabilities.

### Solution
```jsp
<%
    Part filePart = request.getPart("file");
    String fileName = filePart.getSubmittedFileName();
    
    // Validate file
    if (fileName != null && !fileName.isEmpty()) {
        // Check file size
        if (filePart.getSize() > 10 * 1024 * 1024) {
            request.setAttribute("error", "File size too large");
            return;
        }
        
        // Check file type
        String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
        if (!Arrays.asList("jpg", "png", "pdf", "doc").contains(extension)) {
            request.setAttribute("error", "Invalid file type");
            return;
        }
        
        // Generate safe filename
        String safeFileName = UUID.randomUUID().toString() + "." + extension;
        String uploadPath = application.getRealPath("/uploads");
        String filePath = uploadPath + File.separator + safeFileName;
        
        filePart.write(filePath);
        request.setAttribute("success", "File uploaded successfully");
    }
%>
```

### Best Practice
Always validate file uploads: size, type, and filename.

## 11. Not Using Proper URL Encoding

### Mistake
```jsp
<%
    String data = request.getParameter("data");
    String url = "next.jsp?data=" + data;
%>
<a href="<%= url %>">Next</a>
```

### Problem
Not encoding URL parameters can cause issues with special characters.

### Solution
```jsp
<%
    String data = request.getParameter("data");
    String encodedData = URLEncoder.encode(data, "UTF-8");
    String url = "next.jsp?data=" + encodedData;
%>
<a href="<%= url %>">Next</a>
```

### Best Practice
Always encode URL parameters when constructing URLs.

## 12. Not Using Proper Character Encoding

### Mistake
```jsp
<%@ page language="java" contentType="text/html" %>
<%
    // Not setting character encoding
    String userInput = request.getParameter("input");
%>
<p>Input: <%= userInput %></p>
```

### Problem
Not setting proper character encoding can cause issues with non-ASCII characters.

### Solution
```jsp
<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%
    request.setCharacterEncoding("UTF-8");
    response.setCharacterEncoding("UTF-8");
    
    String userInput = request.getParameter("input");
%>
<p>Input: <c:out value="${param.input}" /></p>
```

### Best Practice
Always set UTF-8 encoding for proper character handling.

## 13. Not Using Proper Caching Strategy

### Mistake
```jsp
<%
    // No caching - always fetch from database
    List<User> users = userService.getAllUsers();
    request.setAttribute("users", users);
%>
```

### Problem
Not caching frequently accessed data can cause performance issues.

### Solution
```jsp
<%
    // Implement simple caching
    @SuppressWarnings("unchecked")
    List<User> cachedUsers = (List<User>) application.getAttribute("cachedUsers");
    long cacheTime = (Long) application.getAttribute("cacheTime");
    
    if (cachedUsers == null || (System.currentTimeMillis() - cacheTime) > 5 * 60 * 1000) {
        cachedUsers = userService.getAllUsers();
        application.setAttribute("cachedUsers", cachedUsers);
        application.setAttribute("cacheTime", System.currentTimeMillis());
    }
    
    request.setAttribute("users", cachedUsers);
%>
```

### Best Practice
Implement appropriate caching for frequently accessed data.

## 14. Not Using Proper Security Headers

### Mistake
```jsp
<%
    // No security headers
    String content = request.getParameter("content");
%>
<p>Content: <%= content %></p>
```

### Problem
Not setting security headers can make the application vulnerable.

### Solution
```jsp
<%
    // Set security headers
    response.setHeader("X-Content-Type-Options", "nosniff");
    response.setHeader("X-Frame-Options", "DENY");
    response.setHeader("X-XSS-Protection", "1; mode=block");
    response.setHeader("Content-Security-Policy", "default-src 'self'");
    
    String content = request.getParameter("content");
%>
<p>Content: <c:out value="${param.content}" /></p>
```

### Best Practice
Always set appropriate security headers.

## 15. Not Using Proper Database Transaction Management

### Mistake
```jsp
<%
    // No transaction management
    userService.updateUser(user);
    orderService.createOrder(order);
    paymentService.processPayment(payment);
%>
```

### Problem
Not using transactions can lead to data inconsistency.

### Solution
```jsp
<%
    Connection conn = null;
    try {
        conn = dataSource.getConnection();
        conn.setAutoCommit(false);
        
        userService.updateUser(conn, user);
        orderService.createOrder(conn, order);
        paymentService.processPayment(conn, payment);
        
        conn.commit();
    } catch (Exception e) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                // Log error
            }
        }
        request.setAttribute("error", "Transaction failed: " + e.getMessage());
    } finally {
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                // Log error
            }
        }
    }
%>
```

### Best Practice
Always use transactions for multi-step operations.

## Prevention Strategies

### Code Review Checklist
- [ ] Minimize scriptlet usage
- [ ] Use appropriate scopes
- [ ] Check for null values
- [ ] Validate all input
- [ ] Close resources properly
- [ ] Handle exceptions appropriately
- [ ] Encode output
- [ ] Use connection pooling
- [ ] Manage sessions properly
- [ ] Validate file uploads
- [ ] Encode URLs
- [ ] Set character encoding
- [ ] Implement caching
- [ ] Set security headers
- [ ] Use transactions

### Development Best Practices
1. **Separate Concerns**: Use MVC pattern
2. **Use JSTL**: Avoid scriptlets
3. **Validate Input**: Always validate user input
4. **Handle Errors**: Proper exception handling
5. **Secure Output**: Encode all output
6. **Manage Resources**: Proper resource cleanup
7. **Use Caching**: Implement appropriate caching
8. **Set Security**: Use security headers

### Testing Strategies
1. **Unit Testing**: Test business logic
2. **Integration Testing**: Test JSP with servlets
3. **Security Testing**: Test for vulnerabilities
4. **Performance Testing**: Test under load
5. **User Acceptance Testing**: Test user experience

### Refactoring Guidelines
1. **Extract Logic**: Move business logic to services
2. **Use Tags**: Replace scriptlets with custom tags
3. **Implement Caching**: Add appropriate caching
4. **Improve Security**: Add security measures
5. **Optimize Performance**: Improve response times

By avoiding these common mistakes and following best practices, you can create secure, maintainable, and high-performance JSP applications.
