<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.demo.Book" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>书籍详情 - 网上书店</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet"/>
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet"/>
</head>
<body>
<!-- 导航栏 -->
<div class="header">
    <div class="container">
        <div class="row">
            <div class="col-md-4">
                <h1><a href="${pageContext.request.contextPath}/index.jsp"> 欢迎来到<strong>我的</strong>书店</a><span class="red">.</span></h1>
            </div>
            <div class="col-md-8 links">
                <% if (session.getAttribute("loginUser") != null) { %>
                <span>欢迎您，<%= session.getAttribute("loginUser") %></span>
                <a href="${pageContext.request.contextPath}/cart.jsp">
                    <img src="${pageContext.request.contextPath}/images/car.png" alt="购物车" style="width: 20px; height: 20px; vertical-align: middle; margin-right: 5px;">
                    我的购物车
                </a>
                <a href="${pageContext.request.contextPath}/logout">
                    <img src="${pageContext.request.contextPath}/images/logout.png" alt="退出" style="width: 20px; height: 20px; vertical-align: middle; margin-right: 5px;">
                    退出登录
                </a>
                <% } else { %>
                <a href="${pageContext.request.contextPath}/login.jsp">
                    <img src="${pageContext.request.contextPath}/images/login.png" alt="登录" style="width: 20px; height: 20px; vertical-align: middle; margin-right: 5px;">
                    登录
                </a>
                <a href="${pageContext.request.contextPath}/register.jsp">
                    <img src="${pageContext.request.contextPath}/images/register.png" alt="注册" style="width: 20px; height: 20px; vertical-align: middle; margin-right: 5px;">
                    注册
                </a>
                <% } %>
            </div>
        </div>
    </div>
</div>

<!-- 详情内容 -->
<div class="container" style="margin-top: 30px; margin-bottom: 50px;">
    <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-default" style="margin-bottom: 20px;">← 返回首页继续购物</a>
    <hr>

    <%
        Book book = (Book) request.getAttribute("book");
        // 修复封面路径
        String imgSrc = "";
        if (book != null) {
            imgSrc = book.getImage();
            if (imgSrc == null || imgSrc.isEmpty()) {
                imgSrc = request.getContextPath() + "/images/book.jpg";
            }
        }
    %>

    <% if (book != null) { %>
    <div class="row">
        <!-- 书籍封面 -->
        <div class="col-md-4">
            <img src="<%= imgSrc %>"
                 alt="<%= book.getName() %>"
                 class="img-responsive img-thumbnail"
                 style="max-height: 450px; margin: 0 auto;">
        </div>
        <!-- 书籍信息 -->
        <div class="col-md-8">
            <h2 style="margin-bottom: 20px;"><%= book.getName() %></h2>
            <p style="font-size: 16px; margin-bottom: 10px;"><strong>作者：</strong><%= book.getAuthor() %></p>
            <p style="font-size: 24px; color: #d9534f; font-weight: bold; margin: 20px 0;">¥ <%= book.getPrice() %></p>
            <hr>
            <h4>内容简介</h4>
            <p style="font-size: 16px; line-height: 1.8; text-indent: 2em; margin-top: 15px;">
                <%= book.getDescription() %>
            </p>
            <hr style="margin: 30px 0;">
            <div class="btn-group">
                <a href="${pageContext.request.contextPath}/cartAdd?id=<%= book.getId() %>" class="btn btn-primary btn-lg">
                    <img src="${pageContext.request.contextPath}/images/car.png" alt="购物车" style="width: 20px; height: 20px; vertical-align: middle; margin-right: 5px;">
                    加入购物车
                </a>
                <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-default btn-lg">继续浏览</a>
            </div>
        </div>
    </div>
    <% } else { %>
    <div class="alert alert-danger text-center">
        <h3>书籍不存在！</h3>
        <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-primary">返回首页</a>
    </div>
    <% } %>
</div>

<script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
<script src="${pageContext.request.contextPath}/js/bootstrap.min.js"></script>
</body>
</html>