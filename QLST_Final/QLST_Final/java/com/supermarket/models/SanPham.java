package com.supermarket.models;

import java.util.Date;

public abstract class SanPham {
    protected int id;
    protected String name;
    protected double price;
    protected int quantity;
    protected String category;
    protected Date createdAt;
    
    public SanPham(int id, String name, double price, int quantity, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.createdAt = new Date();
    }
    
    // Getter và Setter methods
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    
    public abstract void displayInfo();
    
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Price: " + price + 
               ", Quantity: " + quantity + ", Category: " + category;
    }
}


