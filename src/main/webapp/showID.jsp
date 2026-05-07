<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录信息展示</title>
</head>
<body>
<%
    // 接收表单提交的参数
    String id = request.getParameter("id");
    String pwd = request.getParameter("pwd");
    out.println("用户名:"+id+"<br>");
    out.print("密码:"+pwd);
%>
<br><br>
<a href="index.jsp">返回首页</a>
</body>
</html>