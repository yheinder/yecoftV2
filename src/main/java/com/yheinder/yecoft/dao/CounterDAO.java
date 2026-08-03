package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.QuoteCounter;
import org.hibernate.Session;

public class CounterDAO {

  public QuoteCounter getQuoteCounts(Session session, int year){
    return session.createQuery("from QuoteCounter q where q.year = :year", QuoteCounter.class)
      .setParameter("year", year)
      .getSingleResultOrNull();
  }
}
