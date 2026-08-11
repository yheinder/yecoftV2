package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.QuoteCounters;
import org.hibernate.Session;

public class CounterDAO {

  public QuoteCounters getQuoteCounts(Session session, int year){
    return session.createQuery("from QuoteCounters q where q.year = :year", QuoteCounters.class)
      .setParameter("year", year)
      .getSingleResultOrNull();
  }

  public void addOrUpdateCount(Session session, int year){
    QuoteCounters counter = getQuoteCounts(session,year);

    if (counter!= null){
      counter.setCounter(counter.getCounter() + 1);
    }else{
      QuoteCounters newCounter = new QuoteCounters();
      newCounter.setYear(year);
      newCounter.setCounter(1);
      session.persist(newCounter);
    }
  }
}
