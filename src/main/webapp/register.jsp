<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <meta charset="UTF-8">
  <title>用户注册</title>
  <link href="css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="container" style="width: 400px; margin-top: 100px;">
  <h2 class="text-center">用户注册</h2>
  <% if (request.getAttribute("errorMsg") != null) { %>
  <div class="alert alert-danger"><%= request.getAttribute("errorMsg") %></div>
  <% } %>

  <form action="${pageContext.request.contextPath}/register" method="post">
    <div class="form-group">
      <label>用户名</label>
      <input type="text" name="username" class="form-control" required>
    </div>
    <div class="form-group">
      <label>密码</label>
      <input type="password" name="password" class="form-control" required>
    </div>
    <div class="form-group">
      <label>邮箱</label>
      <input type="email" name="email" class="form-control">
    </div>
    <div class="form-group">
      <label>手机号</label>
      <input type="text" name="phone" class="form-control">
    </div>
    <button type="submit" class="btn btn-success btn-block">注册</button>
    <p class="text-center" style="margin-top: 10px;">
      已有账号？<a href="${pageContext.request.contextPath}/login.jsp">立即登录</a>
    </p>
  </form>
</div>
</body>
</html>