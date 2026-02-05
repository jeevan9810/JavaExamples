/**
 * JspBasicsDemo - Comprehensive JSP demonstration with servlet integration
 * 
 * This program demonstrates:
 * - JSP and servlet integration
 * - MVC pattern implementation
 * - Request handling and routing
 * - Session management
 * - Database integration
 * - File upload/download
 * - Error handling
 * - Template rendering
 */

import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;

@WebServlet("/jsp/*")
public class JspBasicsDemo extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private Map<String, Object> applicationData;
    private ExecutorService executorService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        
        // Initialize application data
        this.applicationData = new ConcurrentHashMap<>();
        this.executorService = Executors.newFixedThreadPool(10);
        
        // Initialize sample data
        initializeSampleData();
        
        System.out.println("JspBasicsDemo initialized");
    }
    
    private void initializeSampleData() {
        // Sample users
        List<Map<String, Object>> users = new ArrayList<>();
        Map<String, Object> user1 = new HashMap<>();
        user1.put("id", 1);
        user1.put("name", "John Doe");
        user1.put("email", "john@example.com");
        user1.put("age", 30);
        users.add(user1);
        
        Map<String, Object> user2 = new HashMap<>();
        user2.put("id", 2);
        user2.put("name", "Jane Smith");
        user2.put("email", "jane@example.com");
        user2.put("age", 25);
        users.add(user2);
        
        applicationData.put("users", users);
        
        // Sample products
        List<Map<String, Object>> products = new ArrayList<>();
        Map<String, Object> product1 = new HashMap<>();
        product1.put("id", 1);
        product1.put("name", "Laptop");
        product1.put("price", 999.99);
        product1.put("category", "Electronics");
        products.add(product1);
        
        Map<String, Object> product2 = new HashMap<>();
        product2.put("id", 2);
        product2.put("name", "Book");
        product2.put("price", 29.99);
        product2.put("category", "Books");
        products.add(product2);
        
        applicationData.put("products", products);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            forwardToJsp(request, response, "/WEB-INF/jsp/index.jsp");
        } else if (pathInfo.startsWith("/basics")) {
            handleBasics(request, response);
        } else if (pathInfo.startsWith("/expressions")) {
            handleExpressions(request, response);
        } else if (pathInfo.startsWith("/directives")) {
            handleDirectives(request, response);
        } else if (pathInfo.startsWith("/actions")) {
            handleActions(request, response);
        } else if (pathInfo.startsWith("/session")) {
            handleSession(request, response);
        } else if (pathInfo.startsWith("/database")) {
            handleDatabase(request, response);
        } else if (pathInfo.startsWith("/filehandling")) {
            handleFileHandling(request, response);
        } else if (pathInfo.startsWith("/error")) {
            handleError(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.startsWith("/session")) {
            handleSessionPost(request, response);
        } else if (pathInfo != null && pathInfo.startsWith("/database")) {
            handleDatabasePost(request, response);
        } else if (pathInfo != null && pathInfo.startsWith("/filehandling")) {
            handleFileHandlingPost(request, response);
        } else {
            super.doPost(request, response);
        }
    }
    
    private void handleBasics(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set request attributes for JSP
        request.setAttribute("currentTime", new Date());
        request.setAttribute("randomNumber", Math.random());
        request.setAttribute("message", "Hello from JSP Basics!");
        
        // Set session attributes
        HttpSession session = request.getSession();
        session.setAttribute("visitCount", getVisitCount(session));
        session.setAttribute("lastVisit", new Date());
        
        forwardToJsp(request, response, "/WEB-INF/jsp/basics.jsp");
    }
    
    private void handleExpressions(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set various data types for expression demonstration
        request.setAttribute("stringValue", "Hello World");
        request.setAttribute("intValue", 42);
        request.setAttribute("doubleValue", 3.14159);
        request.setAttribute("booleanValue", true);
        request.setAttribute("arrayValue", new String[]{"Apple", "Banana", "Orange"});
        request.setAttribute("listValue", Arrays.asList("Red", "Green", "Blue"));
        
        // Create a complex object
        Map<String, Object> userObject = new HashMap<>();
        userObject.put("name", "John Doe");
        userObject.put("age", 30);
        userObject.put("email", "john@example.com");
        request.setAttribute("userObject", userObject);
        
        forwardToJsp(request, response, "/WEB-INF/jsp/expressions.jsp");
    }
    
    private void handleDirectives(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set attributes for directive demonstration
        request.setAttribute("pageInfo", getServletInfo());
        request.setAttribute("contentType", "text/html;charset=UTF-8");
        request.setAttribute("bufferSize", response.getBufferSize());
        
        // Set JSTL demonstration data
        request.setAttribute("message", "Hello from JSTL!");
        request.setAttribute("score", 85);
        request.setAttribute("fruits", Arrays.asList("Apple", "Banana", "Orange", "Grape"));
        request.setAttribute("colors", "red,green,blue,yellow");
        
        forwardToJsp(request, response, "/WEB-INF/jsp/directives.jsp");
    }
    
    private void handleActions(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Handle form submission
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        
        if (username != null && email != null) {
            request.setAttribute("submittedUsername", username);
            request.setAttribute("submittedEmail", email);
            request.setAttribute("formSubmitted", true);
        }
        
        // Set JSTL action demonstration data
        request.setAttribute("message", "Hello from JSTL!");
        request.setAttribute("counter", 6);
        request.setAttribute("score", 85);
        request.setAttribute("fruits", Arrays.asList("Apple", "Banana", "Orange", "Grape"));
        
        forwardToJsp(request, response, "/WEB-INF/jsp/actions.jsp");
    }
    
    private void handleSession(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        // Set session attributes
        session.setAttribute("username", "John Doe");
        session.setAttribute("loginTime", new Date());
        session.setAttribute("userRole", "admin");
        session.setAttribute("preferences", Arrays.asList("darkMode", "notifications"));
        
        // Handle session operations
        String action = request.getParameter("action");
        if ("set".equals(action)) {
            String attrName = request.getParameter("attrName");
            String attrValue = request.getParameter("attrValue");
            if (attrName != null && attrValue != null) {
                session.setAttribute(attrName, attrValue);
                request.setAttribute("operationResult", "Attribute '" + attrName + "' set to '" + attrValue + "'");
            }
        } else if ("remove".equals(action)) {
            String removeAttr = request.getParameter("removeAttr");
            if (removeAttr != null) {
                session.removeAttribute(removeAttr);
                request.setAttribute("operationResult", "Attribute '" + removeAttr + "' removed");
            }
        } else if ("invalidate".equals(action)) {
            session.invalidate();
            request.setAttribute("operationResult", "Session invalidated");
        } else if ("timeout".equals(action)) {
            session.setMaxInactiveInterval(300); // 5 minutes
            request.setAttribute("operationResult", "Session timeout set to 5 minutes");
        } else if ("new".equals(action)) {
            session.invalidate();
            session = request.getSession(true);
            request.setAttribute("operationResult", "New session created");
        }
        
        forwardToJsp(request, response, "/WEB-INF/jsp/session.jsp");
    }
    
    private void handleSessionPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        handleSession(request, response);
    }
    
    private void handleDatabase(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set database connection info
        request.setAttribute("dbUrl", "jdbc:h2:mem:testdb");
        request.setAttribute("dbDriver", "org.h2.Driver");
        request.setAttribute("dbUser", "sa");
        
        // Get users from application data
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> users = (List<Map<String, Object>>) applicationData.get("users");
        request.setAttribute("users", users);
        
        // Handle database operations
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String ageStr = request.getParameter("age");
            
            if (name != null && email != null && ageStr != null) {
                try {
                    int age = Integer.parseInt(ageStr);
                    
                    Map<String, Object> newUser = new HashMap<>();
                    newUser.put("id", users.size() + 1);
                    newUser.put("name", name);
                    newUser.put("email", email);
                    newUser.put("age", age);
                    
                    users.add(newUser);
                    request.setAttribute("operationResult", "User added successfully");
                } catch (NumberFormatException e) {
                    request.setAttribute("operationError", "Invalid age format");
                }
            }
        } else if ("update".equals(action)) {
            String updateIdStr = request.getParameter("updateId");
            String updateName = request.getParameter("updateName");
            String updateEmail = request.getParameter("updateEmail");
            
            if (updateIdStr != null && updateName != null && updateEmail != null) {
                try {
                    int updateId = Integer.parseInt(updateIdStr);
                    
                    for (Map<String, Object> user : users) {
                        if (user.get("id").equals(updateId)) {
                            user.put("name", updateName);
                            user.put("email", updateEmail);
                            request.setAttribute("operationResult", "User updated successfully");
                            break;
                        }
                    }
                } catch (NumberFormatException e) {
                    request.setAttribute("operationError", "Invalid ID format");
                }
            }
        } else if ("delete".equals(action)) {
            String deleteIdStr = request.getParameter("deleteId");
            
            if (deleteIdStr != null) {
                try {
                    int deleteId = Integer.parseInt(deleteIdStr);
                    
                    boolean removed = users.removeIf(user -> user.get("id").equals(deleteId));
                    if (removed) {
                        request.setAttribute("operationResult", "User deleted successfully");
                    } else {
                        request.setAttribute("operationError", "User not found");
                    }
                } catch (NumberFormatException e) {
                    request.setAttribute("operationError", "Invalid ID format");
                }
            }
        }
        
        forwardToJsp(request, response, "/WEB-INF/jsp/database.jsp");
    }
    
    private void handleDatabasePost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        handleDatabase(request, response);
    }
    
    private void handleFileHandling(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Set upload path
        String uploadPath = getServletContext().getRealPath("/uploads");
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        
        request.setAttribute("uploadPath", uploadPath);
        
        // Get uploaded files from session
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> uploadedFiles = 
            (List<Map<String, Object>>) request.getSession().getAttribute("uploadedFiles");
        
        if (uploadedFiles == null) {
            uploadedFiles = new ArrayList<>();
        }
        
        // Handle file operations
        String action = request.getParameter("action");
        if ("download".equals(action)) {
            String fileName = request.getParameter("file");
            if (fileName != null) {
                File file = new File(uploadPath + File.separator + fileName);
                if (file.exists()) {
                    response.setContentType("application/octet-stream");
                    response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
                    response.setHeader("Content-Length", String.valueOf(file.length()));
                    
                    try (FileInputStream fis = new FileInputStream(file);
                         OutputStream os = response.getOutputStream()) {
                        
                        byte[] buffer = new byte[4096];
                        int bytesRead;
                        while ((bytesRead = fis.read(buffer)) != -1) {
                            os.write(buffer, 0, bytesRead);
                        }
                    }
                    return;
                }
            }
        } else if ("delete".equals(action)) {
            String fileName = request.getParameter("file");
            if (fileName != null) {
                File file = new File(uploadPath + File.separator + fileName);
                if (file.exists() && file.delete()) {
                    uploadedFiles.removeIf(f -> fileName.equals(f.get("name")));
                    request.getSession().setAttribute("uploadedFiles", uploadedFiles);
                    request.setAttribute("operationResult", "File deleted successfully");
                } else {
                    request.setAttribute("operationError", "Failed to delete file");
                }
            }
        } else if ("writeText".equals(action)) {
            String textFileName = request.getParameter("textFileName");
            String textContent = request.getParameter("textContent");
            
            if (textFileName != null && textContent != null) {
                try {
                    String filePath = uploadPath + File.separator + textFileName;
                    try (FileWriter writer = new FileWriter(filePath)) {
                        writer.write(textContent);
                    }
                    request.setAttribute("operationResult", "Text file written successfully");
                } catch (Exception e) {
                    request.setAttribute("operationError", "Error writing file: " + e.getMessage());
                }
            }
        } else if ("readText".equals(action)) {
            String textFileName = request.getParameter("textFileName");
            
            if (textFileName != null) {
                try {
                    String filePath = uploadPath + File.separator + textFileName;
                    File file = new File(filePath);
                    if (file.exists()) {
                        StringBuilder content = new StringBuilder();
                        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                            String line;
                            while ((line = reader.readLine()) != null) {
                                content.append(line).append("\n");
                            }
                        }
                        request.setAttribute("textContent", content.toString());
                        request.setAttribute("textFileName", textFileName);
                    } else {
                        request.setAttribute("operationError", "File not found");
                    }
                } catch (Exception e) {
                    request.setAttribute("operationError", "Error reading file: " + e.getMessage());
                }
            }
        }
        
        // Handle file upload
        if (request.getContentType() != null && request.getContentType().startsWith("multipart/form-data")) {
            try {
                Part filePart = request.getPart("file");
                String description = request.getParameter("description");
                
                if (filePart != null && filePart.getSize() > 0) {
                    String fileName = filePart.getSubmittedFileName();
                    long fileSize = filePart.getSize();
                    
                    // Validate file size
                    if (fileSize > 10 * 1024 * 1024) {
                        request.setAttribute("operationError", "File size too large (max 10MB)");
                    } else {
                        // Save file
                        String filePath = uploadPath + File.separator + fileName;
                        try (InputStream input = filePart.getInputStream();
                             FileOutputStream output = new FileOutputStream(filePath)) {
                            
                            byte[] buffer = new byte[4096];
                            int bytesRead;
                            while ((bytesRead = input.read(buffer)) != -1) {
                                output.write(buffer, 0, bytesRead);
                            }
                        }
                        
                        // Store file info
                        Map<String, Object> fileInfo = new HashMap<>();
                        fileInfo.put("name", fileName);
                        fileInfo.put("size", fileSize);
                        fileInfo.put("description", description);
                        fileInfo.put("uploadTime", new Date());
                        fileInfo.put("path", filePath);
                        
                        uploadedFiles.add(fileInfo);
                        request.getSession().setAttribute("uploadedFiles", uploadedFiles);
                        
                        request.setAttribute("operationResult", "File uploaded successfully");
                    }
                }
            } catch (Exception e) {
                request.setAttribute("operationError", "Upload error: " + e.getMessage());
            }
        }
        
        request.getSession().setAttribute("uploadedFiles", uploadedFiles);
        forwardToJsp(request, response, "/WEB-INF/jsp/filehandling.jsp");
    }
    
    private void handleFileHandlingPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        handleFileHandling(request, response);
    }
    
    private void handleError(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Simulate an error for demonstration
        String errorType = request.getParameter("type");
        
        if ("runtime".equals(errorType)) {
            throw new RuntimeException("This is a simulated runtime error");
        } else if ("nullpointer".equals(errorType)) {
            String nullString = null;
            nullString.length(); // This will cause NullPointerException
        } else if ("numberformat".equals(errorType)) {
            Integer.parseInt("not-a-number");
        } else if ("io".equals(errorType)) {
            throw new IOException("This is a simulated IO error");
        } else {
            // Just show the error page without throwing an exception
            forwardToJsp(request, response, "/WEB-INF/jsp/error.jsp");
        }
    }
    
    private void forwardToJsp(HttpServletRequest request, HttpServletResponse response, String jspPath) 
            throws ServletException, IOException {
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(jspPath);
        dispatcher.forward(request, response);
    }
    
    private int getVisitCount(HttpSession session) {
        Integer count = (Integer) session.getAttribute("visitCount");
        if (count == null) {
            count = 1;
        } else {
            count++;
        }
        session.setAttribute("visitCount", count);
        return count;
    }
    
    @Override
    public void destroy() {
        super.destroy();
        
        // Cleanup resources
        if (executorService != null) {
            executorService.shutdown();
        }
        
        System.out.println("JspBasicsDemo destroyed");
    }
}

// Supporting class for JSP demonstrations
class JspUser {
    private int id;
    private String name;
    private String email;
    private int age;
    
    public JspUser() {}
    
    public JspUser(int id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }
    
    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    @Override
    public String toString() {
        return String.format("JspUser{id=%d, name='%s', email='%s', age=%d}", 
                           id, name, email, age);
    }
}
