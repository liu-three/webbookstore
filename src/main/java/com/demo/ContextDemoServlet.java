package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ContextDemoServlet extends HttpServlet {
    String email = null;
    String telephone = null;
    ServletContext context = null;

    @Override
    public void init() {
        // 获取ServletContext对象（应用全局环境对象）
        context = getServletContext();
        // 获取全局上下文初始化参数
        email = context.getInitParameter("context_email");
        telephone = context.getInitParameter("context_telephone");
        // 将信息写入Tomcat日志文件
        context.log("=== 应用上下文参数 ===");
        context.log("Email地址：" + email);
        context.log("联系电话：" + telephone);
    }

    @Override
    public void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h3>ServletContext全局参数</h3>");
        out.println("Email地址："+email+"<br>");
        out.println("联系电话："+telephone+"<br>");
        out.println("<hr>");
        out.println("参数已写入Tomcat日志文件，可在Tomcat/logs目录下查看");
        out.println("</body></html>");
        out.close();
    }
}