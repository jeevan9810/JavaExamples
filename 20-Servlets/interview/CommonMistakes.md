# Common Mistakes with Java Servlets

## 1. Not Using Thread-Safe Collections

### Mistake
```java
public class UnsafeServlet extends HttpServlet {
    private List<String> userList = new ArrayList<>(); // Not thread-safe
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        userList.add(username); // Race condition
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Users: " + userList);
    }
}
```

### Problem
Using non-thread-safe collections in servlets can cause data corruption in multi-threaded environments.

### Solution
```java
public class SafeServlet extends HttpServlet {
    private List<String> userList = Collections.synchronizedList(new ArrayList<>());
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        userList.add(username); // Thread-safe
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Users: " + userList);
    }
}
```

### Best Practice
Always use thread-safe collections in servlets: `ConcurrentHashMap`, `CopyOnWriteArrayList`, `Collections.synchronizedList()`.

## 2. Not Closing Resources

### Mistake
```java
public class ResourceLeakServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM users");
        
        // Process results
        while (rs.next()) {
            // Process data
        }
        
        // Not closing resources
    }
}
```

### Problem
Not closing database connections, statements, and result sets causes resource leaks.

### Solution
```java
public class ResourceSafeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM users")) {
            
            while (rs.next()) {
                // Process data
            }
            
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}
```

### Best Practice
Always use try-with-resources for automatic resource cleanup.

## 3. Not Handling Concurrent Requests Properly

### Mistake
```java
public class UnsafeCounterServlet extends HttpServlet {
    private int counter = 0; // Not thread-safe
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        counter++; // Race condition
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Request count: " + counter);
    }
}
```

### Problem
Using instance variables in servlets can cause race conditions in multi-threaded environments.

### Solution
```java
public class SafeCounterServlet extends HttpServlet {
    private final AtomicInteger counter = new AtomicInteger(0);
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        int requestCount = counter.incrementAndGet(); // Thread-safe
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Request count: " + requestCount);
    }
}
```

### Best Practice
Use thread-safe classes: `AtomicInteger`, `AtomicLong`, `ConcurrentHashMap`, `CopyOnWriteArrayList`.

## 4. Not Validating Input

### Mistake
```java
public class ValidationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String userId = request.getParameter("userId");
        String amount = request.getParameter("amount");
        
        // No validation
        int userIdInt = Integer.parseInt(userId);
        double amountDouble = Double.parseDouble(amount);
        
        // Process payment
        processPayment(userIdInt, amountDouble);
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Payment processed for user: " + userId + ", amount: " + amount);
    }
}
```

### Problem
Not validating input can cause NumberFormatException, SQL injection, and security vulnerabilities.

### Solution
```java
public class ValidationServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String userId = request.getParameter("userId");
        String amount = request.getParameter("amount");
        
        // Validate input
        if (userId == null || !userId.matches("\\d+")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid user ID");
            return;
        }
        
        if (amount == null || !amount.matches("\\d+(\\.\\d+)?")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid amount");
            return;
        }
        
        try {
            int userIdInt = Integer.parseInt(userId);
            double amountDouble = Double.parseDouble(amount);
            
            // Validate business rules
            if (userIdInt < 1 || userIdInt > 1000) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "User ID out of range");
                return;
            }
            
            if (amountDouble < 0.01 || amountDouble > 10000) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Amount out of range");
                return;
            }
            
            // Process payment
            processPayment(userIdInt, amountDouble);
            
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.println("Payment processed for user: " + userId + ", amount: " + amount);
            
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number format");
        }
    }
    
    private void processPayment(int userId, double amount) {
        // Payment processing logic
    }
}
```

### Best Practice
Always validate all input parameters and use appropriate error handling.

## 5. Not Using Appropriate HTTP Methods

### Mistake
```java
public class HttpMethodServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Using POST for data modification
        String action = request.getParameter("action");
        String data = request.getParameter("data");
        
        // Process modification
        processData(action, data);
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Data modified: " + data);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Using GET for data retrieval
        String query = request.getParameter("query");
        
        // Retrieve data
        String result = retrieveData(query);
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Query result: " + result);
    }
}
```

### Problem
Using inappropriate HTTP methods violates REST principles and can cause unexpected behavior.

### Solution
```java
public class RestfulServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Use GET for data retrieval
        String query = request.getParameter("query");
        String result = retrieveData(query);
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(result);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Use POST for data creation/modification
        String json = readJsonFromRequest(request);
        User user = parseUserFromJson(json);
        
        User created = createUser(user);
        
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_CREATED);
        PrintWriter out = response.getWriter();
        out.println(toJson(created));
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Use PUT for data updates
        String json = readJsonFromRequest(request);
        User user = parseUserFromJson(json);
        
        String userId = request.getPathInfo().split("/")[1];
        user.setId(Integer.parseInt(userId));
        
        User updated = updateUser(user);
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(toJson(updated));
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Use DELETE for data deletion
        String userId = request.getPathInfo().split("/")[1];
        
        boolean deleted = deleteUser(Integer.parseInt(userId));
        
        if (deleted) {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
```

### Best Practice
Use appropriate HTTP methods: GET for retrieval, POST for creation, PUT for updates, DELETE for deletion.

## 6. Not Handling Session Properly

### Mistake
```java
public class SessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        // Storing large objects in session
        List<User> allUsers = userService.getAllUsers();
        session.setAttribute("allUsers", allUsers);
        
        // No session timeout
        session.setMaxInactiveInterval(-1); // Never expires
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Session created with " + allUsers.size() + " users");
    }
}
```

### Problem
Storing large objects in session and not setting timeout can cause memory leaks and security issues.

### Solution
```java
public class SessionServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        // Store only necessary data
        String userId = request.getParameter("userId");
        if (userId != null) {
            session.setAttribute("userId", userId);
            session.setAttribute("loginTime", new Date());
            session.setMaxInactiveInterval(30 * 60); // 30 minutes timeout
        }
        
        // Store minimal user info
        User user = userService.getUserById(Integer.parseInt(userId));
        if (user != null) {
            session.setAttribute("user", user);
        }
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Session created for user: " + userId);
    }
}
```

### Best Practice
Store only necessary data in sessions, set reasonable timeouts, and invalidate sessions when no longer needed.

## 7. Not Using Appropriate Error Handling

### Exception
```java
public class ErrorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Risky operation
            String result = riskyOperation();
            
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.println("Result: " + result);
            
        } catch (Exception e) {
            // Generic exception handling
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
```

### Problem
Generic exception handling can expose sensitive information and provide poor user experience.

### Solution
```java
public class ErrorServlet extends HttpServlet {
    private static final Logger logger = Logger.getLogger(ErrorServlet.class.getName());
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            // Risky operation
            String result = riskyOperation();
            
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            out.println("Result: " + result);
            
        } catch (SQLException e) {
            logger.error("Database error: " + e.getMessage(), e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println("{\"error\": \"Database error\", \"details\": \"" + e.getMessage() + "\"}");
            
        } catch (IllegalArgumentException e) {
            logger.warn("Invalid input: " + e.getMessage(), e);
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println("{\"error\": \"Invalid input\", \"details\": \"" + e.getMessage() + "\"}");
            
        } catch (Exception e) {
            logger.error("Unexpected error: " + e.getMessage(), e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println("{\"error\": \"Internal server error\", \"details\": \"" + e.getMessage() + "\"}");
        }
    }
    
    private String riskyOperation() throws SQLException {
        // Simulate database operation
        throw new SQLException("Connection failed");
    }
}
```

### Best Practice
Handle specific exceptions appropriately and provide meaningful error messages without exposing sensitive information.

## 8. Not Setting Appropriate Content Type

### Mistake
```java
public class ContentTypeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String data = "{\"message\": \"Hello World\"}";
        
        // Not setting content type
        PrintWriter out = response.getWriter();
        out.println(data);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Getting JSON data but not setting content type
        String jsonData = readJsonFromRequest(request);
        User user = parseUserFromJson(jsonData);
        
        // Process user
        createUser(user);
        
        PrintWriter out = response.getWriter();
        out.println("User created: " + user.getName());
    }
}
```

### Problem
Not setting appropriate content types can cause browsers to display content incorrectly.

### Solution
```java
public class ContentTypeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String data = "{\"message\": \"Hello World\"}";
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(data);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String jsonData = readJsonFromRequest(request);
        User user = parseUserFromJson(jsonData);
        
        // Process user
        createUser(user);
        
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_CREATED);
        PrintWriter out = response.getWriter();
        out.println(toJson(user));
    }
}
```

### Best Practice
Always set appropriate content type: `application/json` for JSON, `text/html` for HTML, etc.

## 9. Not Using URL Encoding

### Mistake
```java
public class UrlServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String data = request.getParameter("data");
        
        // Not encoding URL
        String url = "https://example.com/api?data=" + data;
        
        response.sendRedirect(url);
    }
}
```

### Problem
Not encoding URL parameters can cause security issues and broken functionality.

### Solution
```java
public class UrlServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String data = request.getParameter("data");
        
        // Properly encode URL
        String encodedData = URLEncoder.encode(data, "UTF-8");
        String url = "/app/process?data=" + encodedData;
        
        response.sendRedirect(url);
    }
}
```

### Best Practice
Always encode URL parameters when constructing URLs or query strings.

## 10. Not Implementing Proper Session Security

### Mistake
```java
public class SessionSecurityServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        String userId = (String) session.getAttribute("userId");
        
        // No session validation
        if (userId != null) {
            String newUserId = request.getParameter("userId");
            session.setAttribute("userId", newUserId);
        }
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Session user: " + userId);
    }
}
```

### Problem
Not validating session ownership can lead to session hijacking attacks.

### Solution
```java
public class SessionSecurityServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false); // Create new session
        
        String sessionId = request.getParameter("sessionId");
        String userId = (String) session.getAttribute("userId");
        
        // Validate session ownership
        if (sessionId == null || !sessionId.equals(session.getId())) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        // Validate user ID
        if (userId == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        // Validate session is still valid
        long lastAccessed = session.getLastAccessedTime();
        long currentTime = System.currentTimeMillis();
        
        if (currentTime - lastAccessed > 30 * 60 * 1000) { // 30 minutes
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        out.println("Session user: " + userId);
    }
}
```

### Best Practice
Always validate session ownership and implement proper session security measures.

## 11. Not Using Connection Pooling

### Mistake
```java
public class DatabaseServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Creating new connection for each request
        Connection conn = DriverManager.getConnection(url, user, password);
        
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            
            List<User> users = new ArrayList<>();
            while (rs.next()) {
                users.add(mapToUser(rs));
            }
            
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println(toJson(users));
            
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        } finally {
            // Not closing connection
        }
    }
}
```

### Problem
Creating new database connections for each request is inefficient and can exhaust database resources.

### Solution
```java
public class DatabaseServlet extends HttpServlet {
    private DataSource dataSource;
    
    @Override
    public void init() throws ServletException {
        super.init();
        
        // Initialize connection pool
        try {
            Context ctx = new InitialContext();
            dataSource = (DataSource) ctx.lookup("jdbc/DataSource");
        } catch (NamingException e) {
            throw new ServletException("Failed to initialize connection pool", e);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try (Connection conn = dataSource.getConnection()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            
            List<User> users = new ArrayList<>();
            while (rs.next()) {
                users.add(mapToUser(rs));
            }
            
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println(toJson(users));
            
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
    
    private User mapToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setName(rs.getString("name"));
        user.setEmail(rs.getString("email"));
        return user;
    }
}
```

### Best Practice
Always use connection pooling for database access in servlets.

## 12. Not Implementing Proper Caching

### Mistake
```java
public class CacheServlet extends HttpServlet {
    private Map<String, Object> cache = new HashMap<>(); // Not thread-safe
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String key = request.getParameter("key");
        
        Object cachedValue = cache.get(key);
        if (cachedValue == null) {
            // Expensive operation
            cachedValue = expensiveOperation(key);
            cache.put(key, cachedValue);
        }
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(toJson(cachedValue));
    }
    
    private Object expensiveOperation(String key) {
        // Simulate expensive database query
        try {
            Thread.sleep(1000); // Simulate database delay
            return "Result for " + key;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Error";
        }
    }
}
```

### Problem
Using non-thread-safe cache and not implementing cache invalidation can cause stale data and memory leaks.

### Solution
```java
public class CacheServlet extends HttpServlet {
    private final Map<String, Object> cache = new ConcurrentHashMap<>();
    private final Map<String, Long> cacheTimestamps = new ConcurrentHashMap<>();
    private static final long CACHE_DURATION = 5 * 60 * 1000; // 5 minutes
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String key = request.getParameter("key");
        
        // Check cache
        Object cachedValue = cache.get(key);
        long currentTime = System.currentTimeMillis();
        
        if (cachedValue != null) {
            long timestamp = cacheTimestamps.get(key);
            
            // Check if cache is still valid
            if (currentTime - timestamp < CACHE_DURATION) {
                response.setContentType("application/json");
                PrintWriter out = response.getWriter();
                out.println(toJson(cachedValue));
                return;
            } else {
                cache.remove(key);
                cacheTimestamps.remove(key);
            }
        }
        
        // Cache miss - compute and store
        Object newValue = expensiveOperation(key);
        cache.put(key, newValue);
        cacheTimestamps.put(key, currentTime);
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(toJson(newValue));
    }
    
    private Object expensiveOperation(String key) {
        // Simulate expensive database query
        try {
            Thread.sleep(1000); // Simulate database delay
            return "Result for " + key;
        } catch (InterruptedException e) {
            Thread.currentThread().interrrupt();
            return "Error";
        }
    }
}
```

### Best Practice
Use thread-safe caching with proper cache invalidation and size limits.

## Prevention Strategies

### Code Review Checklist
- [ ] Use thread-safe collections for shared data
- [ ] Always close resources in finally blocks
- [ ] Validate all input parameters
- [ ] Use appropriate HTTP methods
- [ ] Set proper content types
- [ ] Implement proper session security
- [ ] Use connection pooling for database access
- [ ] Implement proper caching with invalidation
- [ ] Handle exceptions appropriately
- [ ] Use URL encoding for parameters
- [ ] Set reasonable session timeouts

### Testing Strategies
1. **Unit Testing**: Test all servlet methods
2. **Integration Testing**: Test with actual web container
3. **Load Testing**: Test under high load
4. **Security Testing**: Test for vulnerabilities
5. **Performance Testing**: Test response times and resource usage

### Development Best Practices
1. **Thread Safety**: Use concurrent collections
2. **Resource Management**: Always close resources
3. **Input Validation**: Validate all parameters
4. **Error Handling**: Handle exceptions appropriately
5. **Performance**: Use caching and connection pooling
6. **Security**: Implement proper authentication and authorization
7. **Configuration**: Externalize configuration
8. **Logging**: Implement proper logging

### Refactoring Guidelines
1. **Extract Common Patterns**: Create reusable servlet utilities
2. **Implement Filters**: Use filters for common functionality
3. **Use Dependency Injection**: Use frameworks for dependency management
4. **Add Monitoring**: Implement performance and error monitoring
5. **Improve Error Handling**: Add specific exception handling

By avoiding these common mistakes and following best practices, you can create secure, efficient, and maintainable servlet applications.
