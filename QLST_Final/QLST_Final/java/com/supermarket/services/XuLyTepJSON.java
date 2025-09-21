package com.supermarket.services;

import com.supermarket.models.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class XuLyTepJSON {
    private void ensureDataDir() {
        try {
            File dir = new File("data");
            if (!dir.exists()) dir.mkdirs();
        } catch (Exception ignored) {}
    }

    private String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    // SanPham methods
    public void exportProductsToJSON(List<SanPham> products, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("[");
            for (int i = 0; i < products.size(); i++) {
                SanPham p = products.get(i);
                out.print("  {\"id\":" + p.getId() + ",\"name\":\"" + escape(p.getName()) + "\",\"price\":" + p.getPrice() + ",\"quantity\":" + p.getQuantity() + ",\"category\":\"" + escape(p.getCategory()) + "\"}");
                if (i < products.size() - 1) out.println(","); else out.println();
            }
            out.println("]");
        } catch (IOException e) {
            System.err.println("Loi xuat san pham ra JSON: " + e.getMessage());
        }
    }

    public List<SanPham> importProductsFromJSON(String filename) {
        System.out.println("Import JSON san pham chua ho tro (mau tham khao): " + filename);
        return new ArrayList<>();
    }

    // NhanVien methods
    public void exportEmployeesToJSON(List<NhanVien> employees, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("[");
            for (int i = 0; i < employees.size(); i++) {
                NhanVien e = employees.get(i);
                out.print("  {\"id\":" + e.getId() + ",\"name\":\"" + escape(e.getName()) + "\",\"position\":\"" + escape(e.getPosition()) + "\",\"salary\":" + e.getSalary() + ",\"phone\":\"" + escape(e.getPhone()) + "\",\"email\":\"" + escape(e.getEmail()) + "\"}");
                if (i < employees.size() - 1) out.println(","); else out.println();
            }
            out.println("]");
        } catch (IOException ex) {
            System.err.println("Loi xuat nhan vien ra JSON: " + ex.getMessage());
        }
    }

    public List<NhanVien> importEmployeesFromJSON(String filename) {
        System.out.println("Import JSON nhan vien chua ho tro (mau tham khao): " + filename);
        return new ArrayList<>();
    }

    // KhachHang methods
    public void exportCustomersToJSON(List<KhachHang> customers, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("[");
            for (int i = 0; i < customers.size(); i++) {
                KhachHang c = customers.get(i);
                out.print("  {\"id\":" + c.getId() + ",\"name\":\"" + escape(c.getName()) + "\",\"phone\":\"" + escape(c.getPhone()) + "\",\"email\":\"" + escape(c.getEmail()) + "\",\"address\":\"" + escape(c.getAddress()) + "\",\"loyaltyPoints\":" + c.getLoyaltyPoints() + "}");
                if (i < customers.size() - 1) out.println(","); else out.println();
            }
            out.println("]");
        } catch (IOException ex) {
            System.err.println("Loi xuat khach hang ra JSON: " + ex.getMessage());
        }
    }

    public List<KhachHang> importCustomersFromJSON(String filename) {
        System.out.println("Import JSON khach hang chua ho tro (mau tham khao): " + filename);
        return new ArrayList<>();
    }

    // DonHang methods
    public void exportOrdersToJSON(List<DonHang> orders, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("[");
            for (int i = 0; i < orders.size(); i++) {
                DonHang o = orders.get(i);
                out.print("  {\"id\":" + o.getId() + ",\"customerId\":" + o.getKhachHangId() + ",\"employeeId\":" + o.getNhanVienId() + ",\"totalAmount\":" + o.getTotalAmount() + ",\"status\":\"" + escape(o.getStatus()) + "\"}");
                if (i < orders.size() - 1) out.println(","); else out.println();
            }
            out.println("]");
        } catch (IOException ex) {
            System.err.println("Loi xuat don hang ra JSON: " + ex.getMessage());
        }
    }

    public List<DonHang> importOrdersFromJSON(String filename) {
        System.out.println("Import JSON don hang chua ho tro (mau tham khao): " + filename);
        return new ArrayList<>();
    }

    // Xuất thông tin khách hàng ra JSON
    public void exportCustomerInfoToJSON(List<KhachHang> customers, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("{\n  \"thong_tin_khach_hang\": [");
            for (int i = 0; i < customers.size(); i++) {
                KhachHang c = customers.get(i);
                out.print("    {\n");
                out.print("      \"ma_khach_hang\": " + c.getId() + ",\n");
                out.print("      \"ho_ten\": \"" + escape(c.getName()) + "\",\n");
                out.print("      \"sdt\": \"" + escape(c.getPhone()) + "\",\n");
                out.print("      \"email\": \"" + escape(c.getEmail()) + "\",\n");
                out.print("      \"dia_chi\": \"" + escape(c.getAddress()) + "\",\n");
                out.print("      \"ngay_dang_ky\": \"" + c.getRegistrationDate() + "\",\n");
                out.print("      \"diem_tich_luy\": " + c.getLoyaltyPoints() + "\n");
                out.print("    }");
                if (i < customers.size() - 1) out.println(","); else out.println();
            }
            out.println("  ]\n}");
        } catch (IOException e) {
            System.err.println("Loi xuat thong tin khach hang: " + e.getMessage());
        }
    }

    // Xuất hóa đơn ra JSON
    public void exportInvoicesToJSON(List<DonHang> orders, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("{\n  \"in_hoa_don\": [");
            for (int i = 0; i < orders.size(); i++) {
                DonHang o = orders.get(i);
                out.print("    {\n");
                out.print("      \"ma_don\": " + o.getId() + ",\n");
                out.print("      \"ma_khach_hang\": " + o.getKhachHangId() + ",\n");
                out.print("      \"ma_nhan_vien\": " + o.getNhanVienId() + ",\n");
                out.print("      \"ngay_lap\": \"" + o.getDonHangDate() + "\",\n");
                out.print("      \"tong_thanh_toan\": " + o.getTotalAmount() + ",\n");
                out.print("      \"trang_thai\": \"" + escape(o.getStatus()) + "\",\n");
                out.print("      \"chi_tiet_don_hang\": [");
                
                if (o.getDonHangDetails() != null && !o.getDonHangDetails().isEmpty()) {
                    for (int j = 0; j < o.getDonHangDetails().size(); j++) {
                        ChiTietDonHang detail = o.getDonHangDetails().get(j);
                        out.print("\n        {\n");
                        out.print("          \"ma_dong\": " + detail.getId() + ",\n");
                        out.print("          \"ma_san_pham\": " + detail.getProductId() + ",\n");
                        out.print("          \"so_luong\": " + detail.getQuantity() + ",\n");
                        out.print("          \"don_gia\": " + detail.getPrice() + ",\n");
                        out.print("          \"giam_gia\": " + detail.getDiscount() + ",\n");
                        out.print("          \"thanh_tien\": " + detail.getSubtotal() + "\n");
                        out.print("        }");
                        if (j < o.getDonHangDetails().size() - 1) out.print(",");
                    }
                    out.println();
                }
                out.print("      ]\n");
                out.print("    }");
                if (i < orders.size() - 1) out.println(","); else out.println();
            }
            out.println("  ]\n}");
        } catch (IOException e) {
            System.err.println("Loi xuat hoa don: " + e.getMessage());
        }
    }

    // Xuất thông tin khách hàng hội viên ra JSON
    public void exportMemberCustomersToJSON(List<KhachHang> members, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("{\n  \"thong_tin_khach_hang_hoi_vien\": [");
            for (int i = 0; i < members.size(); i++) {
                KhachHang c = members.get(i);
                out.print("    {\n");
                out.print("      \"ma_khach_hang\": " + c.getId() + ",\n");
                out.print("      \"ho_ten\": \"" + escape(c.getName()) + "\",\n");
                out.print("      \"sdt\": \"" + escape(c.getPhone()) + "\",\n");
                out.print("      \"email\": \"" + escape(c.getEmail()) + "\",\n");
                out.print("      \"dia_chi\": \"" + escape(c.getAddress()) + "\",\n");
                out.print("      \"ngay_dang_ky\": \"" + c.getRegistrationDate() + "\",\n");
                out.print("      \"diem_tich_luy\": " + c.getLoyaltyPoints() + ",\n");
                out.print("      \"muc_do_than_thiet\": \"" + getLoyaltyLevel(c.getLoyaltyPoints()) + "\"\n");
                out.print("    }");
                if (i < members.size() - 1) out.println(","); else out.println();
            }
            out.println("  ]\n}");
        } catch (IOException e) {
            System.err.println("Loi xuat khach hang hoi vien: " + e.getMessage());
        }
    }

    // Xuất sản phẩm tồn kho ra JSON
    public void exportInventoryToJSON(List<SanPham> products, String filename) {
        ensureDataDir();
        try (PrintWriter out = new PrintWriter(new OutputStreamWriter(new FileOutputStream("data/" + filename), "UTF-8"))) {
            out.println("{\n  \"san_pham_ton_kho\": [");
            for (int i = 0; i < products.size(); i++) {
                SanPham p = products.get(i);
                out.print("    {\n");
                out.print("      \"ma_san_pham\": " + p.getId() + ",\n");
                out.print("      \"ten\": \"" + escape(p.getName()) + "\",\n");
                out.print("      \"don_gia\": " + p.getPrice() + ",\n");
                out.print("      \"so_luong_ton\": " + p.getQuantity() + ",\n");
                out.print("      \"danh_muc\": \"" + escape(p.getCategory()) + "\",\n");
                out.print("      \"trang_thai_ton_kho\": \"" + getInventoryStatus(p.getQuantity()) + "\",\n");
                out.print("      \"gia_tri_ton_kho\": " + (p.getPrice() * p.getQuantity()) + "\n");
                out.print("    }");
                if (i < products.size() - 1) out.println(","); else out.println();
            }
            out.println("  ]\n}");
        } catch (IOException e) {
            System.err.println("Loi xuat ton kho: " + e.getMessage());
        }
    }

    // Phương thức helper để xác định mức độ thân thiết
    private String getLoyaltyLevel(int points) {
        if (points >= 15) return "VIP";
        else if (points >= 10) return "Gold";
        else if (points >= 5) return "Silver";
        else return "Bronze";
    }

    // Phương thức helper để xác định trạng thái tồn kho
    private String getInventoryStatus(int quantity) {
        if (quantity == 0) return "Het hang";
        else if (quantity <= 5) return "Sap het hang";
        else if (quantity <= 20) return "Ton kho thap";
        else return "Ton kho binh thuong";
    }
}


