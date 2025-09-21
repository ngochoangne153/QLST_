package com.supermarket.services;

import com.supermarket.models.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class XuLyCoSoDuLieu {
    private Connection connection;

    public void connect() {
        if (connection != null) return;
        try {
            String dbType = System.getProperty("db.type", "mssql");
            String url;
            String user = System.getProperty("db.user", "sa");
            String pass = System.getProperty("db.pass", "");
            if ("mysql".equalsIgnoreCase(dbType)) {
                url = System.getProperty("db.url", "jdbc:mysql://localhost:3306/supermarket?useSSL=false&serverTimezone=UTC");
            } else {
                url = System.getProperty("db.url", "jdbc:sqlserver://localhost:1433;databaseName=supermarket;encrypt=false;trustServerCertificate=true");
            }
            connection = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Da ket noi SQL Server thanh cong!");
        } catch (SQLException e) {
            // Không hiển thị lỗi kết nối, cho phép chạy offline
            connection = null;
        }
    }

    public void disconnect() {
        if (connection != null) {
            try { connection.close(); } catch (SQLException ignored) {}
            connection = null;
        }
    }

    public int nextOrderId() {
        connect();
        if (connection == null) return 1;
        // Ưu tiên dùng SEQUENCE (SQL Server). Nếu không có, fallback dùng MAX(id) có khóa bảng để an toàn hơn.
        try (PreparedStatement ps = connection.prepareStatement("SELECT NEXT VALUE FOR dbo.seq_order_id AS next_id")) {
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("next_id");
            }
        } catch (SQLException ignored) { }
        // Fallback
        String sql = "SELECT ISNULL(MAX(ma_don),0)+1 AS next_id FROM dbo.dbo_orders WITH (UPDLOCK, HOLDLOCK)";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt("next_id");
        } catch (SQLException e) {
            System.err.println("Loi nextDonHangId: " + e.getMessage());
        }
        return 1;
    }

    // Sản phẩm
    public void insertProduct(SanPham product) {
        connect();
        if (connection == null) return;
        // Upsert bằng cách update trước, nếu không có bản ghi nào bị ảnh hưởng thì insert
        String update = "UPDATE dbo.dbo_products SET ten=?, don_gia=?, so_luong=?, danh_muc=? WHERE ma_san_pham=?";
        try (PreparedStatement ps = connection.prepareStatement(update)) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ps.setString(4, product.getCategory());
            ps.setInt(5, product.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                String insert = "INSERT INTO dbo.dbo_products(ma_san_pham, ten, don_gia, so_luong, danh_muc) VALUES(?,?,?,?,?)";
                try (PreparedStatement ins = connection.prepareStatement(insert)) {
                    ins.setInt(1, product.getId());
                    ins.setString(2, product.getName());
                    ins.setDouble(3, product.getPrice());
                    ins.setInt(4, product.getQuantity());
                    ins.setString(5, product.getCategory());
                    ins.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi insertSanPham: " + e.getMessage());
        }
    }

    public void updateProduct(int id, SanPham product) {
        connect();
        if (connection == null) return;
        String sql = "UPDATE dbo.dbo_products SET ten=?, don_gia=?, so_luong=?, danh_muc=? WHERE ma_san_pham=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.setInt(3, product.getQuantity());
            ps.setString(4, product.getCategory());
            ps.setInt(5, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Loi updateSanPham: " + e.getMessage());
        }
    }

    public void deleteProduct(int id) {
        connect();
        if (connection == null) return;
        String sql = "DELETE FROM dbo.dbo_products WHERE ma_san_pham=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Loi deleteSanPham: " + e.getMessage());
        }
    }

    // Nhân viên
    public void insertEmployee(NhanVien employee) {
        connect();
        if (connection == null) return;
        String update = "UPDATE dbo.dbo_employees SET ho_ten=?, chuc_vu=?, luong=?, ngay_vao_lam=?, sdt=?, email=? WHERE ma_nhan_vien=?";
        try (PreparedStatement ps = connection.prepareStatement(update)) {
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getPosition());
            ps.setDouble(3, employee.getSalary());
            ps.setDate(4, new java.sql.Date(employee.getHireDate().getTime()));
            ps.setString(5, employee.getPhone());
            ps.setString(6, employee.getEmail());
            ps.setInt(7, employee.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                String insert = "INSERT INTO dbo.dbo_employees(ma_nhan_vien, ho_ten, chuc_vu, luong, ngay_vao_lam, sdt, email) VALUES(?,?,?,?,?,?,?)";
                try (PreparedStatement ins = connection.prepareStatement(insert)) {
                    ins.setInt(1, employee.getId());
                    ins.setString(2, employee.getName());
                    ins.setString(3, employee.getPosition());
                    ins.setDouble(4, employee.getSalary());
                    ins.setDate(5, new java.sql.Date(employee.getHireDate().getTime()));
                    ins.setString(6, employee.getPhone());
                    ins.setString(7, employee.getEmail());
                    ins.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi insertNhanVien: " + e.getMessage());
        }
    }

    public void updateCustomer(int id, KhachHang customer) {
        connect();
        if (connection == null) return;
        String sql = "UPDATE dbo.dbo_customers SET ho_ten=?, sdt=?, email=?, dia_chi=?, ngay_dang_ky=?, diem_tich_luy=? WHERE ma_khach_hang=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getAddress());
            ps.setDate(5, new java.sql.Date(customer.getRegistrationDate().getTime()));
            ps.setInt(6, customer.getLoyaltyPoints());
            ps.setInt(7, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Loi updateKhachHang: " + e.getMessage());
        }
    }

    // Khách hàng
    public void insertCustomer(KhachHang customer) {
        connect();
        if (connection == null) return;
        String update = "UPDATE dbo.dbo_customers SET ho_ten=?, sdt=?, email=?, dia_chi=?, ngay_dang_ky=?, diem_tich_luy=? WHERE ma_khach_hang=?";
        try (PreparedStatement ps = connection.prepareStatement(update)) {
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhone());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getAddress());
            ps.setDate(5, new java.sql.Date(customer.getRegistrationDate().getTime()));
            ps.setInt(6, customer.getLoyaltyPoints());
            ps.setInt(7, customer.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                String insert = "INSERT INTO dbo.dbo_customers(ma_khach_hang, ho_ten, sdt, email, dia_chi, ngay_dang_ky, diem_tich_luy) VALUES(?,?,?,?,?,?,?)";
                try (PreparedStatement ins = connection.prepareStatement(insert)) {
                    ins.setInt(1, customer.getId());
                    ins.setString(2, customer.getName());
                    ins.setString(3, customer.getPhone());
                    ins.setString(4, customer.getEmail());
                    ins.setString(5, customer.getAddress());
                    ins.setDate(6, new java.sql.Date(customer.getRegistrationDate().getTime()));
                    ins.setInt(7, customer.getLoyaltyPoints());
                    ins.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi insertKhachHang: " + e.getMessage());
        }
    }

    // Đơn hàng
    public void insertOrder(DonHang order) {
        connect();
        if (connection == null) return;
        String update = "UPDATE dbo.dbo_orders SET ma_khach_hang=?, ma_nhan_vien=?, ngay_lap=?, tong_thanh_toan=?, trang_thai=? WHERE ma_don=?";
        try (PreparedStatement ps = connection.prepareStatement(update)) {
            ps.setInt(1, order.getKhachHangId());
            ps.setInt(2, order.getNhanVienId());
            ps.setDate(3, new java.sql.Date(order.getDonHangDate().getTime()));
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());
            ps.setInt(6, order.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                String insert = "INSERT INTO dbo.dbo_orders(ma_don, ma_khach_hang, ma_nhan_vien, ngay_lap, tong_thanh_toan, trang_thai) VALUES(?,?,?,?,?,?)";
                try (PreparedStatement ins = connection.prepareStatement(insert)) {
                    ins.setInt(1, order.getId());
                    ins.setInt(2, order.getKhachHangId());
                    ins.setInt(3, order.getNhanVienId());
                    ins.setDate(4, new java.sql.Date(order.getDonHangDate().getTime()));
                    ins.setDouble(5, order.getTotalAmount());
                    ins.setString(6, order.getStatus());
                    ins.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi insertDonHang: " + e.getMessage());
        }
    }

    public void insertOrderDetail(ChiTietDonHang detail) {
        connect();
        if (connection == null) return;
        String update = "UPDATE dbo.dbo_order_details SET ma_don=?, ma_san_pham=?, so_luong=?, don_gia=?, giam_gia=? WHERE ma_dong=?";
        try (PreparedStatement ps = connection.prepareStatement(update)) {
            ps.setInt(1, detail.getOrderId());
            ps.setInt(2, detail.getProductId());
            ps.setInt(3, detail.getQuantity());
            ps.setDouble(4, detail.getPrice());
            ps.setDouble(5, detail.getDiscount());
            ps.setInt(6, detail.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                String insert = "INSERT INTO dbo.dbo_order_details(ma_dong, ma_don, ma_san_pham, so_luong, don_gia, giam_gia) VALUES(?,?,?,?,?,?)";
                try (PreparedStatement ins = connection.prepareStatement(insert)) {
                    ins.setInt(1, detail.getId());
                    ins.setInt(2, detail.getDonHangId());
                    ins.setInt(3, detail.getSanPhamId());
                    ins.setInt(4, detail.getQuantity());
                    ins.setDouble(5, detail.getPrice());
                    ins.setDouble(6, detail.getDiscount());
                    ins.executeUpdate();
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi insertDonHangDetail: " + e.getMessage());
        }
    }

    public List<NhanVien> selectAllEmployees() {
        connect();
        List<NhanVien> list = new ArrayList<>();
        if (connection == null) return list;
        String sql = "SELECT ma_nhan_vien, ho_ten, chuc_vu, luong, ngay_vao_lam, sdt, email FROM dbo.dbo_employees";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new NhanVien(
                        rs.getInt("ma_nhan_vien"),
                        rs.getString("ho_ten"),
                        rs.getString("chuc_vu"),
                        rs.getDouble("luong"),
                        rs.getDate("ngay_vao_lam"),
                        rs.getString("sdt"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Loi selectAllNhanViens: " + e.getMessage());
        }
        return list;
    }

    public List<KhachHang> selectAllCustomers() {
        connect();
        List<KhachHang> list = new ArrayList<>();
        if (connection == null) return list;
        String sql = "SELECT ma_khach_hang, ho_ten, sdt, email, dia_chi, ngay_dang_ky, diem_tich_luy FROM dbo.dbo_customers";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                KhachHang c = new KhachHang(
                        rs.getInt("ma_khach_hang"),
                        rs.getString("ho_ten"),
                        rs.getString("sdt"),
                        rs.getString("email"),
                        rs.getString("dia_chi"),
                        rs.getDate("ngay_dang_ky")
                );
                c.setLoyaltyPoints(rs.getInt("diem_tich_luy"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Loi selectAllKhachHangs: " + e.getMessage());
        }
        return list;
    }

    public List<DonHang> selectAllOrders() {
        connect();
        List<DonHang> list = new ArrayList<>();
        if (connection == null) return list;
        String sql = "SELECT ma_don, ma_khach_hang, ma_nhan_vien, ngay_lap, tong_thanh_toan, trang_thai FROM dbo.dbo_orders";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new DonHang(
                        rs.getInt("ma_don"),
                        rs.getInt("ma_khach_hang"),
                        rs.getInt("ma_nhan_vien"),
                        rs.getDate("ngay_lap"),
                        rs.getDouble("tong_thanh_toan"),
                        rs.getString("trang_thai")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Loi selectAllDonHangs: " + e.getMessage());
        }
        return list;
    }

    public List<ChiTietDonHang> selectOrderDetailsByOrderId(int orderId) {
        connect();
        List<ChiTietDonHang> list = new ArrayList<>();
        if (connection == null) return list;
        String sql = "SELECT ma_dong, ma_don, ma_san_pham, so_luong, don_gia, giam_gia FROM dbo.dbo_order_details WHERE ma_don=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new ChiTietDonHang(
                            rs.getInt("ma_dong"),
                            rs.getInt("ma_don"),
                            rs.getInt("ma_san_pham"),
                            rs.getInt("so_luong"),
                            rs.getDouble("don_gia"),
                            rs.getDouble("giam_gia")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Loi selectDonHangDetailsByDonHangId: " + e.getMessage());
        }
        return list;
    }

    // Phương thức lấy tất cả sản phẩm từ DB
    public List<SanPham> selectAllProducts() {
        connect();
        List<SanPham> list = new ArrayList<>();
        if (connection == null) return list;
        String sql = "SELECT ma_san_pham, ten, don_gia, so_luong, danh_muc FROM dbo.dbo_products";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new SanPham(
                        rs.getInt("ma_san_pham"),
                        rs.getString("ten"),
                        rs.getDouble("don_gia"),
                        rs.getInt("so_luong"),
                        rs.getString("danh_muc")
                ) {
                    @Override
                    public void displayInfo() {
                        System.out.println(toString());
                    }
                });
            }
        } catch (SQLException e) {
            System.err.println("Loi selectAllSanPhams: " + e.getMessage());
        }
        return list;
    }

    // Phương thức lấy đơn hàng với chi tiết đầy đủ
    public List<DonHang> selectOrdersWithDetails() {
        connect();
        List<DonHang> orders = new ArrayList<>();
        if (connection == null) return orders;
        
        // Lấy tất cả đơn hàng
        String orderSql = "SELECT ma_don, ma_khach_hang, ma_nhan_vien, ngay_lap, tong_thanh_toan, trang_thai FROM dbo.dbo_orders ORDER BY ma_don";
        try (PreparedStatement ps = connection.prepareStatement(orderSql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DonHang order = new DonHang(
                        rs.getInt("ma_don"),
                        rs.getInt("ma_khach_hang"),
                        rs.getInt("ma_nhan_vien"),
                        rs.getDate("ngay_lap"),
                        rs.getDouble("tong_thanh_toan"),
                        rs.getString("trang_thai")
                );
                
                // Lấy chi tiết đơn hàng
                List<ChiTietDonHang> details = selectOrderDetailsByOrderId(order.getId());
                order.setOrderDetails(details);
                orders.add(order);
            }
        } catch (SQLException e) {
            System.err.println("Loi selectDonHangsWithDetails: " + e.getMessage());
        }
        return orders;
    }

    // Phương thức lấy khách hàng hội viên (có điểm tích lũy > 0)
    public List<KhachHang> selectMemberCustomers() {
        connect();
        List<KhachHang> list = new ArrayList<>();
        if (connection == null) return list;
        String sql = "SELECT ma_khach_hang, ho_ten, sdt, email, dia_chi, ngay_dang_ky, diem_tich_luy FROM dbo.dbo_customers WHERE diem_tich_luy > 0 ORDER BY diem_tich_luy DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                KhachHang c = new KhachHang(
                        rs.getInt("ma_khach_hang"),
                        rs.getString("ho_ten"),
                        rs.getString("sdt"),
                        rs.getString("email"),
                        rs.getString("dia_chi"),
                        rs.getDate("ngay_dang_ky")
                );
                c.setLoyaltyPoints(rs.getInt("diem_tich_luy"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Loi selectMemberKhachHangs: " + e.getMessage());
        }
        return list;
    }
}


