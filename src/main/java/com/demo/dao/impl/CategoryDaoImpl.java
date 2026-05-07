package com.demo.dao.impl;

import com.demo.dao.CategoryDao;
import com.demo.dao.JDBCUtil;
import com.demo.vo.Category;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * 分类DAO接口的实现类
 */
public class CategoryDaoImpl implements CategoryDao {

    @Override
    public List<Category> findAll() {
        Connection connection = null;
        Statement stat = null;
        ResultSet rs = null;
        List<Category> categoryList = new ArrayList<>();

        try {
            // 获取数据库连接
            connection = JDBCUtil.getConnection();
            // 创建Statement对象
            stat = connection.createStatement();
            // 执行查询SQL
            String sql = "select id,name,description from category";
            rs = stat.executeQuery(sql);

            // 遍历结果集，封装为Category对象
            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
                category.setDescription(rs.getString("description"));
                categoryList.add(category);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 关闭数据库连接
            JDBCUtil.closeConnection(connection);
        }

        return categoryList;
    }

    @Override
    public void add(Category category) {
        // 实现添加分类的方法（本次实验未用到）
    }

    @Override
    public void delete(Category category) {
        // 实现删除分类的方法（本次实验未用到）
    }
}