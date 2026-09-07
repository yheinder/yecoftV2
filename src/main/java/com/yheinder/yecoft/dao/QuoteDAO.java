package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Quotation;
import com.yheinder.yecoft.model.Sale;
import org.hibernate.Session;

public class QuoteDAO {

  public void saveQuote(Session session, Quotation qd){
    session.persist(qd);
  }

  public void updateQuote(Session session, Quotation qd){
    session.merge(qd);
  }

  public Quotation getQuoteByName(Session session, String name){
    return session.createQuery("SELECT q.idQuotation FROM Quotation q WHERE q.quotationName = :name", Quotation.class)
      .setParameter("name",name)
      .getSingleResultOrNull();
  }

  public Quotation getQuoteById(Session session, int id) {
    String hql = "SELECT q FROM Quotation q " +
      "LEFT JOIN FETCH q.quoteProducts qp " +
      "LEFT JOIN FETCH qp.product " +
      "WHERE q.idQuotation = :id";

    return session.createQuery(hql, Quotation.class)
      .setParameter("id",id)
      .getSingleResultOrNull();
  }

  public void saveSale(Session session, Sale sale){
    session.persist(sale);
  }

  public boolean isQuoteSold(Session session, int idQuote) {
    return session.createQuery(
        "SELECT CASE WHEN EXISTS (" +
          "  SELECT 1 FROM Quotation q WHERE q.idQuotation = :idQuote AND q.sold = true" +
          ") THEN true ELSE false END FROM Quotation", Boolean.class)
      .setParameter("idQuote", idQuote)
      .setMaxResults(1)
      .getSingleResult();
  }
}
