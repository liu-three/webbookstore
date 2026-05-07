package com.demo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

// 登录处理Servlet，和你之前的Servlet写法完全一致
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    // 数据库连接信息（和index.jsp保持一致）
    private static final String URL = "jdbc:mysql://localhost:3306/bookstore?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "NewPassword123!"; // 改成你的MySQL密码

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1. 接收表单参数（EncodingFilter已经处理了中文乱码，和你之前的Filter打通）
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        try {
            // 2. JDBC查询用户，验证账号密码
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "select * from user where username=? and password=?";
            PreparedStatement pstat = conn.prepareStatement(sql);
            pstat.setString(1, username);
            pstat.setString(2, password);
            ResultSet rs = pstat.executeQuery();

            if (rs.next()) {
                // 3. 登录成功：把用户信息存入Session（和你之前的ShowSession实验打通）
                HttpSession session = req.getSession();
                session.setAttribute("loginUser", username); // 登录标记
                session.setAttribute("userId", rs.getInt("id")); // 用户ID

                // 4. 跳回首页
                resp.sendRedirect(req.getContextPath() + "/index.jsp");
            } else {
                // 登录失败：回到登录页，提示错误
                req.setAttribute("errorMsg", "用户名或密码错误！");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            }

            rs.close();
            pstat.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMsg", "系统错误：" + e.getMessage());
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}