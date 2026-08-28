package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Seller;
import org.hibernate.Session;

import java.util.List;

public class SellerDAO {

  public List<Seller> getSellers(Session session){
    return session.createQuery("from Seller", Seller.class).getResultList();
  }

  public Seller getSeller(Session session, String name){
    return  session.createQuery("FROM Seller s WHERE s.sellerName = :name", Seller.class)
      .setParameter("name",name)
      .getSingleResultOrNull();
  }

  public List<Object[]> getSellersReportData(Session session) {
    return session.createQuery(
        "SELECT s.idSeller, s.sellerName, COUNT(q.idQuotation), MAX(q.date), SUM(q.totalPrice) " +
        "FROM Seller s LEFT JOIN Quotation q ON q.seller.idSeller = s.idSeller AND q.sold = true " +
        "GROUP BY s.idSeller, s.sellerName", Object[].class)
        .getResultList();
  }

  public void saveSeller(Session session, String name) {
    Seller seller = new Seller();
    seller.setSellerName(name);
    session.persist(seller);
  }
}
