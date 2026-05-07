<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.demo.CartItem" %>
<html>
<head>
  <meta charset="UTF-8">
  <title>我的购物车 - 网上书店</title>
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
        <a href="${pageContext.request.contextPath}/cart.jsp" class="active">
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

<!-- 购物车内容 -->
<div class="container" style="margin-top: 30px; margin-bottom: 50px;">
  <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-default" style="margin-bottom: 20px;">← 继续购物</a>
  <h2 style="margin-bottom: 20px;">我的购物车</h2>
  <hr>

  <%
    Map<String, CartItem> cart = (Map<String, CartItem>) session.getAttribute("cart");
    double total = 0;
    if (cart == null || cart.isEmpty()) {
  %>
  <div class="alert alert-warning text-center" style="padding: 50px 0; font-size: 18px;">
    <img src="${pageContext.request.contextPath}/images/car.png" alt="购物车" style="width: 50px; height: 50px; margin-bottom: 15px;"><br>
    购物车是空的，快去首页选购心仪的书籍吧！
  </div>
  <% } else { %>
  <table class="table table-bordered table-hover">
    <thead>
    <tr>
      <th width="10%">封面</th>
      <th width="25%">书名</th>
      <th width="15%">作者</th>
      <th width="10%">单价</th>
      <th width="10%">数量</th>
      <th width="15%">小计</th>
      <th width="15%">操作</th>
    </tr>
    </thead>
    <tbody>
    <% for (CartItem item : cart.values()) {
      total += item.getSubTotal();
      // 修复封面路径：优先用书籍的封面，兜底用本地book.jpg
      String imgSrc = item.getImage();
      if (imgSrc == null || imgSrc.isEmpty()) {
        imgSrc = request.getContextPath() + "/images/book.jpg";
      }
    %>
    <tr>
      <td class="text-center">
        <!-- 修复核心报错：用request.getContextPath()，EL表达式兜底 -->
        <img src="<%= imgSrc %>"
             alt="封面" style="height: 80px; border-radius: 3px;">
      </td>
      <td><%= item.getBookName() %></td>
      <td><%= item.getAuthor() %></td>
      <td>¥ <%= item.getPrice() %></td>
      <td class="text-center"><%= item.getCount() %></td>
      <td style="color: #d9534f; font-weight: bold;">¥ <%= item.getSubTotal() %></td>
      <td class="text-center">
        <a href="${pageContext.request.contextPath}/cartRemove?id=<%= item.getBookId() %>" class="btn btn-danger btn-sm">删除商品</a>
      </td>
    </tr>
    <% } %>
    <tr>
      <td colspan="5" class="text-right" style="font-size: 20px; font-weight: bold;">订单总价：</td>
      <td style="color: #d9534f; font-size: 24px; font-weight: bold;">¥ <%= total %></td>
      <td class="text-center">
        <button class="btn btn-success btn-lg btn-block" onclick="submitOrder()">
          去结算
        </button>
      </td>
    </tr>
    </tbody>
  </table>
  <% } %>
</div>

<!-- 结算功能JS -->
<script>
  function submitOrder() {
    if(confirm("确认提交订单吗？")) {
      alert("订单提交成功！感谢您的购买！");
      window.location.href = "${pageContext.request.contextPath}/index.jsp";
    }
  }
</script>

<script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
<script src="${pageContext.request.contextPath}/js/bootstrap.min.js"></script>
</body>
</html>