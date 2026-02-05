<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, java.util.concurrent.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>JSP Actions</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { background: white; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .code { background: #f4f4f4; padding: 10px; border-radius: 4px; font-family: monospace; }
    </style>
</head>
<body>
    <h1>JSP Actions</h1>
    
    <div class="card">
        <h2>Standard Actions</h2>
        <p>JSP provides several standard actions:</p>
        
        <h3>jsp:useBean</h3>
        <jsp:useBean id="user" class="com.javaexamples.jsp.User" scope="session" />
        <jsp:setProperty name="user" property="name" value="John Doe" />
        <jsp:setProperty name="user" property="email" value="john@example.com" />
        <p>User name: <jsp:getProperty name="user" property="name" /></p>
        <p>User email: <jsp:getProperty name="user" property="email" /></p>
        
        <h3>jsp:include</h3>
        <jsp:include page="included.jsp" flush="true" />
        
        <h3>jsp:forward</h3>
        <p>Forward to another page (commented out to avoid actual forward):</p>
        <div class="code">
            &lt;jsp:forward page="target.jsp" /&gt;
        </div>
        
        <h3>jsp:param</h3>
        <jsp:include page="param.jsp" flush="true">
            <jsp:param name="message" value="Hello from param!" />
            <jsp:param name="timestamp" value="<%= System.currentTimeMillis() %>" />
        </jsp:include>
    </div>
    
    <div class="card">
        <h2>JSTL Actions</h2>
        
        <h3>c:set and c:out</h3>
        <c:set var="message" value="Hello from JSTL!" scope="request" />
        <c:set var="counter" value="${1 + 2 + 3}" scope="request" />
        <p>Message: <c:out value="${message}" /></p>
        <p>Counter: <c:out value="${counter}" /></p>
        
        <h3>c:if</h3>
        <c:set var="score" value="85" />
        <c:if test="${score >= 90}">
            <p>Excellent score!</p>
        </c:if>
        <c:if test="${score >= 80 and score < 90}">
            <p>Good score!</p>
        </c:if>
        
        <h3>c:choose, c:when, c:otherwise</h3>
        <c:choose>
            <c:when test="${score >= 90}">
                <p>Grade: A</p>
            </c:when>
            <c:when test="${score >= 80}">
                <p>Grade: B</p>
            </c:when>
            <c:when test="${score >= 70}">
                <p>Grade: C</p>
            </c:when>
            <c:otherwise>
                <p>Grade: F</p>
            </c:otherwise>
        </c:choose>
        
        <h3>c:forEach</h3>
        <c:set var="fruits" value="<%= Arrays.asList('Apple', 'Banana', 'Orange', 'Grape') %>" />
        <ul>
            <c:forEach var="fruit" items="${fruits}" varStatus="status">
                <li>${status.index + 1}. ${fruit}</li>
            </c:forEach>
        </ul>
        
        <h3>c:forTokens</h3>
        <c:forTokens items="red,green,blue,yellow" delims="," var="color">
            <p style="color: ${color}">This text is ${color}</p>
        </c:forTokens>
        
        <h3>c:remove</h3>
        <c:set var="temp" value="This will be removed" />
        <p>Before remove: <c:out value="${temp}" /></p>
        <c:remove var="temp" />
        <p>After remove: <c:out value="${temp}" default="Variable removed" /></p>
    </div>
    
    <div class="card">
        <h2>Custom Actions</h2>
        <p>You can create custom JSP actions:</p>
        <div class="code">
            &lt;my:customTag attribute="value"&gt;<br>
            &nbsp;&nbsp;Body content<br>
            &lt;/my:customTag&gt;
        </div>
    </div>
    
    <div class="card">
        <h2>Action Examples in Practice</h2>
        
        <h3>Form Processing</h3>
        <form method="post" action="actions.jsp">
            <input type="text" name="username" placeholder="Username" />
            <input type="email" name="email" placeholder="Email" />
            <button type="submit">Submit</button>
        </form>
        
        <%
            String username = request.getParameter("username");
            String email = request.getParameter("email");
            
            if (username != null && email != null) {
                session.setAttribute("username", username);
                session.setAttribute("email", email);
        %>
        <p>Form submitted successfully!</p>
        <p>Username: <%= username %></p>
        <p>Email: <%= email %></p>
        <%
            }
        %>
    </div>
</body>
</html>
