package com.demo.controller; // 必须是这个包名！

import com.demo.service.BookService;
import com.demo.vo.Book;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet; // 必须导入这个注解！
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

// 🔴 必须是这个路径！前面有斜杠，ID是大写！
@WebServlet("/getBookByCategoryID")
public class BookController extends HttpServlet { // 必须继承HttpServlet！

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        String idStr = request.getParameter("id");
        if(idStr == null || idStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        int categoryId = Integer.parseInt(idStr);

        BookService bookService = new BookService();
        // 🔴 你的Service方法名是getBookByCategoryID，不是getBookByCategory！
        List<Book> bookList = bookService.getBookByCategoryID(categoryId);

        ObjectMapper mapper = new ObjectMapper();
        String jsonStr = mapper.writeValueAsString(bookList);

        PrintWriter out = response.getWriter();
        out.write(jsonStr);
        out.flush();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}