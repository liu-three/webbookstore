package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ConfigDemoServlet extends HttpServlet {
    String servletName = null;
    ServletConfig config = null;
    String email = null;
    String telephone = null;

    // 初始化方法，获取ServletConfig对象和初始化参数
    @Override
    public void init() {
        config = getServletConfig();
        servletName = config.getServletName();
        // 获取web.xml中配置的Servlet初始化参数
        email = config.getInitParameter("email");
        telephone = config.getInitParameter("telephone");
    }

    // 处理请求，输出参数到页面
    @Override
    public void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置响应编码，解决中文乱码
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("Servlet名称："+servletName+"<br>");
        out.println("Email地址："+email+"<br>");
        out.println("电话："+telephone);
        out.println("</body></html>");
        out.close();
    }
}