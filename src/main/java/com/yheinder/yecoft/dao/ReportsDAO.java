package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.dto.ReportsDTO;
import org.hibernate.Session;

import java.util.List;

public class ReportsDAO {
  public List<ReportsDTO> getReports(Session session) {
    String hql = "SELECT NEW com.yheinder.yecoft.dto.ReportsDTO(" +
      "q.idQuotation, " +
      "q.client, " +
      "q.totalPrice, " +
      "q.date, " +
      "COALESCE(s.date, 'SIN VENDER'), " +
      "q.seller.sellerName, " +
      "q.sold) " +
      "FROM Quotation q " +
      "LEFT JOIN q.sale s";

    return session.createQuery(hql, ReportsDTO.class).getResultList();
  }
}
