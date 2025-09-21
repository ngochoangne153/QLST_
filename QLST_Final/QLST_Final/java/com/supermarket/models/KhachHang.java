package com.supermarket.models;

import java.util.Date;

public class KhachHang {
    private int id;
    private String name;
    private String phone;
    private String email;
    private String address;
    private Date registrationDate;
    private int loyaltyPoints;
    
    public KhachHang(int id, String name, String phone, String email, String address, Date registrationDate) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.registrationDate = registrationDate;
        this.loyaltyPoints = 0;
    }
    
    // Getter và Setter methods
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public Date getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(Date registrationDate) { this.registrationDate = registrationDate; }
    
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
    
    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
    }
    
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Phone: " + phone + 
               ", Email: " + email + ", Address: " + address + 
               ", Registration Date: " + registrationDate + ", Loyalty Points: " + loyaltyPoints;
    }
}


