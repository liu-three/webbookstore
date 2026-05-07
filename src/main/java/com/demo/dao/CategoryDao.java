package com.demo.dao;

import com.demo.vo.Category;
import java.util.List;

/**
 * 分类DAO接口，定义分类数据访问的方法
 */
public interface CategoryDao {
    // 查询所有分类
    public List<Category> findAll();
    // 添加分类
    public void add(Category category);
    // 删除分类
    public void delete(Category category);
}