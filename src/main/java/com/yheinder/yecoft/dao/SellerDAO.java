package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Seller;
import org.hibernate.Session;

import java.util.List;

public class SellerDAO {

  public List<Seller> getSellers(Session session){
    return session.createQuery("from Seller", Seller.class).getResultList();
  }
}
