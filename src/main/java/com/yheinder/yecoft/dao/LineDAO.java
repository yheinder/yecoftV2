package com.yheinder.yecoft.dao;


import com.yheinder.yecoft.model.QuoteProduct;
import org.hibernate.Session;

public class LineDAO {

  public void saveLine(Session session, QuoteProduct qp){
    session.persist(qp);
  }
}
