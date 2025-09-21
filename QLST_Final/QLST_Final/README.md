# HỆ THỐNG QUẢN LÝ SIÊU THỊ

## Cấu trúc thư mục
```
QLST_Final/
├── java/                          # Source code Java
│   └── com/supermarket/
│       ├── app/                   # Ứng dụng chính
│       │   └── UngDung.java      # Main class
│       ├── models/                # Các lớp model
│       ├── services/              # Các lớp service
│       ├── interfaces/            # Các interface
│       └── utils/                 # Các tiện ích
├── libs/                          # Thư viện
│   └── mssql-jdbc.jar            # JDBC driver
├── config/                        # Cấu hình
├── data/                          # Dữ liệu
├── build/                         # File đã compile (tự tạo)
├── run_app.bat                   # Chạy ứng dụng
├── compile_all.bat               # Compile code
└── setup.bat                     # Setup môi trường
```

## Cách chạy

### 1. Chạy nhanh
Double-click vào `run_app.bat`

### 2. Compile và chạy
1. Double-click vào `compile_all.bat` (compile)
2. Double-click vào `run_app.bat` (chạy)

### 3. Setup lần đầu
Double-click vào `setup.bat`

## Yêu cầu
- Java 8 trở lên
- Windows (cho các file .bat)

## Chức năng
- Quản lý sản phẩm
- Quản lý đơn hàng
- Quản lý khách hàng
- Báo cáo thống kê
- Xuất/nhập dữ liệu JSON