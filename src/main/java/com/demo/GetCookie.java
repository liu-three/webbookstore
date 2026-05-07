package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class GetCookie extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        response.setContentType("text/html;charset=UTF-8");
        String cookieName = "user";
        String cookieValue = "未找到对应Cookie";

        // 从请求中获取所有Cookie
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(cookieName)) {
                    cookieValue = cookie.getValue();
                    break;
                }
            }
        }

        PrintWriter out = response.getWriter();
        out.println("<html><title>读取Cookie</title>");
        out.println("<body><center>");
        out.println("<h2>已从客户端浏览器读取Cookie</h2>");
        out.println("<p>Cookie名称："+cookieName+"</p>");
        out.println("<p>Cookie值："+cookieValue+"</p>");
        out.println("</center></body></html>");
        out.close();
    }
}