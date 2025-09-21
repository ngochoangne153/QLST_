package com.supermarket.interfaces;

import java.util.Date;
import java.util.Map;

public interface IThongKe {
    double calculateTotalRevenue(Date startDate, Date endDate);
    Map<String, Double> getRevenueByCategory(Date startDate, Date endDate);
    Map<String, Integer> getTopSellingProducts(int limit);
    Map<String, Double> getCustomerSpendingStats();
}

