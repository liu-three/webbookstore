package com.demo;

import java.io.*;
import java.util.*;
import javax.servlet.*;

public class serverInfo extends GenericServlet {
    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {
        // 设置编码，解决中文乱码
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        // 获取ServletContext对象
        ServletContext sc = getServletContext();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>获取服务器端信息</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h2>服务器端信息：</h2>");
        out.println("<table width=\"500\" border=\"1\">");

        out.println("<tr>");
        out.println("<td width=\"175\">站点名</td>");
        out.println("<td width=\"325\">" + request.getServerName() + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>端口号</td>");
        out.println("<td>" + request.getServerPort() + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>服务器类型</td>");
        out.println("<td>" + sc.getServerInfo() + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>支持Servlet版本</td>");
        out.println("<td>"+sc.getMajorVersion()+"."+sc.getMinorVersion()+"</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>服务器属性</td>");
        out.println("<td>");
        // 获得服务器属性集合
        Enumeration attributes = sc.getAttributeNames();
        while (attributes.hasMoreElements()) {
            String name = (String)attributes.nextElement();
            out.println(name + "<br>");
        }
        out.println("</td>");
        out.println("</tr>");

        out.println("</table>");
        out.println("</body>");
        out.println("</html>");
        out.close();
    }
}