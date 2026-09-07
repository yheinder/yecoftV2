package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.dto.QuoteProductDTO;
import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.dto.QuoteReportDTO;
import com.yheinder.yecoft.dto.ReportsDTO;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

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
      "LEFT JOIN q.sale s " +
      "ORDER BY q.idQuotation DESC";

    return session.createQuery(hql, ReportsDTO.class).getResultList();
  }

  public List<ReportsDTO> getLastFiveQuotations(Session session) {
    String hql = "SELECT NEW com.yheinder.yecoft.dto.ReportsDTO(" +
      "q.idQuotation, " +
      "q.client, " +
      "q.totalPrice, " +
      "q.date, " +
      "COALESCE(s.date, 'SIN VENDER'), " +
      "q.seller.sellerName, " +
      "q.sold) " +
      "FROM Quotation q " +
      "LEFT JOIN q.sale s " +
      "ORDER BY q.idQuotation DESC";

    return session.createQuery(hql, ReportsDTO.class).setMaxResults(10).getResultList();
  }

  public Optional<QuoteReportDTO> getReportHeader(Session session, int id) {
    String hql =
      """
      SELECT new com.yheinder.yecoft.dto.QuoteReportDTO(
                    q.idQuotation,
                    q.quotationName,
                    q.client,
                    q.gender,
                    sel.sellerName,
                    q.totalPrice,
                    q.date,
                    q.sold,
                    s.paymentMethod,
                    s.reference,
                    s.date,
                    null
                )
                FROM Quotation q
                LEFT JOIN q.seller sel
                LEFT JOIN q.sale s
                WHERE q.idQuotation = :id
      """;

    return session.createQuery(hql, QuoteReportDTO.class)
      .setParameter("id", id)
      .uniqueResultOptional();
  }

  public List<QuoteProductDTO> getQuoteProducts(Session session, int idQuotation) {
    String hql =
      """
      SELECT new com.yheinder.yecoft.dto.QuoteProductDTO(
                    p.productName,
                    qp.quantity,
                    qp.specialPrice
                )
                FROM QuoteProduct qp
                JOIN qp.product p
                WHERE qp.quotation.idQuotation = :id
      """;

    return session.createQuery(hql, QuoteProductDTO.class)
      .setParameter("id", idQuotation)
      .getResultList();
  }

  public String getReportName(Session session, QuotePDFEvent id){
    return session.createQuery("SELECT new String(q.quotationName) FROM Quotation q WHERE q.idQuotation = :id", String.class)
      .setParameter("id", id.quoteId())
      .getSingleResultOrNull();
  }
}
