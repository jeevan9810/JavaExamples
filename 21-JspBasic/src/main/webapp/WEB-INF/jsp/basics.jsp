<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.util.concurrent.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>JSP Basics</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { background: white; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .btn { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; }
    </style>
</head>
<body>
    <h1>JSP Basics</h1>
    
    <div class="card">
        <h2>JSP Scriptlets</h2>
        <%
            // Java code in JSP
            String message = "Hello from JSP!";
            int counter = 0;
            counter++;
        %>
        <p>Message: <%= message %></p>
        <p>Counter: <%= counter %></p>
    </div>
    
    <div class="card">
        <h2>JSP Declarations</h2>
        <%!
            // Declaration - instance variables
            private int globalCounter = 0;
            
            // Method declaration
            public String getGreeting(String name) {
                return "Hello, " + name + "!";
            }
        %>
        <p>Global counter: <%= ++globalCounter %></p>
        <p>Greeting: <%= getGreeting("World") %></p>
    </div>
    
    <div class="card">
        <h2>JSP Expressions</h2>
        <p>Current time: <%= new Date() %></p>
        <p>Random number: <%= Math.random() %></p>
        <p>Session ID: <%= session.getId() %></p>
    </div>
    
    <div class="card">
        <h2>Implicit Objects</h2>
        <p>Request method: <%= request.getMethod() %></p>
        <p>Request URI: <%= request.getRequestURI() %></p>
        <p>Server info: <%= application.getServerInfo() %></p>
    </div>
</body>
</html>
