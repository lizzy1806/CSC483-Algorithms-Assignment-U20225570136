package com.csc483.assignment1.search;

public class Product {
    public int productId;
    public String productName;
    public String category;
    public double price;
    public int stockQuantity;

    public Product(int id, String name, String category, double price, int stock) {
        this.productId = id;
        this.productName = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stock;
    }
}
