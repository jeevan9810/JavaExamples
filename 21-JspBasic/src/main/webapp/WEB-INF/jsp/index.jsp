<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.util.concurrent.*" %>
<%@ page import="com.javaexamples.jsp.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>JSP Basics</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            line-height: 1.6;
            color: #333;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            margin: 0;
            padding: 20px;
            min-height: 100vh;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        .card {
            background: white;
            border-radius: 8px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            padding: 20px;
            margin-bottom: 20px;
            transition: transform 0.3s ease;
        }
        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 12px rgba(0, 0, 0, 0.15);
        }
        .btn {
            background: #007bff;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            transition: all 0.3s ease;
        }
        .btn:hover {
            background: #0056b3;
            transform: translateY(-2px);
        }
        .btn-secondary {
            background: #6c757d;
            color: white;
        }
        .btn-secondary:hover {
            background: #5a6268;
        }
        .nav {
            background: rgba(255, 255, 255, 0.95);
            padding: 15px 0;
            border-radius: 8px 8px 0 0 0;
            margin-bottom: 20px;
        }
        .nav a {
            color: white;
            text-decoration: none;
            margin: 0 15px;
            font-weight: 500;
        }
        .nav a:hover {
            color: #f8f9fa;
        }
        .table {
            width: 100%;
            border-collapse: collapse;
            margin: 20px 0;
            background: white;
            border-radius: 8px;
            overflow: hidden;
        }
        th, td {
            border: 1px solid #e9ecef;
            padding: 12px;
            text-align: left;
        }
        th {
            background: #f8f9fa;
            font-weight: 600;
            color: white;
        }
        .code-block {
            background: #f8f9fa;
            border: 1px solid #e9ecef;
            border-radius: 4px;
            padding: 15px;
            overflow-x: auto;
            font-family: 'Courier New', monospace;
            font-size: 14px;
            line-height: 1.4;
        }
        .status {
            padding: 4px 8px;
            border-radius: 4px;
            font-size: 12px;
            font-weight: bold;
        }
        .status.success {
            background: #28a745;
            color: white;
        }
        .status.error {
            background: #dc3545;
            color: white;
        }
        .status.warning {
            background: #ffc107;
            color: #212529;
            color: white;
        }
        .status.info {
            background: #17a2b8;
            color: white;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-control {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }
        .form-control:focus {
            outline: none;
            border-color: #007bff;
            box-shadow: 0 0 0 2px rgba(0, 123, 255, 0.2);
        }
        .alert {
            padding: 15px;
            border-radius: 4px;
            margin-bottom: 20px;
        }
        .alert.success {
            background: #d4edda;
            border-color: #c3e6cb;
            color: #155724;
        }
        .alert.error {
            background: #f8d7da;
            border-color: #dc3545;
            color: #721c24;
        }
    </style>
</head>
<body>
    <nav class="nav">
        <a href="index.jsp">Home</a>
        <a href="basics.jsp">Basics</a>
        <a href="expressions.jsp">Expressions</a>
        <a href="directives.jsp">Directives</a>
        <a href="actions.jsp">Actions</a>
        <a href="session.jsp">Session</a>
        <a href="database.jsp">Database</a>
        <a href="filehandling.jsp">File Handling</a>
        <a href="error.jsp">Error Handling</a>
    </nav>
    
    <div class="container">
        <h1>JSP Basics</h1>
        <p>Welcome to JSP basics demonstration. This page showcases various JSP concepts and features.</p>
        
        <div class="card">
            <h2>Quick Links</h2>
            <a href="basics.jsp" class="btn">JSP Basics</a>
            <a href="expressions.jsp" class="btn btn-secondary">JSP Expressions</a>
            <a href="directives.jsp" class="btn btn-secondary">JSP Directives</a>
            <a href="actions.jsp" class="btn btn-secondary">JSP Actions</a>
            <a href="session.jsp" class="btn btn-secondary">Session Management</a>
            <a href="database.jsp" class="btn btn-secondary">Database Integration</a>
            <a href="filehandling.jsp" class="btn btn-secondary">File Handling</a>
            <a href="error.jsp" class="btn btn-secondary">Error Handling</a>
        </div>
        
        <div class="card">
            <h2>Current Time</h2>
            <p>Server time: <%= new java.util.Date() %></p>
            <p>Session ID: <%= session.getId() %></p>
            <p>User: <%= session.getAttribute("user") != null ? session.getAttribute("user") : "Not logged in" %></p>
        </div>
        
        <div class="card">
            <h2>Request Information</h2>
            <p><strong>Request Method:</strong> <%= request.getMethod() %></p>
            <p><strong>Request URI:</strong> <%= request.getRequestURI() %></p>
            <p><strong>Query String:</strong> <%= request.getQueryString() %></p>
            <p><strong>User Agent:</strong> <%= request.getHeader("User-Agent") %></p>
        </div>
        
        <div class="card">
            <h2>Session Attributes</h2>
            <%
                Enumeration<String> attrNames = session.getAttributeNames();
                while (attrNames.hasMoreElements()) {
                    String name = attrNames.nextElement();
                    Object value = session.getAttribute(name);
            %>
            <p><strong><%= name %>:</strong> <%= value != null ? value.toString() : "null" %></p>
                <%
            }
        </div>
        
        <div class="card">
            <h2>System Properties</h2>
            <p><strong>Java Version:</strong> <%= System.getProperty("java.version") %></p>
            <p><strong>Server Info:</strong> <%= application.getServerInfo() %></p>
            <p><strong>Servlet Container:</strong> <%= getServletContext().getServerInfo() %></p>
        </div>
    </div>
    
    <script>
        // Auto-refresh every 5 seconds
        setTimeout(function() {
            location.reload();
        }, 5000);
        
        // AJAX for real-time updates
        function updateTime() {
            fetch('/app/time')
                .then(response => response.json())
                .then(data => {
                    const timeElement = document.getElementById('currentTime');
                    if (timeElement) {
                        timeElement.textContent = data.time;
                    }
                })
                .catch(error => {
                    console.error('Error fetching time:', error);
                });
        }
        
        // Initialize time display
        updateTime();
        
        // Update time every 5 seconds
        setInterval(updateTime, 5000);
        
        // Form submission
        function submitForm(formId) {
            const form = document.getElementById(formId);
            const formData = new FormData(form);
            
            fetch('/app/submit', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: formData
            })
            .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        showAlert('Success: ' + data.message, 'success');
                        if (formId) {
                            form.reset();
                        }
                        
                        // Update relevant parts of page
                        if (formId === 'userForm') {
                            const userElement = document.getElementById('userInfo');
                            if (userElement) {
                                userElement.textContent = 'User: ' + data.user;
                            }
                        }
                    }
                    
                    } else {
                        showAlert('Error: ' + data.message, 'error');
                    }
                })
                .catch(error => {
                    showAlert('Error: ' + error.message, 'error');
                });
        }
        
        function showAlert(message, type) {
            const alertDiv = document.createElement('div');
            alertDiv.className = 'alert alert ' + type;
            alertDiv.textContent = message;
            document.body.appendChild(alertDiv);
            
            setTimeout(() => {
                document.body.removeChild(alertDiv);
            }, 3000);
        }
    </script>
</body>
</html>
