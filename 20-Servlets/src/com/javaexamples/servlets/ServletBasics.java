/**
 * ServletBasics - Comprehensive demonstration of Java Servlets
 * 
 * This program demonstrates:
 * - HTTP servlet lifecycle
 * - Request and response handling
 * - HTTP methods (GET, POST, PUT, DELETE)
 * - Request parameters and attributes
 * - Session management
 * - Cookies handling
 * - File upload and download
 * - Error handling and status codes
 * - Servlet configuration and initialization
 */

import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;

@WebServlet("/servlet/*")
public class ServletBasics extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    public void init() throws ServletException {
        System.out.println("ServletBasics initialized");
        
        // Get initialization parameters
        String dbUrl = getInitParameter("dbUrl");
        String maxConnections = getInitParameter("maxConnections");
        
        System.out.println("DB URL: " + dbUrl);
        System.out.println("Max connections: " + maxConnections);
        
        // Get servlet context parameters
        ServletContext context = getServletContext();
        String appName = context.getInitParameter("appName");
        System.out.println("App name: " + appName);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing GET request");
        
        // Set response headers
        response.setContentType("text/html;charset=UTF-8");
        response.setHeader("Cache-Control", "no-cache");
        
        // Get request parameters
        String name = request.getParameter("name");
        String format = request.getParameter("format");
        
        // Get request attributes
        Object userAttribute = request.getAttribute("user");
        
        // Get session data
        HttpSession session = request.getSession();
        Integer visitCount = (Integer) session.getAttribute("visitCount");
        if (visitCount == null) {
            visitCount = 1;
        } else {
            visitCount++;
        }
        session.setAttribute("visitCount", visitCount);
        
        // Generate response
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Servlet Basics</title></head>");
        out.println("<body>");
        out.println("<h1>Servlet Basics Demo</h1>");
        
        if (name != null) {
            out.println("<p>Hello, " + name + "!</p>");
        }
        
        out.println("<p>Visit count: " + visitCount + "</p>");
        
        if (userAttribute != null) {
            out.println("<p>User attribute: " + userAttribute + "</p>");
        }
        
        // Handle different response formats
        if ("json".equals(format)) {
            response.setContentType("application/json");
            out.println("{\"message\": \"Hello, " + name + "\", \"visitCount\": " + visitCount + "}");
        } else if ("xml".equals(format)) {
            response.setContentType("application/xml");
            out.println("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            out.println("<response>");
            out.println("<message>Hello, " + name + "</message>");
            out.println("<visitCount>" + visitCount + "</visitCount>");
            out.println("</response>");
        }
        
        out.println("</body>");
        out.println("</html>");
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing POST request");
        
        // Set response headers
        response.setContentType("text/html;charset=UTF-8");
        
        // Get form parameters
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");
        
        // Validate input
        if (username == null || username.trim().isEmpty()) {
            sendError(response, "Username is required");
            return;
        }
        
        if (password == null || password.length() < 6) {
            sendError(response, "Password must be at least 6 characters");
            return;
        }
        
        // Process form data
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>POST Result</title></head>");
        out.println("<body>");
        out.println("<h1>Form Submission Result</h1>");
        out.println("<p>Username: " + username + "</p>");
        out.println("<p>Email: " + email + "</p>");
        out.println("<p>Password: " + "********".substring(0, password.length()) + "</p>");
        
        // Set session attribute
        HttpSession session = request.getSession();
        session.setAttribute("username", username);
        session.setAttribute("loginTime", new Date());
        
        out.println("<p>Login successful! Session created.</p>");
        out.println("</body>");
        out.println("</html>");
    }
    
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing PUT request");
        
        response.setContentType("application/json");
        
        // Get request body
        StringBuilder requestBody = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                requestBody.append(line);
            }
        }
        
        // Parse JSON (simplified)
        Map<String, String> data = parseJson(requestBody.toString());
        
        PrintWriter out = response.getWriter();
        out.println("{\"status\": \"updated\", \"data\": " + data + "}");
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing DELETE request");
        
        response.setContentType("application/json");
        
        String resourceId = request.getPathInfo();
        if (resourceId == null || resourceId.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("{\"error\": \"Resource ID is required\"}");
            return;
        }
        
        // Remove leading slash
        if (resourceId.startsWith("/")) {
            resourceId = resourceId.substring(1);
        }
        
        PrintWriter out = response.getWriter();
        out.println("{\"status\": \"deleted\", \"resourceId\": \"" + resourceId + "\"}");
    }
    
    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing OPTIONS request");
        
        // Set CORS headers
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        response.setHeader("Access-Control-Max-Age", "86400");
        
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
    
    @Override
    protected void doHead(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing HEAD request");
        
        // Set headers but no body
        response.setContentType("text/html;charset=UTF-8");
        response.setContentLength(100); // Example content length
        
        response.setStatus(HttpServletResponse.SC_OK);
    }
    
    @Override
    protected void doTrace(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Processing TRACE request");
        
        // For security, disable TRACE
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "TRACE method not allowed");
    }
    
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Log request information
        logRequest(request);
        
        // Handle different content types
        String contentType = request.getContentType();
        if (contentType != null && contentType.startsWith("multipart/form-data")) {
            handleFileUpload(request, response);
        } else {
            super.service(request, response);
        }
    }
    
    private void handleFileUpload(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("Handling file upload");
        
        // Create upload directory
        String uploadPath = getServletContext().getRealPath("/uploads");
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        
        // Process multipart request
        try {
            Part filePart = request.getPart("file");
            String fileName = filePart.getSubmittedFileName();
            String filePath = uploadPath + File.separator + fileName;
            
            // Save file
            try (InputStream fileContent = filePart.getInputStream();
                 FileOutputStream fileOutput = new FileOutputStream(filePath)) {
                
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = fileContent.read(buffer)) != -1) {
                    fileOutput.write(buffer, 0, bytesRead);
                }
            }
            
            PrintWriter out = response.getWriter();
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>File Upload</title></head>");
            out.println("<body>");
            out.println("<h1>File Upload Successful</h1>");
            out.println("<p>File: " + fileName + "</p>");
            out.println("<p>Size: " + new File(filePath).length() + " bytes</p>");
            out.println("<p>Path: " + filePath + "</p>");
            out.println("</body>");
            out.println("</html>");
            
        } catch (Exception e) {
            sendError(response, "File upload failed: " + e.getMessage());
        }
    }
    
    private void sendError(HttpServletResponse response, String message) 
            throws IOException {
        
        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Error</title></head>");
        out.println("<body>");
        out.println("<h1>Error</h1>");
        out.println("<p>" + message + "</p>");
        out.println("</body>");
        out.println("</html>");
    }
    
    private void logRequest(HttpServletRequest request) {
        System.out.println("=== Request Information ===");
        System.out.println("Method: " + request.getMethod());
        System.out.println("URI: " + request.getRequestURI());
        System.out.println("Query String: " + request.getQueryString());
        System.out.println("Remote Addr: " + request.getRemoteAddr());
        System.out.println("User Agent: " + request.getHeader("User-Agent"));
        System.out.println("Content Type: " + request.getContentType());
        System.out.println("Content Length: " + request.getContentLength());
        
        // Print all headers
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            System.out.println("Header: " + headerName + " = " + request.getHeader(headerName));
        }
        
        // Print all parameters
        Map<String, String[]> parameterMap = request.getParameterMap();
        for (Map.Entry<String, String[]> entry : parameterMap.entrySet()) {
            System.out.println("Parameter: " + entry.getKey() + " = " + Arrays.toString(entry.getValue()));
        }
        
        System.out.println("========================");
    }
    
    private Map<String, String> parseJson(String json) {
        // Simplified JSON parsing
        Map<String, String> result = new HashMap<>();
        
        if (json == null || json.trim().isEmpty()) {
            return result;
        }
        
        // Remove braces and split by comma
        String content = json.replaceAll("[{}]", "");
        String[] pairs = content.split(",");
        
        for (String pair : pairs) {
            String[] keyValue = pair.split(":");
            if (keyValue.length == 2) {
                String key = keyValue[0].trim().replaceAll("\"", "");
                String value = keyValue[1].trim().replaceAll("\"", "");
                result.put(key, value);
            }
        }
        
        return result;
    }
    
    @Override
    public void destroy() {
        System.out.println("ServletBasics destroyed");
        
        // Cleanup resources
        // Close database connections, file handles, etc.
    }
    
    @Override
    public String getServletInfo() {
        return "ServletBasics - A comprehensive servlet demonstration";
    }
}

// Filter for logging requests
@WebFilter("/*")
public class RequestLoggingFilter implements Filter {
    
    private FilterConfig filterConfig;
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        this.filterConfig = filterConfig;
        System.out.println("RequestLoggingFilter initialized");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Log request
        System.out.println("Filter: " + httpRequest.getMethod() + " " + httpRequest.getRequestURI());
        
        // Add response headers
        httpResponse.setHeader("X-Response-Time", String.valueOf(System.currentTimeMillis()));
        
        // Continue chain
        chain.doFilter(request, response);
    }
    
    @Override
    public void destroy() {
        System.out.println("RequestLoggingFilter destroyed");
    }
}

// Listener for application events
@WebListener
public class ApplicationListener implements ServletContextListener {
    
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Application initialized");
        
        ServletContext context = sce.getServletContext();
        
        // Set application-wide attributes
        context.setAttribute("startTime", new Date());
        context.setAttribute("version", "1.0");
        
        // Initialize application resources
        initializeResources(context);
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Application destroyed");
        
        // Cleanup resources
        cleanupResources();
    }
    
    private void initializeResources(ServletContext context) {
        // Initialize database connections
        // Initialize caches
        // Initialize configuration
        System.out.println("Application resources initialized");
    }
    
    private void cleanupResources() {
        // Close database connections
        // Clear caches
        // Save application state
        System.out.println("Application resources cleaned up");
    }
}
