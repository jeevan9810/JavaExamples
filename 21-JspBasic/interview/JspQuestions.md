# JSP Interview Questions

## Basic Questions

### 1. What is JSP?
JSP (JavaServer Pages) is a technology that helps developers create dynamic web pages using Java. Key features:
- **Server-side technology**: Runs on web server
- **HTML-like syntax**: Embeds Java code in HTML
- **Automatic compilation**: JSPs are compiled into servlets
- **Session management**: Built-in session support
- **Tag libraries**: Custom tags for reusable functionality

### 2. What is the difference between JSP and Servlet?
**JSP**:
- HTML-centric with embedded Java
- Easier for web designers
- Automatic compilation to servlet
- Built-in objects (request, response, session, etc.)

**Servlet**:
- Java-centric with HTML generation
- Better for complex logic
- Manual HTML generation
- More control over response

### 3. What are the JSP lifecycle phases?
1. **Translation**: JSP to Java servlet
2. **Compilation**: Servlet to bytecode
3. **Loading**: Class loading
4. **Instantiation**: Servlet instance creation
5. **Initialization**: jspInit() method
6. **Service**: _jspService() method for each request
7. **Destruction**: jspDestroy() method

### 4. What are JSP implicit objects?
**request**: HttpServletRequest
**response**: HttpServletResponse
**session**: HttpSession
**application**: ServletContext
**out**: JspWriter
**config**: ServletConfig
**pageContext**: PageContext
**page**: Object (this)
**exception**: Throwable (in error pages only)

### 5. What is the difference between scriptlet, declaration, and expression?
**Scriptlet**: `<% Java code %>` - Executed during service method
**Declaration**: `<%! Java code %>` - Becomes class member
**Expression**: `<%= expression %>` - Output to response

## Intermediate Questions

### 6. What are JSP directives?
**page**: `<%@ page ... %>` - Page-wide settings
**include**: `<%@ include file="..." %>` - Include another JSP
**taglib**: `<%@ taglib uri="..." prefix="..." %>` - Import tag library

### 7. What is the difference between include directive and include action?
**include directive**: `<%@ include file="..." %>`
- Static include at translation time
- Content becomes part of the JSP
- Better performance

**include action**: `<jsp:include page="..." />`
- Dynamic include at request time
- Separate request/response
- More flexible

### 8. What are JSP actions?
**jsp:useBean**: Create or use JavaBean
**jsp:setProperty**: Set bean property
**jsp:getProperty**: Get bean property
**jsp:include**: Include another resource
**jsp:forward**: Forward to another resource
**jsp:param**: Pass parameters

### 9. What is the difference between forward and sendRedirect?
**forward**: `<jsp:forward>`
- Server-side redirect
- Same request/response objects
- URL doesn't change

**sendRedirect**: `response.sendRedirect()`
- Client-side redirect
- New request/response objects
- URL changes

### 10. What are JSP custom tags?
Custom tags are user-defined tags that encapsulate reusable functionality:
- **Tag handlers**: Java classes implementing tag behavior
- **TLD files**: Tag Library Descriptor files
- **Tag libraries**: Collections of custom tags

## Advanced Questions

### 11. What is JSTL?
JSTL (JSP Standard Tag Library) provides standard tags for common tasks:
- **Core tags**: c:if, c:forEach, c:set
- **Formatting tags**: fmt:formatDate, fmt:formatNumber
- **SQL tags**: sql:query, sql:update
- **XML tags**: x:parse, x:transform
- **Function tags**: fn:length, fn:toUpperCase

### 12. What is Expression Language (EL)?
EL provides a simpler syntax for accessing data:
- **Syntax**: `${expression}`
- **Operators**: Arithmetic, logical, relational
- **Implicit objects**: param, header, cookie, etc.
- **Method calls**: Limited to simple methods

### 13. What are the different scopes in JSP?
**page**: Current page only
**request**: Current request
**session**: User session
**application**: Entire application

### 14. What is the difference between pageContext and other scopes?
**pageContext**: Provides access to all other scopes and implicit objects
- **Methods**: findAttribute(), getAttribute(), setAttribute()
- **Scope access**: Can access page, request, session, application
- **Implicit objects**: Access to all JSP implicit objects

### 15. How do you handle exceptions in JSP?
**errorPage directive**: `<%@ page errorPage="error.jsp" %>`
**isErrorPage directive**: `<%@ page isErrorPage="true" %>`
**try-catch blocks**: In scriptlets
**JSTL c:catch**: `<c:catch var="exception">`

## Practical Questions

### 16. How do you implement MVC pattern with JSP?
```java
// Model (JavaBean)
public class User {
    private int id;
    private String name;
    private String email;
    
    // Getters and setters
}

// Controller (Servlet)
@WebServlet("/users")
public class UserController extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        List<User> users = userService.getAllUsers();
        request.setAttribute("users", users);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/users.jsp");
        dispatcher.forward(request, response);
    }
}

// View (JSP)
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<body>
    <h1>Users</h1>
    <table>
        <c:forEach var="user" items="${users}">
            <tr>
                <td>${user.id}</td>
                <td>${user.name}</td>
                <td>${user.email}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
```

### 17. How do you handle file uploads in JSP?
```jsp
<!-- upload.jsp -->
<form method="post" action="upload" enctype="multipart/form-data">
    <input type="file" name="file" />
    <input type="submit" value="Upload" />
</form>

<!-- UploadServlet.java -->
@WebServlet("/upload")
@MultipartConfig
public class UploadServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        Part filePart = request.getPart("file");
        String fileName = filePart.getSubmittedFileName();
        
        String uploadPath = getServletContext().getRealPath("/uploads");
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        
        try (InputStream input = filePart.getInputStream();
             FileOutputStream output = new FileOutputStream(uploadPath + File.separator + fileName)) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }
        }
        
        response.sendRedirect("success.jsp");
    }
}
```

### 18. How do you implement session management in JSP?
```jsp
<!-- login.jsp -->
<form method="post" action="login">
    <input type="text" name="username" />
    <input type="password" name="password" />
    <input type="submit" value="Login" />
</form>

<!-- LoginServlet.java -->
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        if (authenticate(username, password)) {
            HttpSession session = request.getSession();
            session.setAttribute("username", username);
            session.setAttribute("loginTime", new Date());
            
            response.sendRedirect("dashboard.jsp");
        } else {
            response.sendRedirect("login.jsp?error=1");
        }
    }
}

<!-- dashboard.jsp -->
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
Welcome, <%= username %>!
```

### 19. How do you create custom JSP tags?
```java
// HelloTag.java
public class HelloTag extends SimpleTagSupport {
    private String name;
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void doTag() throws JspException, IOException {
        JspWriter out = getJspContext().getOut();
        out.println("Hello, " + name + "!");
    }
}

// hello.tld
<?xml version="1.0" encoding="UTF-8"?>
<taglib>
    <tlib-version>1.0</tlib-version>
    <jsp-version>2.0</jsp-version>
    <short-name>hello</short-name>
    <uri>http://example.com/tags</uri>
    <tag>
        <name>hello</name>
        <tag-class>com.example.HelloTag</tag-class>
        <body-content>empty</body-content>
        <attribute>
            <name>name</name>
            <required>true</required>
            <rtexprvalue>true</rtexprvalue>
        </attribute>
    </tag>
</taglib>

<!-- Usage in JSP -->
<%@ taglib uri="http://example.com/tags" prefix="hello" %>
<hello:hello name="World" />
```

### 20. How do you implement database connectivity in JSP?
```jsp
<!-- database.jsp -->
<%@ page import="java.sql.*, javax.sql.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>

<sql:setDataSource var="dataSource" 
                   driver="org.h2.Driver"
                   url="jdbc:h2:mem:testdb"
                   user="sa"
                   password="" />

<sql:query var="users" dataSource="${dataSource}">
    SELECT * FROM users
</sql:query>

<table>
    <c:forEach var="user" items="${users.rows}">
        <tr>
            <td>${user.id}</td>
            <td>${user.name}</td>
            <td>${user.email}</td>
        </tr>
    </c:forEach>
</table>
```

### 21. How do you implement pagination in JSP?
```jsp
<!-- users.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:set var="page" value="${param.page}" />
<c:set var="pageSize" value="10" />
<c:set var="totalUsers" value="${userService.getUserCount()}" />
<c:set var="totalPages" value="${(totalUsers + pageSize - 1) / pageSize}" />
<c:set var="offset" value="${(page - 1) * pageSize}" />

<c:set var="users" value="${userService.getUsers(offset, pageSize)}" />

<table>
    <c:forEach var="user" items="${users}">
        <tr>
            <td>${user.id}</td>
            <td>${user.name}</td>
            <td>${user.email}</td>
        </tr>
    </c:forEach>
</table>

<div class="pagination">
    <c:forEach begin="1" end="${totalPages}" var="i">
        <a href="users.jsp?page=${i}">${i}</a>
    </c:forEach>
</div>
```

### 22. How do you implement AJAX with JSP?
```jsp
<!-- ajax.jsp -->
<script>
function loadUsers() {
    fetch('users.jsp')
        .then(response => response.text())
        .then(html => {
            document.getElementById('userList').innerHTML = html;
        });
}

function addUser() {
    const formData = new FormData(document.getElementById('userForm'));
    
    fetch('addUser.jsp', {
        method: 'POST',
        body: formData
    })
    .then(response => response.json())
    .then(data => {
        if (data.success) {
            loadUsers();
            document.getElementById('userForm').reset();
        }
    });
}
</script>

<div id="userList"></div>
<form id="userForm">
    <input type="text" name="name" />
    <input type="email" name="email" />
    <button type="button" onclick="addUser()">Add User</button>
</form>
```

### 23. How do you implement internationalization in JSP?
```jsp
<!-- messages_en.properties -->
welcome.message=Welcome
user.name=User Name
user.email=Email Address

<!-- messages_fr.properties -->
welcome.message=Bienvenue
user.name=Nom d'utilisateur
user.email=Adresse e-mail

<!-- i18n.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<fmt:setBundle basename="messages" var="bundle" />
<fmt:setLocale value="${param.locale}" />

<h1><fmt:message key="welcome.message" bundle="${bundle}" /></h1>

<form>
    <label><fmt:message key="user.name" bundle="${bundle}" />:</label>
    <input type="text" name="name" />
    
    <label><fmt:message key="user.email" bundle="${bundle}" />:</label>
    <input type="email" name="email" />
</form>
```

### 24. How do you implement caching in JSP?
```jsp
<!-- cached.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    // Simple cache implementation
    Map<String, Object> cache = (Map<String, Object>) application.getAttribute("cache");
    if (cache == null) {
        cache = new ConcurrentHashMap<>();
        application.setAttribute("cache", cache);
    }
    
    String cacheKey = "userList";
    List<User> users = (List<User>) cache.get(cacheKey);
    
    if (users == null) {
        users = userService.getAllUsers();
        cache.put(cacheKey, users);
    }
%>

<c:set var="users" value="<%= users %>" />

<table>
    <c:forEach var="user" items="${users}">
        <tr>
            <td>${user.id}</td>
            <td>${user.name}</td>
            <td>${user.email}</td>
        </tr>
    </c:forEach>
</table>
```

### 25. How do you implement security in JSP?
```jsp
<!-- security.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    // Check authentication
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    // Check authorization
    String userRole = (String) session.getAttribute("userRole");
    if (!"admin".equals(userRole) && request.getRequestURI().contains("/admin/")) {
        response.sendError(HttpServletResponse.SC_FORBIDDEN);
        return;
    }
%>

<!-- Output encoding -->
<c:out value="${userInput}" escapeXml="true" />

<!-- CSRF protection -->
<form method="post">
    <input type="hidden" name="csrfToken" value="${session.csrfToken}" />
    <!-- Form fields -->
</form>
```

## Performance Questions

### 26. How do you optimize JSP performance?
**Precompilation**: Precompile JSPs at deployment
**Caching**: Implement application-level caching
**Connection pooling**: Use database connection pools
**Minimize scriptlets**: Use JSTL and EL instead
**Optimize database queries**: Use efficient queries
**Use appropriate scopes**: Choose correct scope for attributes
**Enable compression**: Compress responses

### 27. What are JSP best practices?
**Separate concerns**: Use MVC pattern
**Use JSTL**: Avoid scriptlets
**Validate input**: Validate all user input
**Handle exceptions**: Proper error handling
**Use connection pooling**: For database access
**Optimize session usage**: Minimize session data
**Use appropriate scopes**: Choose correct scope

### 28. How do you debug JSP applications?
**Logging**: Use proper logging frameworks
**Error pages**: Create custom error pages
**Debug mode**: Enable JSP debugging
**Browser tools**: Use browser developer tools
**Server logs**: Check application server logs
**Breakpoints**: Use IDE debugging features

### 29. What are the differences between JSP 2.0 and JSP 2.1?
**JSP 2.0**:
- Expression Language improvements
- Tag file support
- Simple tag handlers
- Better error handling

**JSP 2.1**:
- Unified Expression Language
- Better integration with JSF
- Improved tag library support
- Enhanced configuration

### 30. How do you implement RESTful services with JSP?
```jsp
<!-- rest.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    // Handle different HTTP methods
    String method = request.getMethod();
    
    if ("GET".equals(method)) {
        // Return JSON data
        response.setContentType("application/json");
        List<User> users = userService.getAllUsers();
        
        // Convert to JSON
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            json.append("{\"id\":").append(user.getId())
                .append(",\"name\":\"").append(user.getName()).append("\"")
                .append(",\"email\":\"").append(user.getEmail()).append("\"}");
            if (i < users.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        
        out.print(json.toString());
    } else if ("POST".equals(method)) {
        // Create new user
        User user = parseUserFromRequest(request);
        User created = userService.createUser(user);
        
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_CREATED);
        
        String json = "{\"id\":" + created.getId() + 
                     ",\"name\":\"" + created.getName() + "\"" +
                     ",\"email\":\"" + created.getEmail() + "\"}";
        out.print(json);
    }
%>
```

## Real-World Scenarios

### 31. How would you implement a complete e-commerce application with JSP?
```jsp
<!-- index.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:set var="categories" value="${categoryService.getAllCategories()}" />
<c:set var="featuredProducts" value="${productService.getFeaturedProducts()}" />

<header>
    <nav>
        <c:forEach var="category" items="${categories}">
            <a href="products.jsp?category=${category.id}">${category.name}</a>
        </c:forEach>
    </nav>
</header>

<main>
    <section class="featured">
        <h2>Featured Products</h2>
        <div class="products">
            <c:forEach var="product" items="${featuredProducts}">
                <div class="product">
                    <img src="${product.imageUrl}" alt="${product.name}" />
                    <h3>${product.name}</h3>
                    <p>${product.description}</p>
                    <p class="price">$${product.price}</p>
                    <button onclick="addToCart(${product.id})">Add to Cart</button>
                </div>
            </c:forEach>
        </div>
    </section>
</main>

<!-- cart.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:set var="cart" value="${cartService.getCart(session.id)}" />

<h1>Shopping Cart</h1>

<c:choose>
    <c:when test="${empty cart.items}">
        <p>Your cart is empty</p>
    </c:when>
    <c:otherwise>
        <table>
            <thead>
                <tr>
                    <th>Product</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Total</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${cart.items}">
                    <tr>
                        <td>${item.product.name}</td>
                        <td>$${item.product.price}</td>
                        <td>${item.quantity}</td>
                        <td>$${item.product.price * item.quantity}</td>
                    </tr>
                </c:forEach>
            </tbody>
            <tfoot>
                <tr>
                    <td colspan="3">Total:</td>
                    <td>$${cart.total}</td>
                </tr>
            </tfoot>
        </table>
        
        <button onclick="checkout()">Checkout</button>
    </c:otherwise>
</c:choose>
```

### 32. How would you implement a real-time chat application with JSP?
```jsp
<!-- chat.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="chat-container">
    <div class="messages" id="messages">
        <c:forEach var="message" items="${chatService.getMessages()}">
            <div class="message">
                <strong>${message.username}:</strong> ${message.content}
                <small>${message.timestamp}</small>
            </div>
        </c:forEach>
    </div>
    
    <div class="input-area">
        <input type="text" id="messageInput" placeholder="Type a message..." />
        <button onclick="sendMessage()">Send</button>
    </div>
</div>

<script>
function sendMessage() {
    const message = document.getElementById('messageInput').value;
    
    fetch('chat.jsp', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: 'message=' + encodeURIComponent(message)
    })
    .then(response => response.text())
    .then(html => {
        document.getElementById('messages').innerHTML = html;
        document.getElementById('messageInput').value = '';
    });
}

// Auto-refresh messages
setInterval(function() {
    fetch('chat.jsp')
        .then(response => response.text())
        .then(html => {
            document.getElementById('messages').innerHTML = html;
        });
}, 5000);
</script>
```

### 33. How would you implement a file management system with JSP?
```jsp
<!-- filemanager.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:set var="files" value="${fileService.getFiles()}" />

<div class="file-manager">
    <div class="toolbar">
        <button onclick="showUploadDialog()">Upload File</button>
        <button onclick="createFolder()">New Folder</button>
        <button onclick="refresh()">Refresh</button>
    </div>
    
    <div class="file-list">
        <c:forEach var="file" items="${files}">
            <div class="file-item">
                <c:choose>
                    <c:when test="${file.directory}">
                        <span class="folder">📁 ${file.name}</span>
                    </c:when>
                    <c:otherwise>
                        <span class="file">📄 ${file.name}</span>
                    </c:otherwise>
                </c:choose>
                
                <span class="size">${file.size}</span>
                <span class="date">${file.lastModified}</span>
                
                <div class="actions">
                    <a href="download.jsp?file=${file.path}">Download</a>
                    <button onclick="deleteFile('${file.path}')">Delete</button>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<!-- upload.jsp -->
<%@ page import="java.io.*, javax.servlet.*" %>

<%
    Part filePart = request.getPart("file");
    String uploadPath = application.getRealPath("/uploads");
    
    if (filePart != null) {
        String fileName = filePart.getSubmittedFileName();
        String filePath = uploadPath + File.separator + fileName;
        
        try (InputStream input = filePart.getInputStream();
             FileOutputStream output = new FileOutputStream(filePath)) {
            
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
            }
        }
        
        response.sendRedirect("filemanager.jsp");
    }
%>
```

### 34. How would you implement a reporting system with JSP?
```jsp
<!-- reports.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<c:set var="reports" value="${reportService.getAvailableReports()}" />

<div class="reports">
    <h1>Reports</h1>
    
    <div class="report-filters">
        <form method="get">
            <label>Report Type:</label>
            <select name="reportType">
                <c:forEach var="report" items="${reports}">
                    <option value="${report.id}">${report.name}</option>
                </c:forEach>
            </select>
            
            <label>Start Date:</label>
            <input type="date" name="startDate" />
            
            <label>End Date:</label>
            <input type="date" name="endDate" />
            
            <button type="submit">Generate Report</button>
        </form>
    </div>
    
    <c:if test="${not empty param.reportType}">
        <c:set var="reportData" value="${reportService.generateReport(param)}" />
        
        <div class="report-content">
            <h2>${reportData.title}</h2>
            <p>Generated: ${reportData.generatedAt}</p>
            
            <table class="report-table">
                <thead>
                    <tr>
                        <c:forEach var="column" items="${reportData.columns}">
                            <th>${column}</th>
                        </c:forEach>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="row" items="${reportData.rows}">
                        <tr>
                            <c:forEach var="cell" items="${row}">
                                <td>${cell}</td>
                            </c:forEach>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            
            <div class="report-actions">
                <button onclick="exportReport('pdf')">Export PDF</button>
                <button onclick="exportReport('excel')">Export Excel</button>
                <button onclick="printReport()">Print</button>
            </div>
        </div>
    </c:if>
</div>
```

### 35. How would you implement a user management system with JSP?
```jsp
<!-- users.jsp -->
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:set var="users" value="${userService.getUsers()}" />

<div class="user-management">
    <h1>User Management</h1>
    
    <div class="actions">
        <button onclick="showAddUserDialog()">Add User</button>
        <button onclick="exportUsers()">Export</button>
        <button onclick="importUsers()">Import</button>
    </div>
    
    <div class="user-filters">
        <input type="text" id="searchInput" placeholder="Search users..." onkeyup="filterUsers()" />
        <select id="roleFilter" onchange="filterUsers()">
            <option value="">All Roles</option>
            <option value="admin">Admin</option>
            <option value="user">User</option>
            <option value="guest">Guest</option>
        </select>
    </div>
    
    <table class="users-table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Role</th>
                <th>Status</th>
                <th>Created</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="user" items="${users}">
                <tr class="user-row" data-role="${user.role}">
                    <td>${user.id}</td>
                    <td>${user.name}</td>
                    <td>${user.email}</td>
                    <td>
                        <span class="role ${user.role}">${user.role}</span>
                    </td>
                    <td>
                        <span class="status ${user.active ? 'active' : 'inactive'}">
                            ${user.active ? 'Active' : 'Inactive'}
                        </span>
                    </td>
                    <td>${user.createdAt}</td>
                    <td>
                        <button onclick="editUser(${user.id})">Edit</button>
                        <button onclick="deleteUser(${user.id})">Delete</button>
                        <button onclick="toggleStatus(${user.id})">
                            ${user.active ? 'Deactivate' : 'Activate'}
                        </button>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

<script>
function filterUsers() {
    const searchTerm = document.getElementById('searchInput').value.toLowerCase();
    const roleFilter = document.getElementById('roleFilter').value;
    const rows = document.querySelectorAll('.user-row');
    
    rows.forEach(row => {
        const name = row.cells[1].textContent.toLowerCase();
        const email = row.cells[2].textContent.toLowerCase();
        const role = row.dataset.role;
        
        const matchesSearch = name.includes(searchTerm) || email.includes(searchTerm);
        const matchesRole = !roleFilter || role === roleFilter;
        
        row.style.display = matchesSearch && matchesRole ? '' : 'none';
    });
}
</script>
```

## Summary

JSP is a powerful technology for building dynamic web applications in Java. Key areas to master:
- **JSP Syntax**: Scriptlets, expressions, declarations
- **Directives**: page, include, taglib
- **Actions**: jsp:useBean, jsp:include, jsp:forward
- **JSTL**: Core, formatting, SQL, XML tags
- **Expression Language**: ${expression} syntax
- **Custom Tags**: Creating reusable components
- **MVC Pattern**: Separating concerns effectively
- **Session Management**: User state tracking
- **Error Handling**: Exception management
- **Performance**: Optimization techniques

Understanding JSP is essential for:
- Building dynamic web applications
- Implementing MVC architecture
- Creating reusable components
- Managing user sessions
- Handling database operations
- Processing file uploads
- Implementing security measures
- Optimizing application performance

While modern frameworks like Spring Boot have largely replaced traditional JSP development, understanding JSP fundamentals remains valuable for maintaining legacy systems and understanding web application architecture.
