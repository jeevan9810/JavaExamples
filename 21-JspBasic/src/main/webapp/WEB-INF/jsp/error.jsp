<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.io.*" %>
<%@ page isErrorPage="true" %>

<!DOCTYPE html>
<html>
<head>
    <title>Error Page</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background: #f8f9fa; }
        .error-container { max-width: 800px; margin: 0 auto; }
        .error-card { background: white; padding: 30px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }
        .error-code { font-size: 48px; color: #dc3545; font-weight: bold; }
        .error-message { font-size: 18px; color: #6c757d; margin: 20px 0; }
        .error-details { background: #f8f9fa; padding: 15px; border-radius: 4px; margin: 20px 0; }
        .stack-trace { background: #f4f4f4; padding: 15px; border-radius: 4px; font-family: monospace; font-size: 12px; overflow-x: auto; max-height: 300px; overflow-y: auto; }
        .btn { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; text-decoration: none; display: inline-block; }
        .btn-secondary { background: #6c757d; }
        .info-table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        .info-table th, .info-table td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        .info-table th { background: #f8f9fa; }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-card">
            <div class="error-code">500</div>
            <h1>Internal Server Error</h1>
            <p class="error-message">An unexpected error occurred while processing your request.</p>
            
            <%
                // Get error information
                Throwable throwable = (Throwable) request.getAttribute("javax.servlet.error.exception");
                Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
                String servletName = (String) request.getAttribute("javax.servlet.error.servlet_name");
                String requestUri = (String) request.getAttribute("javax.servlet.error.request_uri");
                
                if (throwable == null) {
                    throwable = exception;
                }
            %>
            
            <div class="error-details">
                <h3>Error Details</h3>
                <table class="info-table">
                    <tr>
                        <th>Status Code</th>
                        <td><%= statusCode != null ? statusCode : "Unknown" %></td>
                    </tr>
                    <tr>
                        <th>Request URI</th>
                        <td><%= requestUri != null ? requestUri : "Unknown" %></td>
                    </tr>
                    <tr>
                        <th>Servlet Name</th>
                        <td><%= servletName != null ? servletName : "Unknown" %></td>
                    </tr>
                    <tr>
                        <th>Error Type</th>
                        <td><%= throwable != null ? throwable.getClass().getSimpleName() : "Unknown" %></td>
                    </tr>
                    <tr>
                        <th>Error Message</th>
                        <td><%= throwable != null ? throwable.getMessage() : "No message available" %></td>
                    </tr>
                </table>
            </div>
            
            <% if (throwable != null) { %>
                <div class="stack-trace">
                    <h3>Stack Trace</h3>
                    <%
                        StringWriter sw = new StringWriter();
                        PrintWriter pw = new PrintWriter(sw);
                        throwable.printStackTrace(pw);
                        String stackTrace = sw.toString();
                        
                        // Limit stack trace length for display
                        if (stackTrace.length() > 2000) {
                            stackTrace = stackTrace.substring(0, 2000) + "...";
                        }
                    %>
                    <pre><%= stackTrace %></pre>
                </div>
            <% } %>
            
            <div class="error-details">
                <h3>Request Information</h3>
                <table class="info-table">
                    <tr>
                        <th>Method</th>
                        <td><%= request.getMethod() %></td>
                    </tr>
                    <tr>
                        <th>Query String</th>
                        <td><%= request.getQueryString() != null ? request.getQueryString() : "None" %></td>
                    </tr>
                    <tr>
                        <th>User Agent</th>
                        <td><%= request.getHeader("User-Agent") %></td>
                    </tr>
                    <tr>
                        <th>Remote Address</th>
                        <td><%= request.getRemoteAddr() %></td>
                    </tr>
                    <tr>
                        <th>Session ID</th>
                        <td><%= session.getId() %></td>
                    </tr>
                </table>
            </div>
            
            <div class="error-details">
                <h3>System Information</h3>
                <table class="info-table">
                    <tr>
                        <th>Server Info</th>
                        <td><%= application.getServerInfo() %></td>
                    </tr>
                    <tr>
                        <th>Java Version</th>
                        <td><%= System.getProperty("java.version") %></td>
                    </tr>
                    <tr>
                        <th>Operating System</th>
                        <td><%= System.getProperty("os.name") + " " + System.getProperty("os.version") %></td>
                    </tr>
                    <tr>
                        <th>Available Memory</th>
                        <td><%= Runtime.getRuntime().freeMemory() / 1024 / 1024 %> MB</td>
                    </tr>
                    <tr>
                        <th>Total Memory</th>
                        <td><%= Runtime.getRuntime().totalMemory() / 1024 / 1024 %> MB</td>
                    </tr>
                </table>
            </div>
            
            <div class="error-details">
                <h3>Session Attributes</h3>
                <table class="info-table">
                    <tr>
                        <th>Attribute Name</th>
                        <th>Value</th>
                    </tr>
                    <%
                        Enumeration<String> attrNames = session.getAttributeNames();
                        while (attrNames.hasMoreElements()) {
                            String name = attrNames.nextElement();
                            Object value = session.getAttribute(name);
                    %>
                        <tr>
                            <td><%= name %></td>
                            <td><%= value != null ? value.toString() : "null" %></td>
                        </tr>
                    <%
                        }
                    %>
                </table>
            </div>
            
            <div class="error-details">
                <h3>Request Headers</h3>
                <table class="info-table">
                    <tr>
                        <th>Header Name</th>
                        <th>Value</th>
                    </tr>
                    <%
                        Enumeration<String> headerNames = request.getHeaderNames();
                        while (headerNames.hasMoreElements()) {
                            String headerName = headerNames.nextElement();
                            String headerValue = request.getHeader(headerName);
                    %>
                        <tr>
                            <td><%= headerName %></td>
                            <td><%= headerValue %></td>
                        </tr>
                    <%
                        }
                    %>
                </table>
            </div>
            
            <div style="margin-top: 30px;">
                <a href="javascript:history.back()" class="btn btn-secondary">Go Back</a>
                <a href="index.jsp" class="btn">Go to Home</a>
            </div>
            
            <div style="margin-top: 20px; font-size: 12px; color: #6c757d;">
                <p>Error occurred at: <%= new Date() %></p>
                <p>Please contact the system administrator if this problem persists.</p>
            </div>
        </div>
    </div>
    
    <script>
        // Auto-refresh after 30 seconds
        setTimeout(function() {
            if (confirm('The page will refresh in 30 seconds. Continue?')) {
                location.reload();
            }
        }, 30000);
        
        // Copy error details to clipboard
        function copyErrorDetails() {
            const errorText = document.querySelector('.stack-trace pre').textContent;
            navigator.clipboard.writeText(errorText).then(function() {
                alert('Error details copied to clipboard');
            });
        }
        
        // Email error report
        function emailErrorReport() {
            const errorText = document.querySelector('.stack-trace pre').textContent;
            const subject = 'Error Report - ' + new Date().toISOString();
            const body = 'Error Details:\n\n' + errorText;
            
            window.location.href = 'mailto:admin@example.com?subject=' + encodeURIComponent(subject) + '&body=' + encodeURIComponent(body);
        }
    </script>
</body>
</html>
