package com.demo.vo;

public class Book {
    private int id;
    private String name;
    private String author;
    private double price;
    private String image;
    private String description;
    // 🔴 修复：必须是 int 类型，和数据库一致！
    private int category_id;

    public Book() {}

    // Getter和Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // 🔴 修复：返回 int
    public int getCategory_id() { return category_id; }
    // 🔴 修复：参数是 int
    public void setCategory_id(int category_id) { this.category_id = category_id; }
}