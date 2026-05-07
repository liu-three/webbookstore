package com.demo;

// 书籍实体类，封装书籍所有信息，解决ResultSet游标bug
public class Book {
    private String id;
    private String name;
    private String author;
    private double price;
    private String image;
    private String description;

    // 空参构造
    public Book() {}
    // 全参构造
    public Book(String id, String name, String author, double price, String image, String description) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.price = price;
        this.image = image;
        this.description = description;
    }

    // Getter & Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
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
}