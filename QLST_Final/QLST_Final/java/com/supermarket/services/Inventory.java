package com.supermarket.services;

import com.supermarket.interfaces.IQuanLy;
import com.supermarket.models.SanPham;
import java.util.ArrayList;
import java.util.List;

public class Inventory implements IQuanLy<SanPham> {
    private List<SanPham> products;
    
    public Inventory() {
        this.products = new ArrayList<>();
    }
    
    @Override
    public void add(SanPham product) {
        products.add(product);
        System.out.println("Da them san pham: " + product.getName());
    }
    
    @Override
    public void update(int id, SanPham updatedSanPham) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.set(i, updatedSanPham);
                System.out.println("Da cap nhat san pham: " + updatedSanPham.getName());
                return;
            }
        }
        System.out.println("Khong tim thay san pham co ID " + id + ".");
    }
    
    @Override
    public void delete(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                SanPham removed = products.remove(i);
                System.out.println("Da xoa san pham: " + removed.getName());
                return;
            }
        }
        System.out.println("Khong tim thay san pham co ID " + id + ".");
    }
    
    @Override
    public SanPham getById(int id) {
        for (SanPham product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
    
    @Override
    public List<SanPham> getAll() {
        return new ArrayList<>(products);
    }
    
    public List<SanPham> getLowStockSanPhams(int threshold) {
        List<SanPham> lowStockSanPhams = new ArrayList<>();
        for (SanPham product : products) {
            if (product.getQuantity() < threshold) {
                lowStockSanPhams.add(product);
            }
        }
        return lowStockSanPhams;
    }
    
    public List<SanPham> getSanPhamsByCategory(String category) {
        List<SanPham> categorySanPhams = new ArrayList<>();
        for (SanPham product : products) {
            if (product.getCategory().equalsIgnoreCase(category)) {
                categorySanPhams.add(product);
            }
        }
        return categorySanPhams;
    }
    
    public void displayAllSanPhams() {
        if (products.isEmpty()) {
            System.out.println("Khong co san pham nao trong kho.");
            return;
        }
        
        System.out.println("\n=== TAT CA SAN PHAM ===");
        for (SanPham product : products) {
            product.displayInfo();
        }
    }
}


