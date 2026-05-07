package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.Date;

public class ShowSession extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置响应编码，解决中文乱码
        response.setContentType("text/html;charset=UTF-8");
        // 获取当前会话，无则新建
        HttpSession session = request.getSession();

        String heading;
        Integer accessCount = (Integer) session.getAttribute("accessCount");

        // 首次访问初始化，重复访问计数累加
        if (accessCount == null) {
            accessCount = 0;
            heading = "Welcome, Newcomer（新用户欢迎）";
        } else {
            heading = "Welcome Back（欢迎回来）";
            accessCount = accessCount + 1;
        }
        // 将访问次数存入Session域
        session.setAttribute("accessCount", accessCount);

        PrintWriter out = response.getWriter();
        out.println("<html><head>");
        out.println("<title>Session会话跟踪示例</title></head>");
        out.println("<body><center>");
        out.println("<h1>"+heading+"</h1>");
        out.println("<h2>您的会话信息</h2>");
        out.println("<table border='1'>");
        out.println("<tr bgcolor=\"#ffad00\"><th>信息类型</th><th>对应值</th></tr>");
        out.println("<tr><td>会话ID</td><td>"+session.getId()+"</td></tr>");
        out.println("<tr><td>会话创建时间</td><td>"+new Date(session.getCreationTime())+"</td></tr>");
        out.println("<tr><td>最后访问时间</td><td>"+new Date(session.getLastAccessedTime())+"</td></tr>");
        out.println("<tr><td>页面访问次数</td><td>"+accessCount+"</td></tr>");
        out.println("</table></center></body></html>");

        out.println("<hr>");
        out.println("<h3>URL重写演示（禁用Cookie时也能跟踪会话）</h3>");
        // 使用 response.encodeURL() 对链接进行重写
        // 如果浏览器禁用了Cookie，会自动在URL后拼接 ;jsessionid=xxx
        String rewrittenUrl = response.encodeURL("/bookstore/showSession");
        out.println("<p><a href='"+rewrittenUrl+"'>点击这里刷新页面（带URL重写）</a></p>");
        out.println("<p>重写后的URL："+rewrittenUrl+"</p>");
        // ---------------------------

        out.println("</center></body></html>");
        out.close();
    }
}