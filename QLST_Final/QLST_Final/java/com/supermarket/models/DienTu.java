package com.supermarket.models;

public class DienTu extends SanPham {
    private int warrantyMonths;
    private String brand;
    private String powerConsumption;
    
    public DienTu(int id, String name, double price, int quantity, 
                            String category, int warrantyMonths, String brand, String powerConsumption) {
        super(id, name, price, quantity, category);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
        this.powerConsumption = powerConsumption;
    }
    
    // Getter và Setter methods
    public int getWarrantyMonths() { return warrantyMonths; }
    public void setWarrantyMonths(int warrantyMonths) { this.warrantyMonths = warrantyMonths; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getPowerConsumption() { return powerConsumption; }
    public void setPowerConsumption(String powerConsumption) { this.powerConsumption = powerConsumption; }
    
    @Override
    public void displayInfo() {
        System.out.println("Electronic Product - " + toString() + 
                         ", Warranty: " + warrantyMonths + " months" +
                         ", Brand: " + brand + 
                         ", Power: " + powerConsumption);
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Warranty: " + warrantyMonths + " months, Brand: " + brand + 
               ", Power: " + powerConsumption;
    }
}


