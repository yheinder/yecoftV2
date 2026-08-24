package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Sale;
import org.hibernate.Session;

public class SaleDAO {

  public void saveSale(Session session, Sale sale){
    session.persist(sale);
  }
}
