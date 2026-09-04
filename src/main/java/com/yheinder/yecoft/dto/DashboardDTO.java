package com.yheinder.yecoft.dto;

import java.util.List;

public record DashboardDTO(
    List<WeeklySalesMetric> weeklySales,
    List<TopProductMetric> topProducts,
    List<LowStockMetric> lowStockProducts,
    List<ReportsDTO> lastQuotations
) {
    public record WeeklySalesMetric(String week, Integer totalQuotes, Integer totalSold) {}
    public record TopProductMetric(String productName, Integer totalQty) {}
    public record LowStockMetric(String productName, Integer quantity) {}
}

