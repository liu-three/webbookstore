package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class SendCookie extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        response.setContentType("text/html;charset=UTF-8");
        // 创建Cookie对象，设置键值对
        Cookie userCookie = new Cookie("user", "uid1234");
        // 设置Cookie有效期：7天（单位：秒），设置为0则立即删除
        userCookie.setMaxAge(60*60*24*7);
        // 设置Cookie生效路径为整个项目
        userCookie.setPath("/bookstore");
        // 将Cookie写入客户端响应
        response.addCookie(userCookie);

        PrintWriter out = response.getWriter();
        out.println("<html><title>写入Cookie</title>");
        out.println("<body><center><h2>Cookie已成功写入客户端浏览器</h2></center></body>");
        out.println("</html>");
        out.close();
    }
}