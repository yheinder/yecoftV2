package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.ProductDAO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.model.Product;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
  public List<ProductDTO> getProducts(){
    Transaction transaction = null;
    List<ProductDTO> productsList = new ArrayList<>();
    List<Product> products = new ArrayList<>();
    try(Session session= HibernateConnection.getSessionFactory().openSession()){
      transaction = session.beginTransaction();
        products.addAll(productDAO.getAllProducts(session));
      transaction.commit();
    }catch (Exception ex){
      if (transaction != null) transaction.rollback();
      throw ex;
    }

    for (Product product : products) {
      ProductDTO productDTO = new ProductDTO(
        product.getIdProduct(),
        product.getProductName(),
        product.getBrand().getIdBrand(),
        product.getBrand().getBrandName(),
        product.getMeasurementUnit(),
        product.getCost(),
        product.getPrice(),
        product.getReservedQuantity(),
        product.getQuantity()
      );
      productsList.add(productDTO);
    }

    return productsList;
  }

  public Product getProduct(Session s, int id){
    return productDAO.getProduct(s,id);
  }

  public void updateStock(Session session, Product product, int quantity, boolean isSold) {
    if (isSold) {
      product.setQuantity(product.getQuantity() - quantity);
    } else {
      product.setReservedQuantity(product.getReservedQuantity() + quantity);
    }
    productDAO.saveOrUpdate(session, product);
  }

  //--VARIABLES--//
  private final ProductDAO productDAO = new ProductDAO();
}
