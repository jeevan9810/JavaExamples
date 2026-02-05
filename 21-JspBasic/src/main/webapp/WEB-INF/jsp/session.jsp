<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.util.concurrent.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Session Management</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { background: white; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .btn { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; }
        .btn-danger { background: #dc3545; }
        .form-group { margin-bottom: 15px; }
        .form-control { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
    </style>
</head>
<body>
    <h1>Session Management</h1>
    
    <div class="card">
        <h2>Session Information</h2>
        <p>Session ID: <%= session.getId() %></p>
        <p>Creation Time: <%= new Date(session.getCreationTime()) %></p>
        <p>Last Accessed: <%= new Date(session.getLastAccessedTime()) %></p>
        <p>Session Timeout: <%= session.getMaxInactiveInterval() %> seconds</p>
        <p>Is New: <%= session.isNew() ? "Yes" : "No" %></p>
    </div>
    
    <div class="card">
        <h2>Session Attributes</h2>
        <%
            // Set session attributes
            session.setAttribute("username", "John Doe");
            session.setAttribute("loginTime", new Date());
            session.setAttribute("userRole", "admin");
            session.setAttribute("preferences", Arrays.asList("darkMode", "notifications"));
        %>
        
        <p>Username: <%= session.getAttribute("username") %></p>
        <p>Login Time: <%= session.getAttribute("loginTime") %></p>
        <p>User Role: <%= session.getAttribute("userRole") %></p>
        <p>Preferences: <%= session.getAttribute("preferences") %></p>
        
        <h3>All Session Attributes:</h3>
        <ul>
            <%
                Enumeration<String> attrNames = session.getAttributeNames();
                while (attrNames.hasMoreElements()) {
                    String name = attrNames.nextElement();
                    Object value = session.getAttribute(name);
            %>
                <li><strong><%= name %>:</strong> <%= value != null ? value.toString() : "null" %></li>
            <%
                }
            %>
        </ul>
    </div>
    
    <div class="card">
        <h2>Session Operations</h2>
        
        <h3>Update Session Attribute</h3>
        <form method="post" action="session.jsp">
            <div class="form-group">
                <label>Attribute Name:</label>
                <input type="text" name="attrName" class="form-control" required />
            </div>
            <div class="form-group">
                <label>Attribute Value:</label>
                <input type="text" name="attrValue" class="form-control" required />
            </div>
            <button type="submit" name="action" value="set" class="btn">Set Attribute</button>
        </form>
        
        <%
            String action = request.getParameter("action");
            if ("set".equals(action)) {
                String attrName = request.getParameter("attrName");
                String attrValue = request.getParameter("attrValue");
                if (attrName != null && attrValue != null) {
                    session.setAttribute(attrName, attrValue);
        %>
                    <p style="color: green;">Attribute '<%= attrName %>' set to '<%= attrValue %>'</p>
        <%
                }
            }
        %>
        
        <h3>Remove Session Attribute</h3>
        <form method="post" action="session.jsp">
            <div class="form-group">
                <label>Attribute to Remove:</label>
                <input type="text" name="removeAttr" class="form-control" required />
            </div>
            <button type="submit" name="action" value="remove" class="btn btn-danger">Remove Attribute</button>
        </form>
        
        <%
            if ("remove".equals(action)) {
                String removeAttr = request.getParameter("removeAttr");
                if (removeAttr != null) {
                    session.removeAttribute(removeAttr);
        %>
                    <p style="color: red;">Attribute '<%= removeAttr %>' removed</p>
        <%
                }
            }
        %>
        
        <h3>Session Operations</h3>
        <form method="post" action="session.jsp">
            <button type="submit" name="action" value="invalidate" class="btn btn-danger">Invalidate Session</button>
            <button type="submit" name="action" value="timeout" class="btn">Set Timeout (5 min)</button>
            <button type="submit" name="action" value="new" class="btn">New Session</button>
        </form>
        
        <%
            if ("invalidate".equals(action)) {
                session.invalidate();
        %>
                <p style="color: red;">Session invalidated!</p>
        <%
            } else if ("timeout".equals(action)) {
                session.setMaxInactiveInterval(300); // 5 minutes
        %>
                <p style="color: blue;">Session timeout set to 5 minutes</p>
        <%
            } else if ("new".equals(action)) {
                session.invalidate();
                session = request.getSession(true);
        %>
                <p style="color: green;">New session created!</p>
        <%
            }
        %>
    </div>
    
    <div class="card">
        <h2>Session Tracking</h2>
        <p>Visit count: 
            <%
                Integer visitCount = (Integer) session.getAttribute("visitCount");
                if (visitCount == null) {
                    visitCount = 1;
                } else {
                    visitCount++;
                }
                session.setAttribute("visitCount", visitCount);
                out.println(visitCount);
            %>
        </p>
        
        <p>Last visit: 
            <%
                Date lastVisit = (Date) session.getAttribute("lastVisit");
                if (lastVisit != null) {
                    out.println(lastVisit);
                } else {
                    out.println("First visit");
                }
                session.setAttribute("lastVisit", new Date());
            %>
        </p>
    </div>
    
    <div class="card">
        <h2>Session Security</h2>
        <p>Session is secure: <%= request.isSecure() ? "Yes" : "No" %></p>
        <p>Session ID from URL: <%= request.isRequestedSessionIdFromURL() ? "Yes" : "No" %></p>
        <p>Session ID from Cookie: <%= request.isRequestedSessionIdFromCookie() ? "Yes" : "No" %></p>
        <p>Session ID is valid: <%= request.isRequestedSessionIdValid() ? "Yes" : "No" %></p>
    </div>
    
    <div class="card">
        <h2>Session Listeners</h2>
        <p>Session listeners can track session lifecycle events:</p>
        <ul>
            <li>HttpSessionListener - session creation/destruction</li>
            <li>HttpSessionAttributeListener - attribute changes</li>
            <li>HttpSessionBindingListener - attribute binding/unbinding</li>
            <li>HttpSessionActivationListener - session passivation/activation</li>
        </ul>
    </div>
</body>
</html>
