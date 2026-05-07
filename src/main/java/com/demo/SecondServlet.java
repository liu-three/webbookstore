package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class SecondServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置响应编码
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 1. 从ServletContext中取出共享的Student对象
        ServletContext context = getServletContext();
        Student student = (Student) context.getAttribute("student");

        // 2. 输出学生信息到页面
        out.println("<html><body>");
        out.println("<h3>学生信息展示</h3>");
        out.println("<hr>");
        if (student != null) {
            out.println("学号：" + student.getSno() + "<br>");
            out.println("姓名：" + student.getName() + "<br>");
        } else {
            out.println("<p style='color:red'>未获取到学生信息</p>");
        }
        out.println("<hr>");
        // 超链接返回input.html页面
        out.println("<a href='input.html'>返回重新录入</a>");
        out.println("</body></html>");
        out.close();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}