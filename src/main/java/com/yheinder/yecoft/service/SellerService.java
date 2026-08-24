package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.SellerDAO;
import com.yheinder.yecoft.dto.SellerDTO;
import com.yheinder.yecoft.model.Seller;
import com.yheinder.yecoft.service.interfaces.ISellerService;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class SellerService implements ISellerService {

  public List<SellerDTO> getSellersArray(){
    List<SellerDTO> sellers = new ArrayList<>();
    Transaction transaction = null;
    Session session = null;
    try{
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      List<Seller> list = sellerDAO.getSellers(session);

      for(Seller seller : list){
        sellers.add(new SellerDTO(seller.getIdSeller(),seller.getSellerName()));
      }
      transaction.commit();
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) transaction.rollback();
      throw e;
    }finally {
      if (session != null && session.isOpen()) session.close();
    }
    return sellers;
  }

  public Seller getSeller(Session session,String name){
    return sellerDAO.getSeller(session,name);
  }

  //------//
  private final SellerDAO sellerDAO = new SellerDAO();
}
