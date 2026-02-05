# Java Servlets Interview Questions

## Basic Questions

### 1. What is a Java Servlet?
A Java Servlet is a Java programming language class that extends the capabilities of a server to respond to requests. Key features:
- **Platform independent**: Runs on any web server supporting servlets
- **Protocol handling**: Handles HTTP requests and responses
- **Lifecycle management**: init(), service(), destroy() methods
- **Session management**: Maintains user session state
- **Thread safety**: Handles concurrent requests

### 2. What is the servlet lifecycle?
The servlet lifecycle consists of three main methods:
1. **init()**: Called once when servlet is first loaded
2. **service()**: Called for each request
3. **destroy()**: Called when servlet is unloaded

### 3. What is the difference between HttpServlet and GenericServlet?
**HttpServlet**: Provides HTTP-specific methods (doGet, doPost, etc.)
**GenericServlet**: Provides generic service() method for any protocol

### 4. What is the difference between doGet() and doPost()?
**doGet()**: Handles HTTP GET requests
- Used for retrieving data
- Should be idempotent (safe to repeat)
- URL parameters visible in browser

**doPost()**: Handles HTTP POST requests
- Used for submitting data
- Not idempotent (repeating may cause issues)
- Parameters not visible in browser

### 5. What is the difference between forward() and redirect()?
**forward()**: Server-side redirect
- URL in browser doesn't change
- Request attributes preserved
- Same request/response objects

**redirect()**: Client-side redirect
- Browser URL changes
- New request/response objects created
- Request attributes lost

## Intermediate Questions

### 6. What is a ServletContext?
ServletContext represents the web application's environment:
- **Shared resources**: Accessible by all servlets
- **Initialization parameters**: Application-wide configuration
- **Attributes**: Application-wide data storage
- **Resource access**: Access to files, classes, JAR files

### 7. What are the different scopes for servlet attributes?
**Request scope**: Available only for current request
**Session scope**: Available for user session
**Application scope**: Available for entire application
**Page scope**: Available for JSP pages only

### 8. What is session management?
Session management maintains user state across multiple requests:
- **Session ID**: Unique identifier for each session
- **Timeout**: Automatic expiration after inactivity
- **Serialization**: Session can be persisted
- **URL rewriting**: Session ID in URLs for cookie-less clients

### 9. What are filters?
Filters are components that can intercept requests:
- **Pre/post processing**: Modify requests/responses
- **Logging**: Request/response logging
- **Security**: Authentication, authorization
- **Compression**: Response compression
- **Chaining**: Multiple filters can be chained

### 10. What are listeners?
Listeners respond to servlet lifecycle events:
- **ServletContextListener**: Application startup/shutdown
- **HttpSessionListener**: Session creation/destruction
- **ServletRequestListener**: Request lifecycle
- **HttpSessionBindingListener**: Attribute binding/unbinding

## Advanced Questions

### 11. What is asynchronous servlet processing?
Async servlets allow non-blocking request processing:
- **AsyncContext**: Manages async operation
- **startAsync()**: Initiates async processing
- **CompletableFuture**: Modern async programming model
- **Thread pool**: Efficient resource utilization

### 12. What is the difference between RequestDispatcher.forward() and HttpServletResponse.sendRedirect()?
**forward()**: Server-side forward
- Same request/response objects
- URL doesn't change
- Client unaware of forward

**sendRedirect()**: Client-side redirect
- New request/response objects
- URL changes in browser
- Client makes new request

### 13. What are the different HTTP methods supported by servlets?
**GET**: Retrieve data
**POST**: Submit data
**PUT**: Update resource
**DELETE**: Delete resource
**HEAD**: Get headers only
**OPTIONS**: Get allowed methods
**PATCH**: Partial update
**TRACE**: Diagnostic (often disabled for security)

### 14. What is multipart/form-data?
Multipart/form-data is for file uploads:
- **Boundary**: Separates form parts
- **File parts**: Can handle multiple files
- **getPart()**: Access individual parts
- **getParts()**: Get all parts

### 15. What are the different ways to handle concurrent requests?
**Single-thread model**: One request per thread
**Thread pool model**: Reuse threads
**Asynchronous model**: Non-blocking I/O
**Thread-local storage**: Thread-specific data
**Synchronization**: Shared resource protection

## Practical Questions

### 16. How do you implement a REST API with servlets?
```java
@WebServlet("/api/users")
public class UserApiServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            // List all users
            List<User> users = userService.getAllUsers();
            out.println(toJson(users));
        } else {
            // Get specific user
            String[] parts = pathInfo.split("/");
            if (parts.length >= 2) {
                int userId = Integer.parseInt(parts[1]);
                User user = userService.getUserById(userId);
                
                if (user != null) {
                    out.println(toJson(user));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.println("{\"error\": \"User not found\"}");
                }
            }
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Create user from JSON
        User user = parseUserFromJson(request);
        User created = userService.createUser(user);
        
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_CREATED);
        PrintWriter out = response.getWriter();
        out.println(toJson(created));
    }
}
```

### 17. How do you handle file uploads in servlets?
```java
@WebServlet("/upload")
@MultipartConfig
public class FileUploadServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String uploadPath = getServletContext().getRealPath("/uploads");
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        
        try {
            Part filePart = request.getPart("file");
            String fileName = filePart.getSubmittedFileName();
            
            // Validate file
            if (fileName != null && !fileName.isEmpty()) {
                String filePath = uploadPath + File.separator + fileName;
                
                try (InputStream input = filePart.getInputStream();
                     FileOutputStream output = new FileOutputStream(filePath)) {
                    
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = input.read(buffer)) != -1) {
                        output.write(buffer, 0, bytesRead);
                    }
                    
                    output.close();
                    input.close();
                }
                
                // Save file info
                FileInfo fileInfo = new FileInfo();
                fileInfo.setName(fileName);
                fileInfo.setPath(filePath);
                fileInfo.setSize(filePart.getSize());
                fileInfo.setUploadDate(new Date());
                
                fileService.saveFile(fileInfo);
                
                response.setContentType("application/json");
                PrintWriter out = response.getWriter();
                out.println("{\"status\": \"success\", \"file\": \"" + fileName + "\"}");
            }
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            PrintWriter out = response.getWriter();
            out.println("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}
```

### 18. How do you implement session management?
```java
public class SessionManager {
    private final Map<String, HttpSession> sessions = new ConcurrentHashMap<>();
    
    public void createSession(HttpServletRequest request, String userId) {
        HttpSession session = request.getSession(true);
        session.setAttribute("userId", userId);
        session.setAttribute("loginTime", new Date());
        
        sessions.put(session.getId(), session);
    }
    
    public HttpSession getSession(String sessionId) {
        return sessions.get(sessionId);
    }
    
    public void invalidateSession(String sessionId) {
        HttpSession session = sessions.get(sessionId);
        if (session != null) {
            session.invalidate();
            sessions.remove(sessionId);
        }
    }
    
    public void invalidateExpiredSessions(int timeoutMinutes) {
        long currentTime = System.currentTimeMillis();
        
        for (Map.Entry<String, HttpSession> entry : sessions.entrySet()) {
            HttpSession session = entry.getValue();
            long lastAccessed = session.getLastAccessedTime();
            
            if (currentTime - lastAccessed > timeoutMinutes * 60 * 1000) {
                session.invalidate();
                sessions.remove(entry.getKey());
            }
        }
    }
}
```

### 19. How do you implement security in servlets?
```java
@WebFilter("/*")
public class SecurityFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Check authentication
        String authHeader = httpRequest.getHeader("Authorization");
        if (authHeader == null) {
            // Redirect to login
            httpResponse.sendRedirect("/login");
            return;
        }
        
        // Validate token
        if (!isValidToken(authHeader)) {
            httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        // Set security headers
        httpResponse.setHeader("X-Content-Type-Options", "nosniff");
        httpResponse.setHeader("X-Frame-Options", "DENY");
        httpResponse.setHeader("X-XSS-Protection", "1; mode=block");
        
        // Continue chain
        chain.doFilter(request, response);
    }
    
    private boolean isValidToken(String token) {
        // Validate JWT token
        // Check signature, expiration, etc.
        return true;
    }
}
```

### 20. How do you implement error handling in servlets?
```java
@WebServlet("/error")
public class ErrorServlet extends HttpServlet {
    
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Throwable throwable = (Throwable) request.getAttribute("javax.servlet.error.exception");
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("status", statusCode);
        errorResponse.put("error", throwable.getMessage());
        errorResponse.put("timestamp", new Date());
        
        if (throwable instanceof ServletException) {
            errorResponse.put("type", "servlet");
        } else if (throwable instanceof IOException) {
            errorResponse.put("type", "io");
        } else {
            errorResponse.put("type", "runtime");
        }
        
        out.println(toJson(errorResponse));
    }
}

// Error page configuration in web.xml
<error-page>
    <error-code>404</error-code>
    <location>/error/404.html</location>
</error-page>
<error-page>
    <error-code>500</error-code>
    <location>/error/500.html</location>
</error-page>
```

## Performance Questions

### 21. How do you optimize servlet performance?
**Connection pooling**: Reuse database connections
**Caching**: Cache frequently accessed data
**Async processing**: Non-blocking I/O for long operations
**Resource management**: Proper cleanup
**Thread pooling**: Reuse threads
**Compression**: Compress responses
**Minimize session data**: Keep session objects small

### 22. What are the best practices for servlet development?
**Thread safety**: Use thread-safe collections
**Resource cleanup**: Always close resources
**Exception handling**: Proper error handling and logging
**Security**: Validate all inputs
**Performance**: Efficient algorithms and data structures
**Configuration**: Externalize configuration
**Testing**: Unit and integration testing

### 23. How do you handle concurrent requests?
```java
public class ConcurrentServlet extends HttpServlet {
    private final AtomicInteger requestCounter = new AtomicInteger(0);
    private final Map<String, Integer> userRequests = new ConcurrentHashMap<>();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        int requestId = requestCounter.incrementAndGet();
        String userId = request.getParameter("userId");
        
        if (userId != null) {
            userRequests.merge(userId, 1, Integer::sum);
        }
        
        // Process request
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("requestId", requestId);
        responseData.put("userRequests", userRequests.get(userId));
        responseData.put("totalRequests", requestCounter.get());
        
        out.println(toJson(responseData));
    }
}
```

### 24. What are the different session management strategies?
**Memory-based**: Sessions stored in memory
**Database-based**: Sessions persisted in database
**Distributed**: Sessions shared across multiple servers
**Cookie-based**: Session ID in cookies
**URL rewriting**: Session ID in URLs
**Hybrid**: Combination of multiple strategies

### 25. How do you implement WebSocket communication?
```java
@ServerEndpoint("/websocket")
public class WebSocketEndpoint {
    private static Set<Session> sessions = Collections.synchronizedSet(new HashSet<>());
    
    @OnOpen
    public void onOpen(Session session) {
        sessions.add(session);
        System.out.println("WebSocket opened: " + session.getId());
    }
    
    @OnMessage
    public void onMessage(String message, Session session) {
        System.out.println("Received: " + message);
        
        // Broadcast to all connected clients
        synchronized (sessions) {
            for (Session s : sessions) {
                if (s.isOpen()) {
                    try {
                        s.getBasicRemote().sendText(message);
                    } catch (IOException e) {
                        System.err.println("Error sending message: " + e.getMessage());
                    }
                }
            }
        }
    }
    
    @OnClose
    public void onClose(Session session) {
        sessions.remove(session);
        System.out.println("WebSocket closed: " + session.getId());
    }
    
    @OnError
    public void onError(Session session, Throwable error) {
        System.err.println("WebSocket error: " + error.getMessage());
    }
}
```

## Security Questions

### 26. What are common servlet security vulnerabilities?
**SQL Injection**: Unvalidated user input in SQL queries
**Cross-Site Scripting (XSS)**: Unescaped HTML in responses
**Cross-Site Request Forgery (CSRF)**: Unvalidated requests
**Session Fixation**: Session hijacking
**File Upload Vulnerabilities**: Unrestricted file uploads
**Path Traversal**: Directory traversal attacks
**Denial of Service**: Resource exhaustion attacks

### 27. How do you prevent CSRF attacks?
**CSRF Tokens**: Unique tokens per session
**SameSite Cookies**: Prevents cross-site cookie access
**Origin Validation**: Verify request origin
**Referer Checking**: Validate HTTP referer header
**Double Submit Prevention**: Prevent form resubmission
**HTTP Methods**: Use appropriate HTTP methods

### 28. What are the best practices for servlet security?
**Input Validation**: Validate all user input
**Output Encoding**: Encode all output
**Authentication**: Strong authentication mechanisms
**Authorization**: Proper access control
**HTTPS**: Use secure connections
**Security Headers**: Set appropriate security headers
**Session Security**: Secure session management
**Regular Updates**: Keep dependencies updated

### 29. What is the difference between authentication and authorization?
**Authentication**: Verifying user identity
- **Who are you?**
- **Methods**: Username/password, certificates, tokens
- **Session management**: Login state

**Authorization**: Verifying user permissions
- **What can you do?**
- **Access control**: Resource-based, role-based
- **Permissions**: Read, write, delete, execute
- **Policies**: Business rules and constraints

### 30. How do you implement HTTPS in servlets?
```java
// Configure SSL in web.xml
<security-constraint>
    <web-resource-collection>
        <web-resource-name>SecureApp</web-resource-name>
        <url-pattern>/*</url-pattern>
        <http-method>GET</http-method>
        <http-method>POST</http-method>
        <user-data-constraint>
            <transport-guarantee>CONFIDENTIAL</transport-guarantee>
        </user-data-constraint>
    </web-resource-collection>
    <user-data-constraint>
        <transport-guarantee>NONE</transport-guarantee>
    </user-data-constraint>
</security-constraint>

// Force HTTPS in servlet
response.setHeader("Strict-Transport-Security", "max-age=31536000");
response.setHeader("Include-SubDomains", "true");
```

## Real-World Scenarios

### 31. How would you implement a complete e-commerce servlet application?
```java
@WebServlet("/shop/*")
public class ECommerceServlet extends HttpServlet {
    
    private ProductService productService;
    private ShoppingCartService cartService;
    private OrderService orderService;
    private UserService userService;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo.startsWith("/products")) {
            handleProducts(request, response);
        } else if (pathInfo.startsWith("/cart")) {
            handleCart(request, response);
        } else if (pathInfo.startsWith("/checkout")) {
            handleCheckout(request, response);
        } else if (pathInfo.startsWith("/orders")) {
            handleOrders(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void handleProducts(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        // Product listing
        List<Product> products = productService.getAllProducts();
        
        // Filtering
        String category = request.getParameter("category");
        String search = request.getParameter("search");
        
        if (category != null) {
            products = products.stream()
                .filter(p -> category.equals(p.getCategory()))
                .collect(Collectors.toList());
        }
        
        if (search != null) {
            String searchLower = search.toLowerCase();
            products = products.stream()
                .filter(p -> p.getName().toLowerCase().contains(searchLower))
                .collect(Collectors.toList());
        }
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(toJson(products));
    }
    
    private void handleCart(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        HttpSession session = request.getSession();
        String userId = (String) session.getAttribute("userId");
        
        if (userId == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        if ("GET".equals(request.getMethod())) {
            // Get cart
            ShoppingCart cart = cartService.getCart(userId);
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println(toJson(cart.getItems()));
        } else {
            // Update cart
            CartItem item = parseCartItem(request);
            cartService.addItem(userId, item);
            
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println("{\"status\": \"success\"}");
        }
    }
    
    private void handleCheckout(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        HttpSession session = request.getSession();
        String userId = (String) session.getAttribute("userId");
        
        if (userId == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        // Create order from cart
        ShoppingCart cart = cartService.getCart(userId);
        Order order = createOrderFromCart(cart);
        
        // Process payment
        boolean paymentSuccess = processPayment(request, order);
        
        if (paymentSuccess) {
            order.setStatus(OrderStatus.COMPLETED);
            orderService.createOrder(order);
            
            // Clear cart
            cartService.clearCart(userId);
            
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println("{\"status\": \"success\", \"orderId\": " + order.getId() + "}");
        } else {
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println("{\"status\": \"failed\", \"error\": \"Payment failed\"}");
        }
    }
}
```

### 32. How would you implement a real-time chat application?
```java
@ServerEndpoint("/chat")
public class ChatEndpoint {
    private static Map<String, ChatRoom> chatRooms = new ConcurrentHashMap<>();
    private static Map<String, User> users = new ConcurrentHashMap<>();
    
    @OnOpen
    public void onOpen(Session session) {
        String username = session.getUserProperties().get("username");
        if (username != null) {
            users.put(session.getId(), new User(username, session.getId()));
            broadcastUserList();
        }
        
        System.out.println("User connected: " + username);
    }
    
    @OnMessage
    public void onMessage(String message, Session session) {
        String username = users.get(session.getId()).getUsername();
        String roomName = session.getPathParameters().get("room");
        
        ChatMessage chatMessage = new ChatMessage(username, message, new Date());
        
        ChatRoom room = chatRooms.computeIfAbsent(roomName, k -> new ChatRoom(k));
        room.addMessage(chatMessage);
        
        // Broadcast to room
        broadcastToRoom(roomName, chatMessage);
    }
    
    private void broadcastToRoom(String roomName, ChatMessage message) {
        ChatRoom room = chatRooms.get(roomName);
        if (room != null) {
            synchronized (room) {
                for (Session session : room.getUsers()) {
                    if (session.isOpen()) {
                        try {
                            session.getBasicRemote().sendText(toJson(message));
                        } catch (IOException e) {
                            System.err.println("Error broadcasting message: " + e.getMessage());
                        }
                    }
                }
            }
        }
    }
    
    private void broadcastUserList() {
        Map<String, Object> userList = new HashMap<>();
        userList.put("users", users.values());
        
        for (Session session : users.values()) {
            if (session.isOpen()) {
                try {
                    session.getBasicRemote().sendText(toJson(userList));
                } catch (IOException e) {
                    System.err.println("Error broadcasting user list: " + e.getMessage());
                }
            }
        }
    }
}
```

### 33. How would you implement a file management system?
```java
@WebServlet("/files/*")
public class FileManagementServlet extends HttpServlet {
    
    private FileService fileService;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // List files
            List<FileInfo> files = fileService.getAllFiles();
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println(toJson(files));
        } else if (pathInfo.startsWith("/download/")) {
            // Download file
            String fileName = pathInfo.substring("/download/".length());
            downloadFile(fileName, response);
        } else if (pathInfo.startsWith("/preview/")) {
            // Preview file (for images, text, etc.)
            String fileName = pathInfo.substring("/preview/".length());
            previewFile(fileName, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("upload".equals(action)) {
            handleFileUpload(request, response);
        } else if ("delete".equals(action)) {
            handleFileDelete(request, response);
        } else if ("rename".equals(action)) {
            handleFileRename(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    private void handleFileUpload(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        // Check file size
        long maxFileSize = 10 * 1024 * 1024; // 10MB
        
        try {
            Part filePart = request.getPart("file");
            if (filePart.getSize() > maxFileSize) {
                response.sendError(HttpServletResponse.SC_REQUEST_ENTITY_TOO_LARGE);
                return;
            }
            
            // Validate file type
            String fileName = filePart.getSubmittedFileName();
            if (!isValidFileType(fileName)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
            
            // Save file
            String filePath = saveFile(filePart);
            
            // Create file info
            FileInfo fileInfo = new FileInfo();
            fileInfo.setName(fileName);
            fileInfo.setPath(filePath);
            fileInfo.setSize(filePart.getSize());
            fileInfo.setUploadDate(new Date());
            fileService.saveFile(fileInfo);
            
            response.setContentType("application/json");
            PrintWriter out = response.getWriter();
            out.println("{\"status\": \"success\", \"file\": \"" + fileName + "\"}");
            
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            PrintWriter out = response.getWriter();
            out.println("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    private boolean isValidFileType(String fileName) {
        String extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
        return Arrays.asList("jpg", "jpeg", "png", "gif", "pdf", "doc", "docx").contains(extension);
    }
}
```

### 34. How would you implement an API versioning system?
```java
@WebServlet("/api/v1/*")
public class ApiV1Servlet extends HttpServlet {
    
    private UserService userService;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        response.setHeader("API-Version", "v1");
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo.startsWith("/users")) {
            handleUsersV1(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void handleUsersV1(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        // Add versioning to response
        Map<String, Object> responseData = new HashMap<>();
        responseData.put("version", "v1");
        responseData.put("timestamp", new Date());
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo.equals("/users") || pathInfo.equals("/users/")) {
            List<User> users = userService.getAllUsers();
            responseData.put("data", users);
        } else if (pathInfo.startsWith("/users/")) {
            String[] parts = pathInfo.split("/");
            if (parts.length >= 2) {
                int userId = Integer.parseInt(parts[1]);
                User user = userService.getUserById(userId);
                responseData.put("data", user);
            }
        }
        
        PrintWriter out = response.getWriter();
        out.println(toJson(responseData));
    }
}
```

### 35. How would you implement a monitoring and logging system?
```java
@WebFilter("/*")
public class MonitoringFilter implements Filter {
    
    private static final Logger logger = Logger.getLogger(MonitoringFilter.class.getName());
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        long startTime = System.currentTimeMillis();
        String requestId = UUID.randomUUID().toString();
        
        try {
            // Log request start
            logger.info("Request started: " + requestId + " - " + request.getMethod() + " " + request.getRequestURI());
            
            // Set request ID for tracking
            request.setAttribute("requestId", requestId);
            request.setAttribute("startTime", startTime);
            
            // Continue processing
            chain.doFilter(request, response);
            
            // Log request completion
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            logger.info("Request completed: " + requestId + " - Duration: " + duration + "ms");
            
        } catch (Exception e) {
            logger.error("Request failed: " + requestId + " - " + e.getMessage(), e);
            
            // Set error status
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        logger.info("Monitoring filter initialized");
    }
    
    @Override
    public void destroy() {
        logger.info("Monitoring filter destroyed");
    }
}

// Performance metrics collector
public class PerformanceMetrics {
    private static final Map<String, Long> requestCounts = new ConcurrentHashMap<>();
    private static final Map<String, Long> totalResponseTime = new ConcurrentHashMap<>();
    private static final Map<String, Long> errorCounts = new ConcurrentHashMap<>();
    
    public static void recordRequest(String servlet, long duration) {
        requestCounts.merge(servlet, 1L, Long::sum);
        totalResponseTime.merge(servlet, duration, Long::sum);
    }
    
    public static void recordError(String servlet) {
        errorCounts.merge(servlet, 1L, Long::sum);
    }
    
    public static void printMetrics() {
        System.out.println("=== Performance Metrics ===");
        System.out.println("Request counts: " + requestCounts);
        System.out.println("Total response time: " + totalResponseTime);
        System.out.println("Error counts: " + errorCounts);
    }
}
```

## Summary

Java Servlets provide the foundation for web applications in Java. Key areas to master:
- **Servlet Lifecycle**: init(), service(), destroy() methods
- **HTTP Protocol**: Request/response handling, HTTP methods
- **Session Management**: User state, timeout, serialization
- **Security**: Authentication, authorization, input validation
- **Performance**: Async processing, caching, optimization
- **Real-time Communication**: WebSocket support
- **Error Handling**: Exception handling, error pages
- **REST APIs**: JSON responses, versioning
- **File Handling**: Upload, download, streaming

Understanding servlets is essential for:
- Building web applications with Java
- Implementing RESTful services
- Managing user sessions and security
- Creating real-time applications
- Optimizing performance and handling errors
- Integrating with databases and other services

Servlets continue to be widely used alongside modern frameworks like Spring Boot, but understanding the core servlet API is fundamental for Java web development.
