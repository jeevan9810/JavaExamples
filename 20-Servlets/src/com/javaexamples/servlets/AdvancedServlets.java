/**
 * AdvancedServlets - Advanced servlet concepts and patterns
 * 
 * This program demonstrates:
 * - Async servlets and non-blocking I/O
 * - WebSocket communication
 * - RESTful API design
 * - Security filters and authentication
 * - Session management and clustering
 * - File streaming and download
 * - Error handling and exception mapping
 * - Servlet configuration and deployment
 */

import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;

@WebServlet("/async/*")
public class AdvancedServlets extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private ExecutorService executorService;
    private Map<String, HttpSession> sessions;
    private AtomicInteger requestCounter;
    
    @Override
    public void init() throws ServletException {
        super.init();
        
        // Initialize thread pool for async processing
        executorService = Executors.newFixedThreadPool(10);
        
        // Initialize session tracking
        sessions = new ConcurrentHashMap<>();
        
        // Initialize request counter
        requestCounter = new AtomicInteger(0);
        
        System.out.println("AdvancedServlets initialized with thread pool");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null) {
            handleRootRequest(request, response);
        } else if (pathInfo.startsWith("/async")) {
            handleAsyncRequest(request, response);
        } else if (pathInfo.startsWith("/stream")) {
            handleStreamRequest(request, response);
        } else if (pathInfo.startsWith("/download")) {
            handleDownloadRequest(request, response);
        } else if (pathInfo.startsWith("/rest")) {
            handleRestRequest(request, response);
        } else if (pathInfo.startsWith("/session")) {
            handleSessionRequest(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void handleRootRequest(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        Map<String, Object> data = new HashMap<>();
        data.put("message", "Advanced Servlets API");
        data.put("endpoints", Arrays.asList(
            "/async/process",
            "/stream/data",
            "/download/file",
            "/rest/users",
            "/session/info"
        ));
        data.put("requestCount", requestCounter.get());
        
        out.println(toJson(data));
    }
    
    private void handleAsyncRequest(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Handling async request");
        
        // Check if async is supported
        if (request.isAsyncSupported()) {
            AsyncContext asyncContext = request.startAsync();
            
            // Submit async task
            asyncContext.addListener(new AsyncListener() {
                @Override
                public void onTimeout(AsyncEvent event) {
                    System.out.println("Async request timed out");
                    response.setStatus(HttpServletResponse.SC_REQUEST_TIMEOUT);
                    asyncContext.complete();
                }
                
                @Override
                public void onError(AsyncEvent event) {
                    System.out.println("Async request error: " + event.getThrowable());
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    asyncContext.complete();
                }
                
                @Override
                public void onStartAsync(AsyncEvent event) {
                    System.out.println("Async request started");
                }
                
                @Override
                public void onComplete(AsyncEvent event) {
                    System.out.println("Async request completed");
                }
            });
            
            executorService.submit(() -> {
                try {
                    // Simulate long-running task
                    Thread.sleep(2000);
                    
                    String result = "Async processing completed at " + new Date();
                    
                    // Set response
                    response.setContentType("application/json");
                    PrintWriter out = response.getWriter();
                    out.println("{\"result\": \"" + result + "\"}");
                    
                    asyncContext.complete();
                    
                } catch (Exception e) {
                    System.err.println("Error in async processing: " + e.getMessage());
                    response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                    asyncContext.complete();
                }
            });
            
        } else {
            response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED, "Async not supported");
        }
    }
    
    private void handleStreamRequest(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        System.out.println("Handling stream request");
        
        String fileName = request.getParameter("file");
        if (fileName == null) {
            fileName = "sample.txt";
        }
        
        // Set headers for streaming
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
        response.setHeader("Transfer-Encoding", "chunked");
        
        // Stream large file
        try (FileInputStream fis = new FileInputStream(getServletContext().getRealPath("/WEB-INF/data/" + fileName));
             OutputStream os = response.getOutputStream()) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
                os.flush();
            }
            
            os.close();
            fis.close();
        }
    }
    
    private void handleDownloadRequest(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        System.out.println("Handling download request");
        
        String fileName = request.getParameter("file");
        if (fileName == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "File parameter required");
            return;
        }
        
        File file = new File(getServletContext().getRealPath("/WEB-INF/data/" + fileName));
        
        if (!file.exists()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found");
            return;
        }
        
        // Set download headers
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
        response.setHeader("Content-Length", String.valueOf(file.length()));
        
        // Stream file
        try (FileInputStream fis = new FileInputStream(file);
             OutputStream os = response.getOutputStream()) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
            
            os.close();
            fis.close();
        }
    }
    
    private void handleRestRequest(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        System.out.println("Handling REST request");
        
        String pathInfo = request.getPathInfo();
        String[] pathParts = pathInfo.split("/");
        
        if (pathParts.length < 3) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid REST path");
            return;
        }
        
        String resource = pathParts[2];
        String method = request.getMethod();
        
        // Set CORS headers
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        
        try {
            if ("users".equals(resource)) {
                handleUsersResource(request, response, method);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Resource not found");
            }
        } catch (Exception e) {
            System.err.println("Error handling REST request: " + e.getMessage());
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            
            PrintWriter out = response.getWriter();
            out.println("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
    
    private void handleUsersResource(HttpServletRequest request, HttpServletResponse response, String method) 
            throws IOException {
        
        // Simulate user database
        Map<Integer, User> users = new ConcurrentHashMap<>();
        users.put(1, new User(1, "John Doe", "john@example.com"));
        users.put(2, new User(2, "Jane Smith", "jane@example.com"));
        users.put(3, new User(3, "Bob Johnson", "bob@example.com"));
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        switch (method) {
            case "GET":
                // Get all users
                out.println(toJson(users.values()));
                break;
                
            case "POST":
                // Create new user
                User newUser = parseUserFromRequest(request);
                int newId = users.size() + 1;
                newUser.setId(newId);
                users.put(newId, newUser);
                
                response.setStatus(HttpServletResponse.SC_CREATED);
                out.println(toJson(newUser));
                break;
                
            case "PUT":
                // Update user
                String userIdStr = request.getPathInfo().split("/")[3];
                int userId = Integer.parseInt(userIdStr);
                
                User existingUser = users.get(userId);
                if (existingUser != null) {
                    User updatedUser = parseUserFromRequest(request);
                    existingUser.setName(updatedUser.getName());
                    existingUser.setEmail(updatedUser.getEmail());
                    
                    out.println(toJson(existingUser));
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.println("{\"error\": \"User not found\"}");
                }
                break;
                
            case "DELETE":
                // Delete user
                String deleteUserIdStr = request.getPathInfo().split("/")[3];
                int deleteUserId = Integer.parseInt(deleteUserIdStr);
                
                User deletedUser = users.remove(deleteUserId);
                if (deletedUser != null) {
                    response.setStatus(HttpServletResponse.SC_NO_CONTENT);
                } else {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    out.println("{\"error\": \"User not found\"}");
                }
                break;
                
            default:
                response.setStatus(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
                out.println("{\"error\": \"Method not allowed\"}");
        }
    }
    
    private void handleSessionRequest(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        System.out.println("Handling session request");
        
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        switch (action) {
            case "create":
                // Create new session
                String sessionId = UUID.randomUUID().toString();
                session.setAttribute("sessionId", sessionId);
                session.setAttribute("createdTime", new Date());
                session.setAttribute("userId", request.getParameter("userId"));
                
                sessions.put(sessionId, session);
                
                out.println("{\"sessionId\": \"" + sessionId + "\", \"created\": true}");
                break;
                
            case "info":
                // Get session info
                String sessionId = (String) session.getAttribute("sessionId");
                Date createdTime = (Date) session.getAttribute("createdTime");
                Integer userId = (Integer) session.getAttribute("userId");
                
                Map<String, Object> sessionInfo = new HashMap<>();
                sessionInfo.put("sessionId", sessionId);
                sessionInfo.put("createdTime", createdTime);
                sessionInfo.put("userId", userId);
                sessionInfo.put("lastAccessed", new Date());
                
                out.println(toJson(sessionInfo));
                break;
                
            case "invalidate":
                // Invalidate session
                sessionId = (String) session.getAttribute("sessionId");
                session.invalidate();
                sessions.remove(sessionId);
                
                out.println("{\"sessionId\": \"" + sessionId + "\", \"invalidated\": true}");
                break;
                
            default:
                out.println("{\"error\": \"Invalid action\"}");
        }
    }
    
    private User parseUserFromRequest(HttpServletRequest request) {
        User user = new User();
        user.setName(request.getParameter("name"));
        user.setEmail(request.getParameter("email"));
        
        String ageStr = request.getParameter("age");
        if (ageStr != null && !ageStr.isEmpty()) {
            user.setAge(Integer.parseInt(ageStr));
        }
        
        return user;
    }
    
    private String toJson(Object obj) {
        // Simple JSON conversion
        if (obj instanceof Collection) {
            Collection<?> collection = (Collection<?>) obj;
            StringBuilder json = new StringBuilder("[");
            boolean first = true;
            
            for (Object item : collection) {
                if (!first) {
                    json.append(",");
                }
                json.append(toJson(item));
                first = false;
            }
            
            json.append("]");
            return json.toString();
        } else if (obj instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) obj;
            StringBuilder json = new StringBuilder("{");
            boolean first = true;
            
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (!first) {
                    json.append(",");
                }
                json.append("\"").append(entry.getKey()).append("\": ")
                      .append(toJson(entry.getValue()));
                first = false;
            }
            
            json.append("}");
            return json.toString();
        } else if (obj instanceof User) {
            User user = (User) obj;
            return String.format("{\"id\": %d, \"name\": \"%s\", \"email\": \"%s\"}", 
                                   user.getId(), user.getName(), user.getEmail());
        } else {
            return "\"" + obj.toString() + "\"";
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing POST request");
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.startsWith("/rest")) {
            handleRestRequest(request, response);
        } else {
            super.doPost(request, response);
        }
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing PUT request");
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.startsWith("/rest")) {
            handleRestRequest(request, response);
        } else {
            super.doPut(request, response);
        }
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing DELETE request");
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.startsWith("/rest")) {
            handleRestRequest(request, response);
        } else {
            super.doDelete(request, response);
        }
    }
    
    @Override
    public void destroy() {
        super.destroy();
        
        // Shutdown thread pool
        if (executorService != null) {
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                    executorService.shutdownNow();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        // Cleanup sessions
        if (sessions != null) {
            sessions.clear();
        }
        
        System.out.println("AdvancedServlets destroyed");
    }
}

// User class for REST API
class User {
    private int id;
    private String name;
    private String email;
    
    public User() {}
    
    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    
    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return String.format("User{id=%d, name='%s', email='%s'}", id, name, email);
    }
}

// WebSocket endpoint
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
        System.out.println("Received message: " + message);
        
        // Broadcast to all clients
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

// Security filter
@WebFilter("/*")
public class SecurityFilter implements Filter {
    
    private FilterConfig filterConfig;
    private Map<String, String> users;
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        this.filterConfig = filterConfig;
        
        // Initialize users (in real app, load from database)
        users = new HashMap<>();
        users.put("admin", "admin123");
        users.put("user", "user123");
        
        System.out.println("SecurityFilter initialized");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Check authentication
        String authHeader = httpRequest.getHeader("Authorization");
        if (authHeader == null) {
            // Check for basic auth
            String auth = httpRequest.getHeader("Authorization");
            if (auth == null || !auth.startsWith("Basic ")) {
                sendAuthChallenge(httpResponse);
                return;
            }
            
            // Validate credentials
            String credentials = auth.substring(6);
            String decoded = new String(Base64.getDecoder().decode(credentials));
            String[] parts = decoded.split(":");
            
            if (parts.length != 2) {
                sendAuthChallenge(httpResponse);
                return;
            }
            
            String username = parts[0];
            String password = parts[1];
            
            if (!users.containsKey(username) || !users.get(username).equals(password)) {
                sendAuthChallenge(httpResponse);
                return;
            }
            
            // Set user in request
            httpRequest.setAttribute("user", username);
        }
        
        // Continue chain
        chain.doFilter(request, response);
    }
    
    private void sendAuthChallenge(HttpServletResponse response) {
        response.setHeader("WWW-Authenticate", "Basic realm=\"Secure Area\"");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }
    
    @Override
    public void destroy() {
        System.out.println("SecurityFilter destroyed");
    }
}
