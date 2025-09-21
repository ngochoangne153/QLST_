package com.supermarket.models;

import java.util.Date;
import java.util.List;

public class DonHang {
    private int id;
    private int customerId;
    private int employeeId;
    private Date orderDate;
    private double totalAmount;
    private String status;
    private List<ChiTietDonHang> orderDetails;
    private double voucherPercent;
    private double loyaltyPercent;
    private double subtotalAmount;
    
    public DonHang(int id, int customerId, int employeeId, Date orderDate, double totalAmount, String status) {
        this.id = id;
        this.customerId = customerId;
        this.employeeId = employeeId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
    }
    
    // Getter và Setter methods
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public int getKhachHangId() { return customerId; }
    public void setKhachHangId(int customerId) { this.customerId = customerId; }
    
    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
    public int getNhanVienId() { return employeeId; }
    public void setNhanVienId(int employeeId) { this.employeeId = employeeId; }
    
    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }
    public Date getDonHangDate() { return orderDate; }
    public void setDonHangDate(Date orderDate) { this.orderDate = orderDate; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public List<ChiTietDonHang> getOrderDetails() { return orderDetails; }
    public void setOrderDetails(List<ChiTietDonHang> orderDetails) { this.orderDetails = orderDetails; }
    public List<ChiTietDonHang> getDonHangDetails() { return orderDetails; }
    public void setDonHangDetails(List<ChiTietDonHang> orderDetails) { this.orderDetails = orderDetails; }
    
    public double getVoucherPercent() { return voucherPercent; }
    public void setVoucherPercent(double voucherPercent) { this.voucherPercent = voucherPercent; }
    
    public double getLoyaltyPercent() { return loyaltyPercent; }
    public void setLoyaltyPercent(double loyaltyPercent) { this.loyaltyPercent = loyaltyPercent; }
    
    public double getSubtotalAmount() { return subtotalAmount; }
    public void setSubtotalAmount(double subtotalAmount) { this.subtotalAmount = subtotalAmount; }
    
    @Override
    public String toString() {
        return "ID: " + id + ", Customer ID: " + customerId + ", Employee ID: " + employeeId + 
               ", Order Date: " + orderDate + ", Total Amount: " + totalAmount + 
               ", Status: " + status;
    }
}


