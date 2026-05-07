package com.demo;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

/**
 * 实验五：隐藏表单域实现会话跟踪
 */
public class HiddenFormServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置编码，解决中文乱码
        response.setContentType("text/html;charset=UTF-8");
        // 获取当前会话
        HttpSession session = request.getSession();
        // 从会话中读取访问次数，首次访问初始化
        Integer accessCount = (Integer) session.getAttribute("hiddenAccessCount");
        if (accessCount == null) {
            accessCount = 0;
        }

        PrintWriter out = response.getWriter();
        out.println("<html><head>");
        out.println("<title>隐藏表单域会话跟踪</title>");
        out.println("</head>");
        out.println("<body><center>");
        out.println("<h2>隐藏表单域会话跟踪演示</h2>");
        out.println("<hr>");

        // 表单：POST方式提交到自身Servlet
        out.println("<form method='post' action='/bookstore/hiddenForm'>");
        // ===================== 核心：隐藏表单域 =====================
        // type="hidden" 表示用户在页面上看不到，但提交表单时会自动携带数据
        out.println("<input type='hidden' name='sessionId' value='"+session.getId()+"'>");
        out.println("<input type='hidden' name='accessCount' value='"+accessCount+"'>");
        // ============================================================
        out.println("<p>当前会话ID："+session.getId()+"</p>");
        out.println("<p>当前访问次数："+accessCount+"</p>");
        out.println("<br>");
        out.println("<input type='submit' value='点击提交（通过隐藏域传递会话数据）'>");
        out.println("</form>");

        out.println("</center></body></html>");
        out.close();
    }

    // 处理表单提交，读取隐藏域数据
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        // 1. 读取隐藏表单域提交的会话数据
        String hiddenSessionId = request.getParameter("sessionId");
        Integer hiddenAccessCount = Integer.valueOf(request.getParameter("accessCount"));

        // 2. 获取当前服务端会话，验证会话一致性
        HttpSession session = request.getSession();
        String currentSessionId = session.getId();

        // 3. 更新访问次数，存入会话域
        hiddenAccessCount = hiddenAccessCount + 1;
        session.setAttribute("hiddenAccessCount", hiddenAccessCount);

        // 4. 输出结果页面
        PrintWriter out = response.getWriter();
        out.println("<html><head>");
        out.println("<title>隐藏表单域提交结果</title>");
        out.println("</head>");
        out.println("<body><center>");
        out.println("<h2>隐藏表单域数据提交结果</h2>");
        out.println("<hr>");
        out.println("<p>从隐藏域获取的会话ID："+hiddenSessionId+"</p>");
        out.println("<p>当前服务端会话ID："+currentSessionId+"</p>");
        out.println("<p>更新后的访问次数："+hiddenAccessCount+"</p>");
        out.println("<hr>");
        out.println("<a href='/bookstore/hiddenForm'>返回重新提交</a>");
        out.println("</center></body></html>");
        out.close();
    }
}