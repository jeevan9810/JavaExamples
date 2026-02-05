<%@ page language="java" contentType="text/html;charset=UTF-8" 
         import="java.util.*, java.text.*" 
         session="true" 
         buffer="8kb" 
         autoFlush="true" 
         isThreadSafe="true" 
         info="JSP Directives Demo" 
         errorPage="error.jsp" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<!DOCTYPE html>
<html>
<head>
    <title>JSP Directives</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .card { background: white; padding: 20px; border-radius: 8px; margin-bottom: 20px; }
        .code { background: #f4f4f4; padding: 10px; border-radius: 4px; font-family: monospace; }
    </style>
</head>
<body>
    <h1>JSP Directives</h1>
    
    <div class="card">
        <h2>Page Directive</h2>
        <p>This page uses the page directive with various attributes:</p>
        <div class="code">
            &lt;%@ page language="java" contentType="text/html;charset=UTF-8" %><br>
            &lt;%@ page import="java.util.*, java.text.*" %><br>
            &lt;%@ page session="true" %><br>
            &lt;%@ page buffer="8kb" %><br>
            &lt;%@ page autoFlush="true" %><br>
            &lt;%@ page isThreadSafe="true" %><br>
            &lt;%@ page info="JSP Directives Demo" %><br>
            &lt;%@ page errorPage="error.jsp" %>
        </div>
        <p>Page info: <%= getServletInfo() %></p>
        <p>Content type: <%= response.getContentType() %></p>
        <p>Buffer size: <%= response.getBufferSize() %></p>
    </div>
    
    <div class="card">
        <h2>Include Directive</h2>
        <p>The include directive includes another JSP page at translation time:</p>
        <div class="code">
            &lt;%@ include file="header.jsp" %><br>
            &lt;%@ include file="footer.jsp" %>
        </div>
        <p>Current page: <%= request.getServletPath() %></p>
        <p>Included content would appear here</p>
    </div>
    
    <div class="card">
        <h2>Taglib Directive</h2>
        <p>This page uses JSTL tag libraries:</p>
        <div class="code">
            &lt;%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %><br>
            &lt;%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %><br>
            &lt;%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
        </div>
        
        <h3>Core Tags (c:)</h3>
        <c:set var="message" value="Hello from JSTL!" />
        <p>Message: <c:out value="${message}" /></p>
        
        <c:if test="${not empty message}">
            <p>Message is not empty!</p>
        </c:if>
        
        <h3>Format Tags (fmt:)</h3>
        <fmt:formatDate value="<%= new Date() %>" pattern="yyyy-MM-dd HH:mm:ss" var="formattedDate" />
        <p>Formatted date: <c:out value="${formattedDate}" /></p>
        
        <fmt:formatNumber value="1234.567" pattern="#,##0.00" var="formattedNumber" />
        <p>Formatted number: <c:out value="${formattedNumber}" /></p>
        
        <h3>Function Tags (fn:)</h3>
        <c:set var="text" value="Hello World" />
        <p>Upper case: ${fn:toUpperCase(text)}</p>
        <p>Length: ${fn:length(text)}</p>
        <p>Contains 'World': ${fn:contains(text, 'World')}</p>
    </div>
    
    <div class="card">
        <h2>Custom Tag Libraries</h2>
        <p>You can create custom tag libraries:</p>
        <div class="code">
            &lt;%@ taglib uri="/WEB-INF/tags/mytags" prefix="my" %><br>
            &lt;my:customTag attribute="value" />
        </div>
    </div>
    
    <div class="card">
        <h2>Directive Attributes</h2>
        <table>
            <tr><th>Attribute</th><th>Value</th><th>Description</th></tr>
            <tr><td>language</td><td><%= pageContext.getOut().getClass().getName() %></td><td>Scripting language</td></tr>
            <tr><td>contentType</td><td><%= response.getContentType() %></td><td>Response content type</td></tr>
            <tr><td>session</td><td><%= session != null ? "true" : "false" %></td><td>Session enabled</td></tr>
            <tr><td>buffer</td><td><%= response.getBufferSize() %> bytes</td><td>Buffer size</td></tr>
            <tr><td>autoFlush</td><td>true</td><td>Auto flush enabled</td></tr>
            <tr><td>isThreadSafe</td><td>true</td><td>Thread safe</td></tr>
            <tr><td>info</td><td><%= getServletInfo() %></td><td>Servlet info</td></tr>
        </table>
    </div>
</body>
</html>
