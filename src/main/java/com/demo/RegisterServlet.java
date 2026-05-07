package com.demo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    // 【必须改成你的MySQL密码】
    private static final String URL = "jdbc:mysql://localhost:3306/bookstore?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "NewPassword123!";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置响应编码
        resp.setContentType("text/html;charset=UTF-8");
        req.setCharacterEncoding("UTF-8");

        // 接收注册参数
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");

        try {
            // 加载驱动+连接数据库
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "insert into user (username,password,email,phone) values (?,?,?,?)";
            PreparedStatement pstat = conn.prepareStatement(sql);
            pstat.setString(1, username);
            pstat.setString(2, password);
            pstat.setString(3, email);
            pstat.setString(4, phone);

            int row = pstat.executeUpdate();
            if (row > 0) {
                // 注册成功：跳转到登录页，带成功提示
                resp.sendRedirect(req.getContextPath() + "/login.jsp?msg=注册成功！请输入账号密码登录");
            } else {
                // 注册失败：回到注册页，带错误提示
                req.setAttribute("errorMsg", "注册失败，请重试！");
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
            }

            pstat.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            // 用户名重复等异常，回到注册页提示
            req.setAttribute("errorMsg", "用户名已存在！请换一个用户名");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }
    }
}