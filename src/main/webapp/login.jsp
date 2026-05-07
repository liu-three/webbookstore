<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户登录</title>
    <link href="css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="container" style="width: 400px; margin-top: 100px;">
    <h2 class="text-center">用户登录</h2>
    <!-- 错误提示 -->
    <% if (request.getAttribute("errorMsg") != null) { %>
    <div class="alert alert-danger"><%= request.getAttribute("errorMsg") %></div>
    <% } %>
    <% if (request.getParameter("msg") != null) { %>
    <div class="alert alert-success"><%= request.getParameter("msg") %></div>
    <% } %>

    <!-- 登录表单，提交到LoginServlet -->
    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="form-group">
            <label>用户名</label>
            <input type="text" name="username" class="form-control" required>
        </div>
        <div class="form-group">
            <label>密码</label>
            <input type="password" name="password" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary btn-block">登录</button>
        <p class="text-center" style="margin-top: 10px;">
            没有账号？<a href="${pageContext.request.contextPath}/register.jsp">立即注册</a>
        </p>
    </form>
</div>
</body>
</html>