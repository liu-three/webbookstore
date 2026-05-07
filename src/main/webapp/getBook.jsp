<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.sql.Connection" %>
<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="java.sql.DriverManager" %>
<html>
<head>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="row">
    <%
        Connection conn = null;
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 【必须改成你的MySQL密码】
            String url = "jdbc:mysql://localhost:3306/bookstore?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
            String username = "root";
            String password = "NewPassword123!";
            conn = DriverManager.getConnection(url, username, password);
            String categoryID = request.getParameter("id");
            String sql = "select id,name,author,price,image,description from book where category_id = ?";
            pstat = conn.prepareStatement(sql);
            pstat.setString(1, categoryID);
            rs = pstat.executeQuery();

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                // 修复封面路径
                String imgSrc = rs.getString("image");
                if (imgSrc == null || imgSrc.isEmpty()) {
                    imgSrc = request.getContextPath() + "/images/book.jpg";
                }
    %>
    <div class="col-sm-6 col-md-3">
        <div class="thumbnail" style="height: 420px; overflow: hidden;">
            <!-- 修复封面加载 -->
            <img src="<%= imgSrc %>" alt="书籍封面" style="height: 180px; object-fit: cover;">
            <div class="caption">
                <h4 style="white-space: nowrap; overflow: hidden; text-overflow: ellipsis;"><%=rs.getString("name")%></h4>
                <p>作者：<%=rs.getString("author")%></p>
                <p>价格：¥<%=rs.getString("price")%></p>
                <p style="height: 40px; overflow: hidden; text-overflow: ellipsis;"><%=rs.getString("description")%></p>
                <p>
                    <a href="${pageContext.request.contextPath}/cartAdd?id=<%=rs.getString("id")%>" class="btn btn-primary" role="button">加入购物车</a>
                    <a href="${pageContext.request.contextPath}/bookDetail?id=<%=rs.getString("id")%>" class="btn btn-default" role="button">查看详情</a>
                </p>
            </div>
        </div>
    </div>
    <%
            }
            if (!hasData) {
                out.println("<div class='col-md-12'><p class='text-center'>该分类下暂无书籍</p></div>");
            }
        } catch (Exception e) {
            out.println("<div class='col-md-12'><p class='text-center text-danger'>查询失败：" + e.getMessage() + "</p></div>");
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstat != null) pstat.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    %>
</div>
</body>
</html>