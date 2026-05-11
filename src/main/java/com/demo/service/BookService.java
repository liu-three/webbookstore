package com.demo.service;

import com.demo.dao.BookDao;
import com.demo.dao.impl.BookDaoImpl;
import com.demo.vo.Book;
import java.util.List;

public class BookService {
    private BookDao bookDao = new BookDaoImpl();

    public List<Book> findAll() {
        return bookDao.findAll();
    }

    public List<Book> getBookByCategoryID(int categoryId) {
        return bookDao.getBookByCategory(categoryId);
    }
}
