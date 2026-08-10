package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Quotation;
import com.yheinder.yecoft.model.Sale;
import org.hibernate.Session;

public class QuoteDAO {

  public void saveQuote(Session session, Quotation qd){
    session.persist(qd);
  }

  public Quotation getQuote(Session session, String name){
    return session.createQuery("SELECT q.idQuotation FROM Quotation q WHERE q.quotationName = :name", Quotation.class)
      .setParameter("name",name)
      .getSingleResultOrNull();
  }

  public void saveSale(Session session, Sale sale){
    session.persist(sale);
  }
}
