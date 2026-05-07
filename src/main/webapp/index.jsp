<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- JDBC所需包导入 -->
<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.Statement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="java.sql.DriverManager" %>
<html>
<head>
    <!-- 实验要求的样式引用 -->
    <link href="css/bootstrap.min.css" rel="stylesheet"/>
    <link href="css/style.css" rel="stylesheet"/>
    <title>网上书店</title>
</head>
<!-- 实验要求：页面加载时初始化Ajax函数 -->
<body onload="initAJAX()">
<!-- 实验要求：头部布局 -->
<!-- 头部导航栏 - 修复重叠+本地图标 -->
<div class="header">
    <div class="container">
        <div class="row">
            <div class="col-md-4">
                <h1><a href="${pageContext.request.contextPath}/index.jsp"> 欢迎来到<strong>我的</strong>书店</a><span class="red">.</span></h1>
            </div>
            <div class="col-md-8 links">
                <%-- 登录状态判断 + 本地图标 --%>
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

<!-- 实验要求：登录模态窗口 -->
<div class="modal fade" id="myModal">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
            </div>
            <div class="modal-body"></div>
            <div class="modal-footer"></div>
        </div>
    </div>
</div>

<div class="container">
    <!-- 实验要求：下方左右分栏布局 -->
    <div class="row">
        <!-- 左侧：书籍分类菜单（MySQL版JDBC查询） -->
        <div class="col-md-3">
            <ul class="nav nav-list">
                <li class="nav-header">书籍类型</li>
                <%
                    // ===================== MySQL版JDBC连接代码 =====================
                    Connection conn = null;
                    Statement stat = null;
                    ResultSet rs = null;
                    try {
                        // 1. 加载MySQL驱动
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        // 2. 【重要】修改为你的MySQL地址、端口、用户名、密码
                        String url = "jdbc:mysql://localhost:3306/bookstore?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
                        String username = "root"; // 你的MySQL用户名
                        String password = "NewPassword123!"; // 你的MySQL密码
                        // 3. 获取连接
                        conn = DriverManager.getConnection(url, username, password);
                        // 4. 创建Statement对象
                        stat = conn.createStatement();
                        // 5. 执行查询SQL
                        String sql = "select id,name,description from category";
                        rs = stat.executeQuery(sql);
                        // 6. 遍历结果集，输出分类列表
                        while(rs.next()) {
                %>
                <!-- 实验要求：修改为Ajax点击事件 -->
                <li>
                    <a href="javascript:showBook('<%=rs.getString("id")%>')"><%=rs.getString("name")%></a>
                </li>
                <%
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        out.println("<li style='color:red;'>数据库连接失败：" + e.getMessage() + "</li>");
                    } finally {
                        // 7. 关闭资源（重要，避免资源泄漏）
                        try {
                            if (rs != null) rs.close();
                            if (stat != null) stat.close();
                            if (conn != null) conn.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                %>
            </ul>
        </div>

        <!-- 右侧：书籍信息展示区域（Ajax局部刷新） -->
        <div class="col-md-9" id="book">
            <h3>请点击左侧书籍分类，查看对应书籍</h3>
        </div>
    </div>
</div>

<!-- 实验要求：JS引用 -->
<script src="js/jquery.min.js"></script>
<script src="js/bootstrap.min.js"></script>
<script src="js/commons.js"></script>

<!-- 实验要求：Ajax查询书籍函数 -->
<script language="JavaScript">
    // 全局Ajax对象
    var xmlHttp;

    // 页面加载初始化Ajax对象
    function initAJAX() {
        if (window.XMLHttpRequest) {
            xmlHttp = new XMLHttpRequest();
        } else if (window.ActiveXObject) {
            xmlHttp = new ActiveXObject("Microsoft.XMLHTTP");
        }
    }

    // 点击分类，Ajax查询对应书籍
    function showBook(categoryID) {
        xmlHttp.onreadystatechange = function() {
            if (xmlHttp.readyState == 4) {
                if(xmlHttp.status == 200) {
                    var data = xmlHttp.responseText;
                    document.getElementById("book").innerHTML = data;
                }
            }
        }
        // 发送GET请求到getBook.jsp，传递分类ID
        xmlHttp.open("GET", "getBook.jsp?id="+categoryID, true);
        xmlHttp.send();
    }
</script>
</body>
</html>