package com.supermarket.services;

import com.supermarket.interfaces.IQuanLy;
import com.supermarket.models.SanPham;
import java.util.ArrayList;
import java.util.List;

public class KhoHang implements IQuanLy<SanPham> {
    private List<SanPham> products;
    
    public KhoHang() {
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
    
    public List<SanPham> getLowStockProducts(int threshold) {
        List<SanPham> lowStockProducts = new ArrayList<>();
        for (SanPham product : products) {
            if (product.getQuantity() < threshold) {
                lowStockProducts.add(product);
            }
        }
        return lowStockProducts;
    }
    
    public List<SanPham> getProductsByCategory(String category) {
        List<SanPham> categoryProducts = new ArrayList<>();
        for (SanPham product : products) {
            if (product.getCategory().equalsIgnoreCase(category)) {
                categoryProducts.add(product);
            }
        }
        return categoryProducts;
    }
    
    public void displayAllProducts() {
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


