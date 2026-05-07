package com.demo.vo;

/**
 * 书籍实体类，封装书籍数据
 */
public class Book {
    private int id;
    private String name;
    private String author;
    private double price;
    private String image;
    private String description;
    private String category_id;

    // 空参构造器
    public Book() {}

    // 全参构造器
    public Book(int id, String name, String author, double price, String image, String description, String category_id) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.price = price;
        this.image = image;
        this.description = description;
        this.category_id = category_id;
    }

    // Getter和Setter方法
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
    public String getCategory_id() { return category_id; }
    public void setCategory_id(String category_id) { this.category_id = category_id; }
}