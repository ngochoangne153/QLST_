package com.supermarket.models;

import java.util.Date;

public class NhanVien {
    private int id;
    private String name;
    private String position;
    private double salary;
    private Date hireDate;
    private String phone;
    private String email;
    
    public NhanVien(int id, String name, String position, double salary, Date hireDate, String phone, String email) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
        this.phone = phone;
        this.email = email;
    }
    
    // Getter và Setter methods
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    
    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Position: " + position + 
               ", Salary: " + salary + ", Hire Date: " + hireDate + 
               ", Phone: " + phone + ", Email: " + email;
    }
}


