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
import java.util.HashMap;
import java.util.Map;

@WebServlet("/cartAdd")
public class CartAddServlet extends HttpServlet {
    // 【必须改成你的MySQL密码】
    private static final String URL = "jdbc:mysql://localhost:3306/bookstore?useSSL=false&serverTimezone=UTC&characterEncoding=utf8&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "NewPassword123!";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        // 1. 强制检查登录状态，未登录跳转到登录页
        HttpSession session = req.getSession();
        if (session.getAttribute("loginUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?msg=请先登录后再加入购物车！");
            return;
        }

        // 2. 接收书籍ID，非空判断
        String bookId = req.getParameter("id");
        if (bookId == null || bookId.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }

        try {
            // 3. 查询书籍信息，封装成Book对象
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

            // 4. 从Session获取购物车，不存在则新建
            Map<String, CartItem> cart = (Map<String, CartItem>) session.getAttribute("cart");
            if (cart == null) {
                cart = new HashMap<>();
                session.setAttribute("cart", cart);
            }

            // 5. 处理购物车逻辑
            if (cart.containsKey(bookId)) {
                // 已有商品，数量+1
                CartItem existItem = cart.get(bookId);
                existItem.setCount(existItem.getCount() + 1);
            } else {
                // 新商品，加入购物车
                CartItem item = new CartItem(
                        book.getId(),
                        book.getName(),
                        book.getAuthor(),
                        book.getPrice(),
                        book.getImage()
                );
                cart.put(bookId, item);
            }

            // 6. 成功加入，跳转到购物车页
            resp.sendRedirect(req.getContextPath() + "/cart.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            // 异常时回到首页，带错误提示
            resp.sendRedirect(req.getContextPath() + "/index.jsp?error=加入购物车失败，请重试");
        }
    }
}