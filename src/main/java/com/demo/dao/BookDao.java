package com.demo.dao;

import com.demo.vo.Book;
import java.util.List;

public interface BookDao {
    public List<Book> findAll();
    public List<Book> getBookByCategory(int category_id);
}
