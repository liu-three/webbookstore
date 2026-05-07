package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class FirstServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置请求编码，解决中文乱码
        request.setCharacterEncoding("UTF-8");
        // 1. 获取表单提交的学号和姓名
        String sno = request.getParameter("sno");
        String name = request.getParameter("name");

        // 2. 创建Student对象
        Student student = new Student(sno, name);

        // 3. 获取ServletContext对象，将Student对象存入全局共享域
        ServletContext context = getServletContext();
        context.setAttribute("student", student);

        // 4. 获取请求转发器，将请求转发到SecondServlet
        RequestDispatcher dispatcher = context.getRequestDispatcher("/secondServlet.do");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}