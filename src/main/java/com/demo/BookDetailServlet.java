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
import java.sql.ResultSet;

@WebServlet("/bookDetail")
public class BookDetailServlet extends HttpServlet {
    // 【必须改成你的MySQL密码】
    private static final String URL = "jdbc:mysql://localhost:3306/bookstore?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "NewPassword123!";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String bookId = req.getParameter("id");
        if (bookId == null || bookId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        try {
            // 查询书籍，封装成Book对象
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            String sql = "select * from book where id=?";
            PreparedStatement pstat = conn.prepareStatement(sql);
            pstat.setString(1, bookId);
            ResultSet rs = pstat.executeQuery();

            Book book = null;
            if (rs.next()) {
                book = new Book(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("author"),
                        rs.getDouble("price"),
                        rs.getString("image"),
                        rs.getString("description")
                );
            }

            rs.close();
            pstat.close();
            conn.close();

            if (book == null) {
                resp.sendRedirect(req.getContextPath() + "/index.jsp");
                return;
            }

            // 把Book对象传到JSP
            req.setAttribute("book", book);
            req.getRequestDispatcher("/detail.jsp").forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
        }
    }
}