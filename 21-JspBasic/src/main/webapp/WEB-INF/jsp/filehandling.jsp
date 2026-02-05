<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.io.*, java.nio.file.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>File Handling</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { background: white; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .btn { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; }
        .btn-danger { background: #dc3545; }
        .form-group { margin-bottom: 15px; }
        .form-control { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        .file-list { max-height: 300px; overflow-y: auto; border: 1px solid #ddd; padding: 10px; }
        .file-item { padding: 5px; border-bottom: 1px solid #eee; }
        .file-item:last-child { border-bottom: none; }
        .error { color: red; }
        .success { color: green; }
    </style>
</head>
<body>
    <h1>File Handling</h1>
    
    <div class="card">
        <h2>Upload Directory</h2>
        <p>Upload path: <%= application.getRealPath("/uploads") %></p>
        <p>Upload directory exists: 
            <%
                String uploadPath = application.getRealPath("/uploads");
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }
                out.println(uploadDir.exists() ? "<span class='success'>Yes</span>" : "<span class='error'>No</span>");
            %>
        </p>
    </div>
    
    <div class="card">
        <h2>File Upload</h2>
        <form method="post" action="filehandling.jsp" enctype="multipart/form-data">
            <div class="form-group">
                <label>Select File:</label>
                <input type="file" name="file" class="form-control" required />
            </div>
            <div class="form-group">
                <label>Description:</label>
                <input type="text" name="description" class="form-control" />
            </div>
            <button type="submit" name="action" value="upload" class="btn">Upload File</button>
        </form>
        
        <%
            String action = request.getParameter("action");
            if ("upload".equals(action)) {
                try {
                    Part filePart = request.getPart("file");
                    String description = request.getParameter("description");
                    
                    if (filePart != null && filePart.getSize() > 0) {
                        String fileName = filePart.getSubmittedFileName();
                        long fileSize = filePart.getSize();
                        
                        // Validate file size (max 10MB)
                        if (fileSize > 10 * 1024 * 1024) {
                            out.println("<p class='error'>File size too large (max 10MB)</p>");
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
                            
                            // Store file info in session
                            Map<String, Object> fileInfo = new HashMap<>();
                            fileInfo.put("name", fileName);
                            fileInfo.put("size", fileSize);
                            fileInfo.put("description", description);
                            fileInfo.put("uploadTime", new Date());
                            fileInfo.put("path", filePath);
                            
                            @SuppressWarnings("unchecked")
                            List<Map<String, Object>> uploadedFiles = 
                                (List<Map<String, Object>>) session.getAttribute("uploadedFiles");
                            if (uploadedFiles == null) {
                                uploadedFiles = new ArrayList<>();
                            }
                            uploadedFiles.add(fileInfo);
                            session.setAttribute("uploadedFiles", uploadedFiles);
                            
                            out.println("<p class='success'>File uploaded successfully: " + fileName + "</p>");
                        }
                    }
                } catch (Exception e) {
                    out.println("<p class='error'>Upload error: " + e.getMessage() + "</p>");
                }
            }
        %>
    </div>
    
    <div class="card">
        <h2>Uploaded Files</h2>
        <div class="file-list">
            <%
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> uploadedFiles = 
                    (List<Map<String, Object>>) session.getAttribute("uploadedFiles");
                
                if (uploadedFiles != null && !uploadedFiles.isEmpty()) {
                    for (Map<String, Object> file : uploadedFiles) {
            %>
                        <div class="file-item">
                            <strong><%= file.get("name") %></strong><br>
                            Size: <%= formatFileSize((Long) file.get("size")) %><br>
                            Description: <%= file.get("description") != null ? file.get("description") : "N/A" %><br>
                            Upload Time: <%= file.get("uploadTime") %><br>
                            <a href="filehandling.jsp?action=download&file=<%= file.get("name") %>" class="btn">Download</a>
                            <a href="filehandling.jsp?action=delete&file=<%= file.get("name") %>" 
                               class="btn btn-danger" onclick="return confirm('Delete this file?')">Delete</a>
                        </div>
            <%
                    }
                } else {
                    out.println("<p>No files uploaded yet.</p>");
                }
            %>
        </div>
    </div>
    
    <div class="card">
        <h2>File Operations</h2>
        
        <%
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
                    } else {
                        out.println("<p class='error'>File not found: " + fileName + "</p>");
                    }
                }
            }
            
            if ("delete".equals(action)) {
                String fileName = request.getParameter("file");
                if (fileName != null) {
                    File file = new File(uploadPath + File.separator + fileName);
                    if (file.exists() && file.delete()) {
                        // Remove from session
                        @SuppressWarnings("unchecked")
                        List<Map<String, Object>> files = 
                            (List<Map<String, Object>>) session.getAttribute("uploadedFiles");
                        if (files != null) {
                            files.removeIf(f -> fileName.equals(f.get("name")));
                            session.setAttribute("uploadedFiles", files);
                        }
                        out.println("<p class='success'>File deleted: " + fileName + "</p>");
                    } else {
                        out.println("<p class='error'>Failed to delete file: " + fileName + "</p>");
                    }
                }
            }
        %>
    </div>
    
    <div class="card">
        <h2>File System Information</h2>
        <%
            File uploadDirectory = new File(uploadPath);
            if (uploadDirectory.exists()) {
                File[] files = uploadDirectory.listFiles();
                if (files != null) {
                    out.println("<p><strong>Total files in directory:</strong> " + files.length + "</p>");
                    
                    long totalSize = 0;
                    for (File file : files) {
                        if (file.isFile()) {
                            totalSize += file.length();
                        }
                    }
                    out.println("<p><strong>Total size:</strong> " + formatFileSize(totalSize) + "</p>");
                    
                    out.println("<p><strong>Directory contents:</strong></p>");
                    out.println("<ul>");
                    for (File file : files) {
                        if (file.isFile()) {
                            out.println("<li>" + file.getName() + " (" + formatFileSize(file.length()) + ")</li>");
                        }
                    }
                    out.println("</ul>");
                }
            }
        %>
    </div>
    
    <div class="card">
        <h2>Text File Operations</h2>
        <form method="post" action="filehandling.jsp">
            <div class="form-group">
                <label>File Name:</label>
                <input type="text" name="textFileName" class="form-control" placeholder="example.txt" required />
            </div>
            <div class="form-group">
                <label>Content:</label>
                <textarea name="textContent" class="form-control" rows="5" required></textarea>
            </div>
            <button type="submit" name="action" value="writeText" class="btn">Write Text File</button>
            <button type="submit" name="action" value="readText" class="btn">Read Text File</button>
        </form>
        
        <%
            if ("writeText".equals(action)) {
                String textFileName = request.getParameter("textFileName");
                String textContent = request.getParameter("textContent");
                
                if (textFileName != null && textContent != null) {
                    try {
                        String filePath = uploadPath + File.separator + textFileName;
                        try (FileWriter writer = new FileWriter(filePath)) {
                            writer.write(textContent);
                        }
                        out.println("<p class='success'>Text file written: " + textFileName + "</p>");
                    } catch (Exception e) {
                        out.println("<p class='error'>Error writing file: " + e.getMessage() + "</p>");
                    }
                }
            }
            
            if ("readText".equals(action)) {
                String textFileName = request.getParameter("textFileName");
                
                if (textFileName != null) {
                    try {
                        String filePath = uploadPath + File.separator + textFileName;
                        File file = new File(filePath);
                        if (file.exists()) {
                            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                                out.println("<h3>Content of " + textFileName + ":</h3>");
                                out.println("<pre>");
                                String line;
                                while ((line = reader.readLine()) != null) {
                                    out.println(line);
                                }
                                out.println("</pre>");
                            }
                        } else {
                            out.println("<p class='error'>File not found: " + textFileName + "</p>");
                        }
                    } catch (Exception e) {
                        out.println("<p class='error'>Error reading file: " + e.getMessage() + "</p>");
                    }
                }
            }
        %>
    </div>
    
    <div class="card">
        <h2>File Properties</h2>
        <%
            File tempFile = new File(uploadPath + File.separator + "temp.txt");
            if (!tempFile.exists()) {
                try (FileWriter writer = new FileWriter(tempFile)) {
                    writer.write("Temporary file for testing");
                }
            }
            
            out.println("<p><strong>File:</strong> " + tempFile.getName() + "</p>");
            out.println("<p><strong>Path:</strong> " + tempFile.getPath() + "</p>");
            out.println("<p><strong>Absolute Path:</strong> " + tempFile.getAbsolutePath() + "</p>");
            out.println("<p><strong>Size:</strong> " + formatFileSize(tempFile.length()) + "</p>");
            out.println("<p><strong>Last Modified:</strong> " + new Date(tempFile.lastModified()) + "</p>");
            out.println("<p><strong>Readable:</strong> " + tempFile.canRead() + "</p>");
            out.println("<p><strong>Writable:</strong> " + tempFile.canWrite() + "</p>");
            out.println("<p><strong>Hidden:</strong> " + tempFile.isHidden() + "</p>");
        %>
    </div>
</body>
</html>

<%!
    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.1f KB", size / 1024.0);
        } else {
            return String.format("%.1f MB", size / (1024.0 * 1024));
        }
    }
%>
