package com.supermarket.models;

import java.util.Date;

public class ThucPham extends SanPham {
    private Date expirationDate;
    private double weight;
    
    public ThucPham(int id, String name, double price, int quantity, 
                      String category, Date expirationDate, double weight) {
        super(id, name, price, quantity, category);
        this.expirationDate = expirationDate;
        this.weight = weight;
    }
    
    // Getter và Setter methods
    public Date getExpirationDate() { return expirationDate; }
    public void setExpirationDate(Date expirationDate) { this.expirationDate = expirationDate; }
    
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    
    @Override
    public void displayInfo() {
        System.out.println("Food Product - " + toString() + 
                         ", Expiration: " + expirationDate + 
                         ", Weight: " + weight + "kg");
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Expiration: " + expirationDate + ", Weight: " + weight + "kg";
    }
}


