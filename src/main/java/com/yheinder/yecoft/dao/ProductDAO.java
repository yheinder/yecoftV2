package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Brand;
import com.yheinder.yecoft.model.Product;
import org.hibernate.Session;

import java.util.List;

public class ProductDAO {

  public Product findDuplicate(Session session, String productName, Brand brand, String measurementUnit){
    return session.createQuery(
      "from Product where lower(productName) = :prodName " +
        "and brand = :brand " +
        "and lower(measurementUnit) = :unit", Product.class)
      .setParameter("prodName",productName.toLowerCase())
      .setParameter("brand", brand)
      .setParameter("unit", measurementUnit.toLowerCase())
      .uniqueResult();
  }

  public List<Product> getAllProducts(Session session){
    return session.createQuery("from Product", Product.class).getResultList();
  }

  public Product getProduct(Session session, int idProduct){
    return session.createQuery("FROM Product p WHERE p.idProduct = :idProduct", Product.class)
      .setParameter("idProduct", idProduct)
      .getSingleResultOrNull();
  }

  public void UpdateProduct(Session session, Product product) {
    session.merge(product);
  }

  public void saveProduct(Session session, Product product){
    session.persist(product);
  }
}
