package com.demo.vo;

/**
 * 分类实体类，封装分类数据
 */
public class Category {
    // 对应数据库表category的字段
    private int id;
    private String name;
    private String description;

    // 空参构造器
    public Category() {}

    // 全参构造器
    public Category(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    // Getter和Setter方法
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}