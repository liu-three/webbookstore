package com.demo;

// 购物车商品项
public class CartItem {
    private String bookId; // 书籍ID
    private String bookName; // 书名
    private String author; // 作者
    private double price; // 单价
    private int count = 1; // 数量
    private String image; // 封面图

    // 空参、全参构造器
    public CartItem() {}
    public CartItem(String bookId, String bookName, String author, double price, String image) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
        this.image = image;
    }

    // 计算小计
    public double getSubTotal() {
        return price * count;
    }

    // getter和setter
    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public String getBookName() { return bookName; }
    public void setBookName(String bookName) { this.bookName = bookName; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}