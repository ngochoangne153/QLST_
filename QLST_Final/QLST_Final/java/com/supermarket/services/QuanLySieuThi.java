package com.supermarket.services;

import com.supermarket.interfaces.*;
import com.supermarket.models.*;
import com.supermarket.utils.TienIchNgayThang;

import java.util.*;
import java.util.stream.Collectors;

public class QuanLySieuThi implements IQuanLy<SanPham>, IBaoCao, IThongKe, IXuatDuLieu, INhapDuLieu {
    private KhoHang inventory;
    private List<NhanVien> employees;
    private List<KhachHang> customers;
    private List<DonHang> orders;
    private XuLyCoSoDuLieu databaseHandler;
    private XuLyTepJSON jsonFileHandler;
    
    public QuanLySieuThi() {
        this.inventory = new KhoHang();
        this.employees = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.databaseHandler = new XuLyCoSoDuLieu();
        this.jsonFileHandler = new XuLyTepJSON();
    }
    
    // IManageable implementation
    @Override
    public void add(SanPham product) {
        inventory.add(product);
        databaseHandler.insertProduct(product);
    }
    
    @Override
    public void update(int id, SanPham product) {
        inventory.update(id, product);
        databaseHandler.updateProduct(id, product);
    }
    
    @Override
    public void delete(int id) {
        inventory.delete(id);
        databaseHandler.deleteProduct(id);
    }
    
    @Override
    public SanPham getById(int id) {
        return inventory.getById(id);
    }
    
    @Override
    public List<SanPham> getAll() {
        return inventory.getAll();
    }
    
    // Employee management
    public void addEmployee(NhanVien employee) {
        employees.add(employee);
        databaseHandler.insertEmployee(employee);
    }
    
    public NhanVien getEmployeeById(int id) {
        for (NhanVien employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
    
    // Customer management
    public void addCustomer(KhachHang customer) {
        customers.add(customer);
        databaseHandler.insertCustomer(customer);
    }
    
    public KhachHang getCustomerById(int id) {
        for (KhachHang customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    public KhachHang findOrCreateCustomerByPhone(String phone, String nameIfNew) {
        for (KhachHang c : customers) {
            if (c.getPhone() != null && c.getPhone().equals(phone)) return c;
        }
        KhachHang created = new KhachHang(generateCustomerId(), nameIfNew, phone, "", "", new Date());
        addCustomer(created);
        return created;
    }

    private int generateCustomerId() {
        int max = 0;
        for (KhachHang c : customers) if (c.getId() > max) max = c.getId();
        return max + 1;
    }

    public double calculateLoyaltyPercent(KhachHang customer) {
        if (customer == null) return 0.0;
        // Moi lan quay lai mua: +1% toi da 20%
        int points = customer.getLoyaltyPoints();
        double percent = Math.min(20.0, points); // 1 diem ~ 1%
        return percent;
    }
    
    // Order management
    public int generateNextOrderId() {
        // Lay ID tu DB de an toan khi chay nhieu may
        return databaseHandler.nextOrderId();
    }

    public void placeOrder(DonHang order, List<ChiTietDonHang> orderDetails) {
        orders.add(order);
        order.setOrderDetails(orderDetails);
        databaseHandler.insertOrder(order);
        
        for (ChiTietDonHang detail : orderDetails) {
            databaseHandler.insertOrderDetail(detail);
            
            // Update product quantity
            SanPham product = inventory.getById(detail.getProductId());
            if (product != null) {
                product.setQuantity(product.getQuantity() - detail.getQuantity());
                databaseHandler.updateProduct(product.getId(), product);
            }
        }
        
        // Diem tich luy se duoc cap nhat ben ngoai sau khi xuat hoa don
    }

    public void saveCustomer(KhachHang customer) {
        if (customer == null) return;
        databaseHandler.updateCustomer(customer.getId(), customer);
    }

    public void restockProduct(int productId, int addQuantity) {
        SanPham product = inventory.getById(productId);
        if (product == null) {
            System.out.println("Khong tim thay san pham co ID: " + productId);
            return;
        }
        product.setQuantity(product.getQuantity() + addQuantity);
        databaseHandler.updateProduct(product.getId(), product);
        System.out.println("Da nhap them " + addQuantity + " don vi cho san pham: " + product.getName());
    }

    public void printInvoice(DonHang order) {
        System.out.println("\n===== HOA DON BAN HANG =====");
        KhachHang customer = getCustomerById(order.getCustomerId());
        NhanVien emp = getEmployeeById(order.getEmployeeId());
        System.out.println("Ma hoa don: " + String.format("%07d", order.getId()));
        System.out.println("Ngay: " + order.getOrderDate());
        if (customer != null) System.out.println("Khach hang: " + customer.getName());
        if (emp != null) System.out.println("Nhan vien: " + emp.getName());
        System.out.println("----------------------------");
        double total = 0.0;
        if (order.getOrderDetails() != null) {
            for (ChiTietDonHang d : order.getOrderDetails()) {
                SanPham p = inventory.getById(d.getProductId());
                String ten = (p == null ? ("SP#" + d.getProductId()) : p.getName());
                double subtotal = d.getSubtotal();
                total += subtotal;
                System.out.println(ten + " x" + d.getQuantity() + " @" + d.getPrice() + " (-" + d.getDiscount() + ") = " + String.format("%.2f", subtotal));
            }
        }
        order.setSubtotalAmount(total);
        double voucherOff = order.getVoucherPercent() > 0 ? total * (order.getVoucherPercent() / 100.0) : 0.0;
        double afterVoucher = total - voucherOff;
        double loyalOff = order.getLoyaltyPercent() > 0 ? afterVoucher * (order.getLoyaltyPercent() / 100.0) : 0.0;
        double payable = afterVoucher - loyalOff;
        System.out.println("----------------------------");
        System.out.println("Tam tinh: " + String.format("%.2f", total));
        if (order.getVoucherPercent() > 0)
            System.out.println("Giam voucher (" + order.getVoucherPercent() + "%): -" + String.format("%.2f", voucherOff));
        if (order.getLoyaltyPercent() > 0)
            System.out.println("Giam tich diem (" + order.getLoyaltyPercent() + "%): -" + String.format("%.2f", loyalOff));
        order.setTotalAmount(payable);
        System.out.println("Tong thanh toan: " + String.format("%.2f", payable));
        System.out.println("Trang thai: " + order.getStatus());
        System.out.println("===== CAM ON QUY KHACH =====\n");
    }
    
    // IReportable implementation
    @Override
    public void generateSalesReport(Date startDate, Date endDate) {
        System.out.println("\n=== BAO CAO BAN HANG (" + startDate + " den " + endDate + ") ===");
        
        double totalRevenue = 0;
        int orderCount = 0;
        
        for (DonHang order : orders) {
            if (!order.getOrderDate().before(startDate) && !order.getOrderDate().after(endDate)) {
                totalRevenue += order.getTotalAmount();
                orderCount++;
                
                System.out.println("Order ID: " + order.getId() + 
                                 ", Date: " + order.getOrderDate() + 
                                 ", Amount: " + order.getTotalAmount());
            }
        }
        
        System.out.println("Tong so don hang: " + orderCount);
        System.out.println("Tong doanh thu: " + totalRevenue);
    }
    
    @Override
    public void generateInventoryReport() {
        System.out.println("\n=== BAO CAO TON KHO ===");
        inventory.displayAllProducts();
        
        List<SanPham> lowStockProducts = inventory.getLowStockProducts(10);
        if (!lowStockProducts.isEmpty()) {
            System.out.println("\n--- CANH BAO TON KHO THAP ---");
            for (SanPham product : lowStockProducts) {
                System.out.println("San pham: " + product.getName() + 
                                 ", Ton kho hien tai: " + product.getQuantity());
            }
        }
    }
    
    @Override
    public void generateEmployeeReport() {
        System.out.println("\n=== BAO CAO NHAN VIEN ===");
        for (NhanVien employee : employees) {
            System.out.println(employee.toString());
        }
    }
    
    @Override
    public void generateCustomerReport() {
        System.out.println("\n=== BAO CAO KHACH HANG ===");
        for (KhachHang customer : customers) {
            System.out.println(customer.toString());
        }
    }
    
    // IStatistical implementation
    @Override
    public double calculateTotalRevenue(Date startDate, Date endDate) {
        double total = 0;
        for (DonHang order : orders) {
            if (!order.getOrderDate().before(startDate) && !order.getOrderDate().after(endDate)) {
                total += order.getTotalAmount();
            }
        }
        return total;
    }
    
    @Override
    public Map<String, Double> getRevenueByCategory(Date startDate, Date endDate) {
        Map<String, Double> revenueByCategory = new HashMap<>();
        
        for (DonHang order : orders) {
            if (!order.getOrderDate().before(startDate) && !order.getOrderDate().after(endDate)) {
                for (ChiTietDonHang detail : order.getOrderDetails()) {
                    SanPham product = inventory.getById(detail.getProductId());
                    if (product != null) {
                        String category = product.getCategory();
                        double revenue = detail.getSubtotal();
                        revenueByCategory.put(category, revenueByCategory.getOrDefault(category, 0.0) + revenue);
                    }
                }
            }
        }
        
        return revenueByCategory;
    }
    
    @Override
    public Map<String, Integer> getTopSellingProducts(int limit) {
        Map<String, Integer> productSales = new HashMap<>();
        
        for (DonHang order : orders) {
            for (ChiTietDonHang detail : order.getOrderDetails()) {
                SanPham product = inventory.getById(detail.getProductId());
                if (product != null) {
                    String productName = product.getName();
                    productSales.put(productName, productSales.getOrDefault(productName, 0) + detail.getQuantity());
                }
            }
        }
        
        return productSales.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limit)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, 
                         (existing, duplicate) -> existing, LinkedHashMap::new));
    }
    
    @Override
    public Map<String, Double> getCustomerSpendingStats() {
        Map<String, Double> customerSpending = new HashMap<>();
        
        for (DonHang order : orders) {
            KhachHang customer = getCustomerById(order.getCustomerId());
            if (customer != null) {
                String customerName = customer.getName();
                customerSpending.put(customerName, 
                    customerSpending.getOrDefault(customerName, 0.0) + order.getTotalAmount());
            }
        }
        
        return customerSpending;
    }
    
    // IExportable implementation
    @Override
    public void exportToJSON(String filename) {
        jsonFileHandler.exportProductsToJSON(inventory.getAll(), filename + "_products.json");
        jsonFileHandler.exportEmployeesToJSON(employees, filename + "_employees.json");
        jsonFileHandler.exportCustomersToJSON(customers, filename + "_customers.json");
        jsonFileHandler.exportOrdersToJSON(orders, filename + "_orders.json");
        System.out.println("Da xuat du lieu ra cac file JSON voi tien to: " + filename);
    }
    
    @Override
    public void exportToCSV(String filename) {
        System.out.println("Chuc nang xuat CSV chua duoc trien khai.");
    }
    
    // IImportable implementation
    @Override
    public void importFromJSON(String filename) {
        List<SanPham> importedProducts = jsonFileHandler.importProductsFromJSON(filename + "_products.json");
        if (importedProducts != null && !importedProducts.isEmpty()) {
            for (SanPham product : importedProducts) {
                inventory.add(product);
            }
            System.out.println("Da nhap " + importedProducts.size() + " san pham tu JSON.");
        }
        System.out.println("Da nhap du lieu tu cac file JSON voi tien to: " + filename);
    }
    
    @Override
    public void importFromCSV(String filename) {
        System.out.println("Chuc nang nhap CSV chua duoc trien khai.");
    }
    
    // Additional utility methods
    public void loadInitialData() {
        this.employees = databaseHandler.selectAllEmployees();
        this.customers = databaseHandler.selectAllCustomers();
        this.orders = databaseHandler.selectAllOrders();
        
        for (DonHang order : orders) {
            List<ChiTietDonHang> details = databaseHandler.selectOrderDetailsByOrderId(order.getId());
            order.setOrderDetails(details);
        }
        
        // Chỉ hiển thị thông báo nếu có dữ liệu từ database
        if (!employees.isEmpty() || !customers.isEmpty() || !orders.isEmpty()) {
            System.out.println("✅ Da tai du lieu tu SQL Server.");
        } else {
            System.out.println("ℹ️  Chay o che do offline (khong ket noi database).");
        }
    }
    
    public void displayDashboard() {
        System.out.println("\n=== BANG DIEU KHIEN SIEU THI ===");
        System.out.println("Tong san pham: " + inventory.getAll().size());
        System.out.println("Tong nhan vien: " + employees.size());
        System.out.println("Tong khach hang: " + customers.size());
        System.out.println("Tong don hang: " + orders.size());
        
        Date today = new Date();
        Date weekAgo = TienIchNgayThang.addDays(today, -7);
        double weeklyRevenue = calculateTotalRevenue(weekAgo, today);
        System.out.println("Doanh thu tuan: " + weeklyRevenue);
        
        List<SanPham> lowStock = inventory.getLowStockProducts(5);
        if (!lowStock.isEmpty()) {
            System.out.println("Canh bao ton kho thap: " + lowStock.size() + " san pham can nhap them!");
        }
    }

    // Xuất dữ liệu từ SQL Server ra JSON
    public void exportDataFromSQLToJSON() {
        System.out.println("\n=== XUAT DU LIEU TU SQL SERVER RA JSON ===");
        
        // 1. Xuất thông tin khách hàng
        List<KhachHang> allCustomers = databaseHandler.selectAllCustomers();
        jsonFileHandler.exportCustomerInfoToJSON(allCustomers, "thong_tin_khach_hang.json");
        System.out.println("✓ Da xuat thong tin khach hang: data/thong_tin_khach_hang.json");
        
        // 2. Xuất hóa đơn
        List<DonHang> allOrders = databaseHandler.selectOrdersWithDetails();
        jsonFileHandler.exportInvoicesToJSON(allOrders, "in_hoa_don.json");
        System.out.println("✓ Da xuat hoa don: data/in_hoa_don.json");
        
        // 3. Xuất khách hàng hội viên
        List<KhachHang> memberCustomers = databaseHandler.selectMemberCustomers();
        jsonFileHandler.exportMemberCustomersToJSON(memberCustomers, "thong_tin_khach_hang_hoi_vien.json");
        System.out.println("✓ Da xuat khach hang hoi vien: data/thong_tin_khach_hang_hoi_vien.json");
        
        // 4. Xuất sản phẩm tồn kho
        List<SanPham> allProducts = databaseHandler.selectAllProducts();
        jsonFileHandler.exportInventoryToJSON(allProducts, "san_pham_ton_kho.json");
        System.out.println("✓ Da xuat san pham ton kho: data/san_pham_ton_kho.json");
        
        System.out.println("\n=== HOAN THANH XUAT DU LIEU ===");
        System.out.println("Tat ca file JSON da duoc luu trong thu muc 'data/'");
    }

    // Xuất từng loại dữ liệu riêng lẻ
    public void exportCustomersToJSON() {
        List<KhachHang> allCustomers = databaseHandler.selectAllCustomers();
        jsonFileHandler.exportCustomerInfoToJSON(allCustomers, "thong_tin_khach_hang.json");
        System.out.println("✓ Da xuat thong tin khach hang: data/thong_tin_khach_hang.json");
    }

    public void exportInvoicesToJSON() {
        List<DonHang> allOrders = databaseHandler.selectOrdersWithDetails();
        jsonFileHandler.exportInvoicesToJSON(allOrders, "in_hoa_don.json");
        System.out.println("✓ Da xuat hoa don: data/in_hoa_don.json");
    }

    public void exportMemberCustomersToJSON() {
        List<KhachHang> memberCustomers = databaseHandler.selectMemberCustomers();
        jsonFileHandler.exportMemberCustomersToJSON(memberCustomers, "thong_tin_khach_hang_hoi_vien.json");
        System.out.println("✓ Da xuat khach hang hoi vien: data/thong_tin_khach_hang_hoi_vien.json");
    }

    public void exportInventoryToJSON() {
        List<SanPham> allProducts = databaseHandler.selectAllProducts();
        jsonFileHandler.exportInventoryToJSON(allProducts, "san_pham_ton_kho.json");
        System.out.println("✓ Da xuat san pham ton kho: data/san_pham_ton_kho.json");
    }
}


