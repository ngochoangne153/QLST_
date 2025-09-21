package com.supermarket.interfaces;

import java.util.Date;

public interface IBaoCao {
    void generateSalesReport(Date startDate, Date endDate);
    void generateInventoryReport();
    void generateEmployeeReport();
    void generateCustomerReport();
}

