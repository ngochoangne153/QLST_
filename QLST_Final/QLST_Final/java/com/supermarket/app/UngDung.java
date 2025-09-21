package com.supermarket.app;

import com.supermarket.services.QuanLySieuThi;
import com.supermarket.models.*;
import java.util.*;

public class UngDung {
    private static QuanLySieuThi manager;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        manager = new QuanLySieuThi();
        scanner = new Scanner(System.in);
        
        System.out.println("=== HE THONG QUAN LY SIEU THI ===");
        
        // Load initial data
        manager.loadInitialData();
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Chon chuc nang: ");
            
            switch (choice) {
                case 1:
                    productManagement();
                    break;
                case 2:
                    employeeManagement();
                    break;
                case 3:
                    customerManagement();
                    break;
                case 4:
                    orderManagement();
                    break;
                case 5:
                    reportGeneration();
                    break;
                case 6:
                    dataImportExport();
                    break;
                case 7:
                    manager.displayDashboard();
                    break;
                case 8:
                    running = false;
                    System.out.println("Thoat chuong trinh. Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Thu lai.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n=== MENU CHINH ===");
        System.out.println("1. Quan ly san pham");
        System.out.println("2. Quan ly nhan vien");
        System.out.println("3. Quan ly khach hang");
        System.out.println("4. Quan ly don hang");
        System.out.println("5. Bao cao & Thong ke");
        System.out.println("6. Nhap/Xuat du lieu");
        System.out.println("7. Xem tong quan");
        System.out.println("8. Thoat");
    }
    
    private static void productManagement() {
        System.out.println("\n=== QUAN LY SAN PHAM ===");
        System.out.println("1. Them san pham");
        System.out.println("2. Cap nhat san pham");
        System.out.println("3. Xoa san pham");
        System.out.println("4. Xem tat ca san pham");
        System.out.println("5. Xem san pham theo ID");
        System.out.println("6. Quay lai");
        
        int choice = getIntInput("Chon chuc nang: ");
        
        switch (choice) {
            case 1:
                addProduct();
                break;
            case 2:
                updateProduct();
                break;
            case 3:
                deleteProduct();
                break;
            case 4:
                viewAllProducts();
                break;
            case 5:
                viewProductById();
                break;
            case 6:
                return;
            default:
                    System.out.println("Lua chon khong hop le.");
        }
    }
    
    private static void addProduct() {
        System.out.println("\n--- Them san pham moi ---");
        
        int id = getIntInput("Nhap ID: ");
        String name = getStringInput("Nhap ten: ");
        double price = getDoubleInput("Nhap gia: ");
        int quantity = getIntInput("Nhap so luong: ");
        String category = getStringInput("Nhap danh muc: ");
        
        System.out.println("Chon loai san pham:");
        System.out.println("1. Thuc pham");
        System.out.println("2. Dien tu");
        System.out.println("3. Chung");
        
        int typeChoice = getIntInput("Chon: ");
        
        SanPham product;
        if (typeChoice == 1) {
            System.out.println("Da chon thuc pham.");
            product = new ThucPham(id, name, price, quantity, category, new Date(), 0.0);
        } else if (typeChoice == 2) {
            System.out.println("Da chon dien tu.");
            product = new DienTu(id, name, price, quantity, category, 12, "Unknown", "N/A");
        } else {
            product = new SanPham(id, name, price, quantity, category) {
                @Override
                public void displayInfo() {
                    System.out.println(toString());
                }
            };
        }
        
        manager.add(product);
        System.out.println("Da them san pham.");
    }
    
    private static void updateProduct() {
        System.out.println("\n--- Cap nhat san pham ---");
        int id = getIntInput("Nhap ID can cap nhat: ");
        SanPham old = manager.getById(id);
        if (old == null) {
            System.out.println("Khong tim thay san pham.");
            return;
        }
        String name = getStringInput("Ten moi (de trong bo qua): ");
        double price = getDoubleInput("Gia moi (nhap 0 de giu nguyen): ");
        int quantity = getIntInput("So luong moi (nhap -1 de giu nguyen): ");
        String category = getStringInput("Danh muc moi (de trong bo qua): ");
        if (!name.isEmpty()) old.setName(name);
        if (price > 0) old.setPrice(price);
        if (quantity >= 0) old.setQuantity(quantity);
        if (!category.isEmpty()) old.setCategory(category);
        manager.update(id, old);
        System.out.println("Da cap nhat.");
    }

    private static void deleteProduct() {
        System.out.println("\n--- Xoa san pham ---");
        int id = getIntInput("Nhap ID can xoa: ");
        manager.delete(id);
    }

    private static void viewProductById() {
        System.out.println("\n--- Xem san pham theo ID ---");
        int id = getIntInput("Nhap ID: ");
        SanPham p = manager.getById(id);
        if (p == null) System.out.println("Khong tim thay.");
        else p.displayInfo();
    }

    private static void customerManagement() {
        System.out.println("\n=== QUAN LY KHACH HANG (demo) ===");
        System.out.println("Chua trien khai chi tiet.");
    }

    private static void orderManagement() {
        System.out.println("\n=== QUAN LY DON HANG ===");
        System.out.println("1. Ban hang (tao don)");
        System.out.println("2. In hoa don theo ID");
        System.out.println("3. Quay lai");
        int ch = getIntInput("Chon: ");
        if (ch == 1) createOrderFlow();
        else if (ch == 2) printInvoiceById();
    }

    private static void createOrderFlow() {
        System.out.println("\n--- Tao don ban hang ---");
        int orderId = manager.generateNextOrderId();
        System.out.println("ID don hang moi: " + String.format("%07d", orderId));
        String phone = getStringInput("So dien thoai khach hang (dang ky tich diem): ");
        String nameIfNew = getStringInput("Ten khach hang (neu moi): ");
        KhachHang cus = manager.findOrCreateCustomerByPhone(phone, nameIfNew);
        int customerId = cus.getId();
        int employeeId = getIntInput("Nhap ID nhan vien: ");
        List<ChiTietDonHang> details = new ArrayList<>();
        double total = 0.0;
        while (true) {
            int productId = getIntInput("ID san pham (0 de ket thuc): ");
            if (productId == 0) break;
            SanPham p = manager.getById(productId);
            if (p == null) {
                System.out.println("Khong tim thay san pham.");
                continue;
            }
            int qty = getIntInput("So luong: ");
            double price = p.getPrice();
            double discount = 0.0;
            ChiTietDonHang d = new ChiTietDonHang(details.size()+1, orderId, productId, qty, price, discount);
            details.add(d);
            total += d.getSubtotal();
        }
        double voucher = getDoubleInput("Voucher giam % (0 neu khong): ");
        double loyalPercent = manager.calculateLoyaltyPercent(cus);
        DonHang order = new DonHang(orderId, customerId, employeeId, new Date(), total, "Completed");
        order.setVoucherPercent(voucher);
        order.setLoyaltyPercent(loyalPercent);
        manager.placeOrder(order, details);
        manager.printInvoice(order);
        // Sau khi thanh toan, tang diem tich luy len 1 (toi da 20% se duoc han che khi tinh)
        cus.setLoyaltyPoints(Math.min(20, cus.getLoyaltyPoints() + 1));
        manager.saveCustomer(cus);
        System.out.println("Diem tich luy hien tai: " + cus.getLoyaltyPoints() + "%");
    }

    private static void printInvoiceById() {
        int id = getIntInput("Nhap ID don hang: ");
        // Don don gian: tim trong danh sach don da luu o memory (khong co API rieng => de minh lam nhanh)
        System.out.println("Chuc nang in hoa don theo ID (" + id + ") chua ho tro. Vui long in ngay sau khi tao don.");
    }

    private static void reportGeneration() {
        System.out.println("\n=== BAO CAO & THONG KE ===");
        Date end = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(end);
        c.add(Calendar.DAY_OF_MONTH, -30);
        Date start = c.getTime();
        manager.generateInventoryReport();
        manager.generateSalesReport(start, end);
    }

    private static void dataImportExport() {
        System.out.println("\n=== NHAP/XUAT DU LIEU ===");
        System.out.println("1. Xuat tat ca du lieu tu SQL ra JSON");
        System.out.println("2. Xuat thong tin khach hang ra JSON");
        System.out.println("3. Xuat hoa don ra JSON");
        System.out.println("4. Xuat khach hang hoi vien ra JSON");
        System.out.println("5. Xuat san pham ton kho ra JSON");
        System.out.println("6. Xuat JSON (tu memory)");
        System.out.println("7. Nhap JSON (tu memory)");
        System.out.println("8. Quay lai");
        
        int ch = getIntInput("Chon: ");
        
        switch (ch) {
            case 1:
                manager.exportDataFromSQLToJSON();
                break;
            case 2:
                manager.exportCustomersToJSON();
                break;
            case 3:
                manager.exportInvoicesToJSON();
                break;
            case 4:
                manager.exportMemberCustomersToJSON();
                break;
            case 5:
                manager.exportInventoryToJSON();
                break;
            case 6:
                String prefix1 = getStringInput("Nhap ten tep (prefix): ");
                manager.exportToJSON(prefix1);
                break;
            case 7:
                String prefix2 = getStringInput("Nhap ten tep (prefix): ");
                manager.importFromJSON(prefix2);
                break;
            case 8:
                return;
            default:
                System.out.println("Khong hop le.");
        }
    }

    // Nhap hang
    private static void employeeManagement() {
        System.out.println("\n=== QUAN LY NHAN VIEN / NHAP HANG ===");
        System.out.println("1. Nhap hang tang ton kho");
        System.out.println("2. Quay lai");
        int ch = getIntInput("Chon: ");
        if (ch == 1) {
            int pid = getIntInput("ID san pham: ");
            int add = getIntInput("So luong nhap: ");
            manager.restockProduct(pid, add);
        }
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Nhap sai. Can so nguyen.");
            scanner.next();
            System.out.print(prompt);
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return input;
    }
    
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.println("Nhap sai. Can so thuc.");
            scanner.next();
            System.out.print(prompt);
        }
        double input = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        return input;
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    // Other utility methods for the CLI interface
    private static void viewAllProducts() {
        System.out.println("\n--- Tat ca san pham ---");
        List<SanPham> products = manager.getAll();
        if (products.isEmpty()) {
            System.out.println("Khong co san pham.");
        } else {
            for (SanPham product : products) {
                product.displayInfo();
            }
        }
    }
}
