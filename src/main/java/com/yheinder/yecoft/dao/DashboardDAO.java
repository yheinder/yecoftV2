package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.dto.DashboardDTO;
import org.hibernate.Session;
import java.util.List;


public class DashboardDAO {

  public List<DashboardDTO.WeeklySalesMetric> getWeeklySales(Session session) {
    return session.createNativeQuery("""
        SELECT
            week,
            total_quotes AS totalQuotes,
            total_sold AS totalSold
        FROM view_weekly_sales_metrics
        """, DashboardDTO.WeeklySalesMetric.class)
      .getResultList();
  }

  public List<DashboardDTO.TopProductMetric> getTopProducts(Session session) {
    return session.createNativeQuery("""
        SELECT
            productName,
            total_qty AS totalQty
        FROM view_top_products
        """, DashboardDTO.TopProductMetric.class)
      .getResultList();
  }

  public List<DashboardDTO.LowStockMetric> getLowStockProducts(Session session) {
    return session.createNativeQuery("""
        SELECT
            productName,
            quantity
        FROM view_low_stock_products
        """, DashboardDTO.LowStockMetric.class)
      .getResultList();
  }
}
