package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.CounterDAO;
import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.model.QuoteCounter;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;

public class CounterService {

  public CounterDTO getQuoteCounts(){
    CounterDTO counter;
    Transaction transaction= null;
    Session session = null;

    try{
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();
      int currentYear = LocalDate.now().getYear();

      QuoteCounter counts = counterDAO.getQuoteCounts(session, currentYear);

      if (counts != null){
        counter = new CounterDTO(counts.getYear(),counts.getCounter());
      }else{
        counter = new CounterDTO(currentYear,0);
      }

      transaction.commit();
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) transaction.rollback();
      throw e;
    }finally {
      if (session != null && session.isOpen()) session.close();
    }
    return counter;
  }


  //------//
  private final CounterDAO counterDAO = new CounterDAO();
}
