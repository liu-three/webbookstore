package com.demo.service;

import com.demo.dao.CategoryDao;
import com.demo.dao.impl.CategoryDaoImpl;
import com.demo.vo.Category;
import java.util.List;

public class CategoryService {
    private CategoryDao categoryDao = new CategoryDaoImpl();

    public List<Category> findAll() {
        return categoryDao.findAll();
    }
}
