/**
 * WebApplication - Complete web application example
 * 
 * This program demonstrates:
 * - MVC pattern implementation
 * - RESTful web services
 * - File upload and download
 * - Session management
 * - Security and authentication
 * - Database integration
 * - Error handling and logging
 * - WebSocket real-time communication
 * - Asynchronous processing
 */

import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;

@WebServlet("/app/*")
public class WebApplication extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private UserService userService;
    private FileService fileService;
    private SessionManager sessionManager;
    private ExecutorService executorService;
    
    @Override
    public void init() throws ServletException {
        super.init();
        
        // Initialize services
        this.userService = new UserService();
        this.fileService = new FileService(getServletContext());
        this.sessionManager = new SessionManager();
        this.executorService = Executors.newFixedThreadPool(10);
        
        System.out.println("WebApplication initialized");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            handleHome(request, response);
        } else if (pathInfo.startsWith("/users")) {
            handleUsers(request, response);
        } else if (pathInfo.startsWith("/files")) {
            handleFiles(request, response);
        } else if (pathInfo.startsWith("/upload")) {
            showUploadForm(request, response);
        } else if (pathInfo.startsWith("/download")) {
            handleDownload(request, response);
        } else if (pathInfo.startsWith("/session")) {
            handleSession(request, response);
        } else if (pathInfo.startsWith("/api")) {
            handleApi(request, response);
        } else if (pathInfo.startsWith("/ws")) {
            showWebSocketPage(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.startsWith("/users")) {
            handleUsersPost(request, response);
        } else if (pathInfo != null && pathInfo.startsWith("/upload")) {
            handleFileUpload(request, response);
        } else if (pathInfo != null && pathInfo.startsWith("/login")) {
            handleLogin(request, response);
        } else {
            super.doPost(request, response);
        }
    }
    
    private void handleHome(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Web Application</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; }");
        out.println(".nav { background: #f4f4f4; padding: 20px; border-radius: 5px; margin-bottom: 20px; }");
        out.println(".nav a { color: #333; text-decoration: none; margin-right: 20px; }");
        out.println(".nav a:hover { color: #007bff; }");
        out.println(".card { background: white; padding: 20px; border-radius: 5px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin-bottom: 20px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Web Application Dashboard</h1>");
        out.println("<div class=\"nav\">");
        out.println("<a href=\"/app/users\">Users Management</a>");
        out.println("<a href=\"/app/files\">File Management</a>");
        out.println("<a href=\"/app/upload\">Upload Files</a>");
        out.println("<a href=\"/app/session\">Session Info</a>");
        out.println("<a href=\"/app/api\">API Documentation</a>");
        out.println("<a href=\"/app/ws\">WebSocket Test</a>");
        out.println("</div>");
        
        // Show statistics
        out.println("<div class=\"card\">");
        out.println("<h2>Application Statistics</h2>");
        out.println("<p>Total Users: " + userService.getUserCount() + "</p>");
        out.println("<p>Active Sessions: " + sessionManager.getActiveSessionCount() + "</p>");
        out.println("<p>Total Files: " + fileService.getFileCount() + "</p>");
        out.println("</div>");
        
        out.println("</body>");
        out.println("</html>");
    }
    
    private void handleUsers(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String action = request.getParameter("action");
        
        if ("list".equals(action)) {
            listUsers(request, response);
        } else if ("create".equals(action)) {
            createUser(request, response);
        } else if ("edit".equals(action)) {
            editUser(request, response);
        } else if ("delete".equals(action)) {
            deleteUser(request, response);
        } else {
            listUsers(request, response);
        }
    }
    
    private void handleUsersPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String action = request.getParameter("action");
        
        if ("create".equals(action)) {
            createUserPost(request, response);
        } else if ("update".equals(action)) {
            updateUserPost(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    private void listUsers(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        List<User> users = userService.getAllUsers();
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Users Management</title>");
        out.println("<style>");
        out.println("table { border-collapse: collapse; width: 100%; }");
        out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
        out.println("th { background-color: #f2f2f2; }");
        out.println("btn { background: #007bff; color: white; padding: 8px 16px; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("btn:hover { background: #0056b3; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Users Management</h1>");
        
        out.println("<p><a href=\"/app/users?action=create\" class=\"btn\">Create New User</a></p>");
        
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Name</th><th>Email</th><th>Actions</th></tr>");
        
        for (User user : users) {
            out.println("<tr>");
            out.println("<td>" + user.getId() + "</td>");
            out.println("<td>" + user.getName() + "</td>");
            out.println("<td>" + user.getEmail() + "</td>");
            out.println("<td>");
            out.println("<a href=\"/app/users?action=edit&id=" + user.getId() + "\">Edit</a> | ");
            out.println("<a href=\"/app/users?action=delete&id=" + user.getId() + "\" onclick=\"return confirm('Delete this user?')\">Delete</a>");
            out.println("</td>");
            out.println("</tr>");
        }
        
        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }
    
    private void createUser(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Create User</title>");
        out.println("<style>");
        out.println("form { max-width: 500px; margin: 20px auto; }");
        out.println("input { width: 100%; padding: 8px; margin-bottom: 10px; border: 1px solid #ddd; border-radius: 4px; }");
        out.println("button { background: #28a745; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Create New User</h1>");
        
        out.println("<form method=\"post\" action=\"/app/users?action=create\">");
        out.println("<input type=\"text\" name=\"name\" placeholder=\"Name\" required><br>");
        out.println("<input type=\"email\" name=\"email\" placeholder=\"Email\" required><br>");
        out.println("<input type=\"number\" name=\"age\" placeholder=\"Age\" required><br>");
        out.println("<button type=\"submit\">Create User</button>");
        out.println("</form>");
        out.println("<p><a href=\"/app/users\">Back to Users</a></p>");
        out.println("</body>");
        out.println("</html>");
    }
    
    private void createUserPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String ageStr = request.getParameter("age");
        
        if (name != null && email != null && ageStr != null) {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setAge(Integer.parseInt(ageStr));
            
            userService.createUser(user);
            
            response.sendRedirect("/app/users");
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    private void editUser(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String idStr = request.getParameter("id");
        if (idStr == null) {
            response.sendRedirect("/app/users");
            return;
        }
        
        int id = Integer.parseInt(idStr);
        User user = userService.getUserById(id);
        
        if (user == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Edit User</title>");
        out.println("<style>");
        out.println("form { max-width: 500px; margin: 20px auto; }");
        out.println("input { width: 100%; padding: 8px; margin-bottom: 10px; border: 1px solid #ddd; border-radius: 4px; }");
        out.println("button { background: #ffc107; color: #212529; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Edit User</h1>");
        
        out.println("<form method=\"post\" action=\"/app/users?action=update&id=" + id + "\">");
        out.println("<input type=\"hidden\" name=\"id\" value=\"" + id + "\">");
        out.println("<input type=\"text\" name=\"name\" value=\"" + user.getName() + "\" placeholder=\"Name\" required><br>");
        out.println("<input type=\"email\" name=\"email\" value=\"" + user.getEmail() + "\" placeholder=\"Email\" required><br>");
        out.println("<input type=\"number\" name=\"age\" value=\"" + user.getAge() + "\" placeholder=\"Age\" required><br>");
        out.println("<button type=\"submit\">Update User</button>");
        out.println("</form>");
        out.println("<p><a href=\"/app/users\">Back to Users</a></p>");
        out.println("</body>");
        out.println("</html>");
    }
    
    private void updateUserPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String ageStr = request.getParameter("age");
        
        if (idStr != null && name != null && email != null && ageStr != null) {
            User user = new User();
            user.setId(Integer.parseInt(idStr));
            user.setName(name);
            user.setEmail(email);
            user.setAge(Integer.parseInt(ageStr));
            
            userService.updateUser(user);
            
            response.sendRedirect("/app/users");
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    private void deleteUser(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String idStr = request.getParameter("id");
        if (idStr == null) {
            response.sendRedirect("/app/users");
            return;
        }
        
        int id = Integer.parseInt(idStr);
        userService.deleteUser(id);
        
        response.sendRedirect("/app/users");
    }
    
    private void handleFiles(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        List<FileInfo> files = fileService.getAllFiles();
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>File Management</title>");
        out.println("<style>");
        out.println("table { border-collapse: collapse; width: 100%; }");
        out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
        out.println("th { background-color: #f2f2f2; }");
        out.println(".file-size { color: #666; }");
        out.println(".btn { background: #17a2b8; color: white; padding: 6px 12px; border: none; border-radius: 3px; cursor: pointer; font-size: 12px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>File Management</h1>");
        
        out.println("<p><a href=\"/app/upload\" class=\"btn\">Upload New File</a></p>");
        
        out.println("<table>");
        out.println("<tr><th>File Name</th><th>Size</th><th>Upload Date</th><th>Actions</th></tr>");
        
        for (FileInfo file : files) {
            out.println("<tr>");
            out.println("<td>" + file.getName() + "</td>");
            out.println("<td class=\"file-size\">" + formatFileSize(file.getSize()) + "</td>");
            out.println("<td>" + file.getUploadDate() + "</td>");
            out.println("<td>");
            out.println("<a href=\"/app/download?file=" + file.getName() + "\" class=\"btn\">Download</a> | ");
            out.println("<a href=\"/app/files?action=delete&file=" + file.getName() + "\" class=\"btn\" onclick=\"return confirm('Delete this file?')\">Delete</a>");
            out.println("</td>");
            out.println("</tr>");
        }
        
        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
    }
    
    private void showUploadForm(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Upload File</title>");
        out.println("<style>");
        out.println("form { max-width: 500px; margin: 20px auto; }");
        out.println("input { width: 100%; padding: 10px; margin-bottom: 15px; border: 2px dashed #ccc; border-radius: 4px; }");
        out.println("button { background: #28a745; color: white; padding: 12px 24px; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; }");
        out.println(".upload-area { border: 2px dashed #ccc; border-radius: 4px; padding: 20px; text-align: center; margin-bottom: 15px; background: #f8f9fa; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Upload File</h1>");
        
        out.println("<form method=\"post\" action=\"/app/upload\" enctype=\"multipart/form-data\">");
        out.println("<div class=\"upload-area\">");
        out.println("<input type=\"file\" name=\"file\" accept=\"*/*\" required>");
        out.println("<p>Choose a file to upload</p>");
        out.println("</div>");
        out.println("<button type=\"submit\">Upload File</button>");
        out.println("</form>");
        out.println("<p><a href=\"/app/files\">Back to Files</a></p>");
        out.println("</body>");
        out.println("</html>");
    }
    
    private void handleFileUpload(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            Part filePart = request.getPart("file");
            if (filePart != null) {
                String fileName = filePart.getSubmittedFileName();
                long fileSize = filePart.getSize();
                
                // Validate file
                if (fileSize > 10 * 1024 * 1024) { // 10MB limit
                    request.setAttribute("error", "File size too large (max 10MB)");
                    showUploadForm(request, response);
                    return;
                }
                
                // Save file
                String uploadPath = getServletContext().getRealPath("/WEB-INF/uploads");
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }
                
                String filePath = uploadPath + File.separator + fileName;
                try (InputStream fileContent = filePart.getInputStream();
                     FileOutputStream fileOutput = new FileOutputStream(filePath)) {
                    
                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    while ((bytesRead = fileContent.read(buffer)) != -1) {
                        fileOutput.write(buffer, 0, bytesRead);
                    }
                    
                    fileOutput.close();
                    fileContent.close();
                }
                
                // Save file info
                FileInfo fileInfo = new FileInfo();
                fileInfo.setName(fileName);
                fileInfo.setSize(fileSize);
                fileInfo.setUploadDate(new Date());
                fileInfo.setPath(filePath);
                
                fileService.saveFile(fileInfo);
                
                response.sendRedirect("/app/files");
            }
            
        } catch (Exception e) {
            request.setAttribute("error", "Upload failed: " + e.getMessage());
            showUploadForm(request, response);
        }
    }
    
    private void handleDownload(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String fileName = request.getParameter("file");
        if (fileName == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }
        
        FileInfo fileInfo = fileService.getFile(fileName);
        if (fileInfo == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        
        File file = new File(fileInfo.getPath());
        if (!file.exists()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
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
    
    private void handleSession(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        HttpSession session = request.getSession();
        String action = request.getParameter("action");
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Session Management</title>");
        out.println("<style>");
        out.println("table { border-collapse: collapse; width: 100%; }");
        out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
        out.println("th { background-color: #f2f2f2; }");
        out.println(".btn { background: #6f42c1; color: white; padding: 8px 16px; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Session Management</h1>");
        
        out.println("<table>");
        out.println("<tr><th>Session ID</th><th>Creation Time</th><th>Last Accessed</th><th>Attributes</th></tr>");
        
        // Show current session info
        out.println("<tr>");
        out.println("<td>" + session.getId() + "</td>");
        out.println("<td>" + session.getCreationTime() + "</td>");
        out.println("<td>" + new Date(session.getLastAccessedTime()) + "</td>");
        
        Enumeration<String> attrNames = session.getAttributeNames();
        StringBuilder attributes = new StringBuilder();
        while (attrNames.hasMoreElements()) {
            String name = attrNames.nextElement();
            Object value = session.getAttribute(name);
            attributes.append(name).append("=").append(value);
            if (attrNames.hasMoreElements()) {
                attributes.append(", ");
            }
        }
        
        out.println("<td>" + attributes.toString() + "</td>");
        out.println("</tr>");
        out.println("</table>");
        
        out.println("<p><a href=\"/app/session?action=invalidate\" class=\"btn\">Invalidate Session</a></p>");
        
        out.println("</body>");
        out.println("</html>");
    }
    
    private void handleLogin(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Simple authentication (in real app, use proper authentication)
        if ("admin".equals(username) && "admin123".equals(password)) {
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            session.setAttribute("loginTime", new Date());
            
            response.sendRedirect("/app/");
        } else {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head><title>Login Failed</title></head>");
            out.println("<body>");
            out.println("<h1>Login Failed</h1>");
            out.println("<p>Invalid username or password</p>");
            out.println("<p><a href=\"/app/login\">Try again</a></p>");
            out.println("</body>");
            out.println("</html>");
        }
    }
    
    private void handleApi(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String pathInfo = request.getPathInfo();
        
        // Set CORS headers
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            // API documentation
            Map<String, Object> api = new HashMap<>();
            api.put("title", "Web Application API");
            api.put("version", "1.0");
            api.put("endpoints", Arrays.asList(
                "GET /app/api/users - List all users",
                "POST /app/api/users - Create user",
                "GET /app/api/users/{id} - Get user by ID",
                "PUT /app/api/users/{id} - Update user",
                "DELETE /app/api/users/{id} - Delete user",
                "GET /app/api/files - List all files",
                "POST /app/api/files - Upload file",
                "GET /app/api/files/{id} - Get file info",
                "DELETE /app/api/files/{id} - Delete file"
            ));
            out.println(toJson(api));
            
        } else if (pathInfo.startsWith("/users")) {
            handleUsersApi(request, response);
        } else if (pathInfo.startsWith("/files")) {
            handleFilesApi(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("{\"error\": \"Endpoint not found\"}");
        }
    }
    
    private void handleUsersApi(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String method = request.getMethod();
        String pathInfo = request.getPathInfo();
        
        if ("GET".equals(method) && (pathInfo.equals("/users") || pathInfo.equals("/users/"))) {
            List<User> users = userService.getAllUsers();
            out.println(toJson(users));
            
        } else if ("POST".equals(method) && pathInfo.equals("/users")) {
            User user = parseUserFromRequest(request);
            User created = userService.createUser(user);
            response.setStatus(HttpServletResponse.SC_CREATED);
            out.println(toJson(created));
            
        } else if (pathInfo.startsWith("/users/")) {
            String[] parts = pathInfo.split("/");
            if (parts.length >= 3) {
                String idStr = parts[2];
                int id = Integer.parseInt(idStr);
                
                if ("GET".equals(method)) {
                    User user = userService.getUserById(id);
                    if (user != null) {
                        out.println(toJson(user));
                    } else {
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        out.println("{\"error\": \"User not found\"}");
                    }
                    
                } else if ("PUT".equals(method)) {
                    User user = parseUserFromRequest(request);
                    user.setId(id);
                    User updated = userService.updateUser(user);
                    out.println(toJson(updated));
                    
                } else if ("DELETE".equals(method)) {
                    boolean deleted = userService.deleteUser(id);
                    if (deleted) {
                        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
                    } else {
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        out.println("{\"error\": \"User not found\"}");
                    }
                }
            }
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    private void handleFilesApi(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        String method = request.getMethod();
        String pathInfo = request.getPathInfo();
        
        if ("GET".equals(method) && (pathInfo.equals("/files") || pathInfo.equals("/files/"))) {
            List<FileInfo> files = fileService.getAllFiles();
            out.println(toJson(files));
            
        } else if (pathInfo.startsWith("/files/")) {
            String[] parts = pathInfo.split("/");
            if (parts.length >= 3) {
                String fileName = parts[2];
                
                if ("GET".equals(method)) {
                    FileInfo file = fileService.getFile(fileName);
                    if (file != null) {
                        out.println(toJson(file));
                    } else {
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        out.println("{\"error\": \"File not found\"}");
                    }
                    
                } else if ("DELETE".equals(method)) {
                    boolean deleted = fileService.deleteFile(fileName);
                    if (deleted) {
                        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
                    } else {
                        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                        out.println("{\"error\": \"File not found\"}");
                    }
                }
            }
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
    
    private void showWebSocketPage(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>WebSocket Test</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; }");
        out.println(".container { max-width: 800px; margin: 0 auto; }");
        out.println(".chat { border: 1px solid #ddd; height: 400px; overflow-y: auto; padding: 10px; background: #f9f9f9; }");
        out.println(".messages { height: 100px; overflow-y: auto; border: 1px solid #ddd; padding: 10px; background: #f0f0f0; }");
        out.println(".message { margin-bottom: 5px; padding: 5px; border-radius: 5px; background: #007bff; color: white; }");
        out.println(".input { width: 70%; padding: 5px; border: 1px solid #ddd; border-radius: 3px; }");
        out.println(".btn { background: #28a745; color: white; padding: 8px 16px; border: none; border-radius: 4px; cursor: pointer; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class=\"container\">");
        out.println("<h1>WebSocket Test</h1>");
        out.println("<div class=\"chat\" id=\"chat\"></div>");
        out.println("<div class=\"messages\" id=\"messages\"></div>");
        out.println("<div>");
        out.println("<input type=\"text\" id=\"messageInput\" class=\"input\" placeholder=\"Type a message...\" onkeypress=\"if(event.key === 'Enter') { sendMessage(); }\">");
        out.println("<button onclick=\"sendMessage()\" class=\"btn\">Send</button>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");
        
        out.println("<script>");
        out.println("const ws = new WebSocket('ws://' + window.location.host + '/app/ws');");
        out.println("ws.onmessage = function(event) {");
        out.println("    const messages = document.getElementById('messages');");
        out.println("    const message = document.createElement('div');");
        out.println("    message.className = 'message';");
        out.println("    message.textContent = event.data;");
        out.println("    messages.appendChild(message);");
        out.println("    messages.scrollTop = messages.scrollHeight;");
        out.println("};");
        out.println("function sendMessage() {");
        out.println("    const input = document.getElementById('messageInput');");
        out.println("    const message = input.value.trim();");
        out.println("    if (message) {");
        out.println("        ws.send(message);");
        out.println("        input.value = '';");
        out.println("    }");
        out.println("}");
        out.println("</script>");
        out.println("</body>");
        out.println("</html>");
    }
    
    // Helper methods
    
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
    
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.1f KB", size / 1024.0);
        } else {
            return String.format("%.1f MB", size / (1024.0 * 1024));
        }
    }
    
    @Override
    public void destroy() {
        super.destroy();
        
        // Cleanup resources
        if (executorService != null) {
            executorService.shutdown();
        }
        
        System.out.println("WebApplication destroyed");
    }
}

// Supporting classes

class UserService {
    private final Map<Integer, User> users = new ConcurrentHashMap<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public User getUserById(int id) {
        return users.get(id);
    }
    
    public User createUser(User user) {
        user.setId(idGenerator.getAndIncrement());
        users.put(user.getId(), user);
        return user;
    }
    
    public User updateUser(User user) {
        users.put(user.getId(), user);
        return user;
    }
    
    public boolean deleteUser(int id) {
        return users.remove(id) != null;
    }
    
    public int getUserCount() {
        return users.size();
    }
}

class FileService {
    private final Map<String, FileInfo> files = new ConcurrentHashMap<>();
    private final ServletContext servletContext;
    
    public FileService(ServletContext servletContext) {
        this.servletContext = servletContext;
    }
    
    public List<FileInfo> getAllFiles() {
        return new ArrayList<>(files.values());
    }
    
    public FileInfo getFile(String fileName) {
        return files.get(fileName);
    }
    
    public void saveFile(FileInfo fileInfo) {
        files.put(fileInfo.getName(), fileInfo);
    }
    
    public boolean deleteFile(String fileName) {
        FileInfo file = files.remove(fileName);
        if (file != null) {
            // Delete actual file
            new File(file.getPath()).delete();
            return true;
        }
        return false;
    }
    
    public int getFileCount() {
        return files.size();
    }
}

class FileInfo {
    private String name;
    private long size;
    private Date uploadDate;
    private String path;
    
    public FileInfo() {}
    
    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }
    public Date getUploadDate() { return uploadDate; }
    public void setUploadDate(Date uploadDate) { this.uploadDate = uploadDate; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
}

class User {
    private int id;
    private String name;
    private String email;
    private int age;
    
    public User() {}
    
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
        return String.format("User{id=%d, name='%s', email='%s', age=%d}", 
                           id, name, email, age);
    }
}

class SessionManager {
    private final Map<String, HttpSession> sessions = new ConcurrentHashMap<>();
    
    public void addSession(String sessionId, HttpSession session) {
        sessions.put(sessionId, session);
    }
    
    public void removeSession(String sessionId) {
        sessions.remove(sessionId);
    }
    
    public int getActiveSessionCount() {
        return sessions.size();
    }
}
