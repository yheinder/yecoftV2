package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.SellerDAO;
import com.yheinder.yecoft.dto.NewSellerDTO;
import com.yheinder.yecoft.dto.SellerDTO;
import com.yheinder.yecoft.dto.SellerReportDTO;
import com.yheinder.yecoft.model.Seller;
import com.yheinder.yecoft.service.interfaces.ISellerService;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;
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

  @Override
  public List<SellerReportDTO> getSellersReport() {
    List<SellerReportDTO> reports = new ArrayList<>();
    Transaction transaction = null;
    Session session= null;

    try{
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      List<Object[]> results = sellerDAO.getSellersReportData(session);

      for (Object[] row : results) {
        Integer id = (Integer) row[0];
        String name = (String) row[1];
        Long count = (Long) row[2];
        String dateStr = (String) row[3];
        BigDecimal total = (BigDecimal) row[4];

        reports.add(new SellerReportDTO(id, name, count, dateStr, total != null ? total : BigDecimal.ZERO));
      }
      transaction.commit();
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) transaction.rollback();
      System.err.println(e.getMessage());
    }finally {
      if (session != null && session.isOpen()) session.close();
    }

    return reports;
  }

  public Seller getSeller(Session session,String name){
    return sellerDAO.getSeller(session,name);
  }

  public void saveNewSeller(NewSellerDTO ns) {
    Transaction transaction = null;
    Session session = null;
    try {
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      Seller newSeller = new Seller();
      newSeller.setSellerName(ns.Name());
      sellerDAO.saveSeller(session, newSeller);

      transaction.commit();
    } catch (Exception e) {
      if (transaction != null) transaction.rollback();
      System.err.println(e.getMessage());
    }finally {
      if (session != null && session.isOpen()) session.close();
    }
  }

  //------//
  private final SellerDAO sellerDAO = new SellerDAO();
}
