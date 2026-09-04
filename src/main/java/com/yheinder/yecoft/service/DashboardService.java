package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.DashboardDAO;
import com.yheinder.yecoft.dao.ReportsDAO;
import com.yheinder.yecoft.dto.DashboardDTO;
import com.yheinder.yecoft.service.interfaces.IDashboardService;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;

public class DashboardService implements IDashboardService {

  private final DashboardDAO dashboardDAO = new DashboardDAO();
  private final ReportsDAO reportsDAO = new ReportsDAO();

  public DashboardDTO getDashboardData() {
    try (Session session = HibernateConnection.getSessionFactory().openSession()) {
      return new DashboardDTO(
        dashboardDAO.getWeeklySales(session),
        dashboardDAO.getTopProducts(session),
        dashboardDAO.getLowStockProducts(session),
        reportsDAO.getLastFiveQuotations(session)
      );
    } catch (Exception e) {
      System.err.println(e.getMessage());
      return null;
    }
  }
}
