<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.text.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>JSP Expressions</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { background: white; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .code { background: #f4f4f4; padding: 10px; border-radius: 4px; font-family: monospace; }
    </style>
</head>
<body>
    <h1>JSP Expressions</h1>
    
    <div class="card">
        <h2>Basic Expressions</h2>
        <p>String literal: <%= "Hello World" %></p>
        <p>Integer: <%= 42 %></p>
        <p>Double: <%= 3.14159 %></p>
        <p>Boolean: <%= true %></p>
    </div>
    
    <div class="card">
        <h2>Method Calls</h2>
        <p>Current time: <%= new Date() %></p>
        <p>Formatted date: <%= new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) %></p>
        <p>Random number: <%= Math.random() %></p>
        <p>Math calculation: <%= Math.sqrt(16) %></p>
    </div>
    
    <div class="card">
        <h2>Object Properties</h2>
        <%
            // Create a simple object
            Map<String, Object> user = new HashMap<>();
            user.put("name", "John Doe");
            user.put("age", 30);
            user.put("email", "john@example.com");
            session.setAttribute("user", user);
        %>
        <p>User name: <%= ((Map<String, Object>)session.getAttribute("user")).get("name") %></p>
        <p>User age: <%= ((Map<String, Object>)session.getAttribute("user")).get("age") %></p>
        <p>User email: <%= ((Map<String, Object>)session.getAttribute("user")).get("email") %></p>
    </div>
    
    <div class="card">
        <h2>Array and Collection Access</h2>
        <%
            String[] fruits = {"Apple", "Banana", "Orange", "Grape"};
            List<String> colors = Arrays.asList("Red", "Green", "Blue", "Yellow");
            session.setAttribute("fruits", fruits);
            session.setAttribute("colors", colors);
        %>
        <p>First fruit: <%= ((String[])session.getAttribute("fruits"))[0] %></p>
        <p>Second color: %= ((List<String>)session.getAttribute("colors")).get(1) %></p>
        <p>Array length: %= ((String[])session.getAttribute("fruits")).length %></p>
        <p>List size: %= ((List<String>)session.getAttribute("colors")).size() %></p>
    </div>
    
    <div class="card">
        <h2>Conditional Expressions</h2>
        <%
            int score = 85;
            session.setAttribute("score", score);
        %>
        <p>Grade: <%= (Integer)session.getAttribute("score") >= 90 ? "A" : 
                      (Integer)session.getAttribute("score") >= 80 ? "B" : 
                      (Integer)session.getAttribute("score") >= 70 ? "C" : "F" %></p>
        <p>Pass/Fail: <%= (Integer)session.getAttribute("score") >= 60 ? "Pass" : "Fail" %></p>
    </div>
    
    <div class="card">
        <h2>Expression Language (EL)</h2>
        <p>Using EL: ${sessionScope.user.name}</p>
        <p>EL with method: ${fn:toUpperCase(sessionScope.user.name)}</p>
        <p>EL arithmetic: ${2 + 3 * 4}</p>
        <p>EL conditional: ${score >= 90 ? 'Excellent' : 'Good'}</p>
    </div>
</body>
</html>
