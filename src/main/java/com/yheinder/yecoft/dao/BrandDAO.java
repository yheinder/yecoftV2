package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Brand;
import org.hibernate.Session;

public class BrandDAO {

  public Brand findBrand(Session session,String brandName){
    return session.createQuery(
        "from Brand where lower(brandName) = lower(:name)", Brand.class)
      .setParameter("name", brandName)
      .uniqueResultOptional()
      .orElse(null);
  }

  public Long getCountOfBrands(Session session){
    return session.createQuery("select count(b) from Brand b", Long.class)
      .uniqueResult();
  }

  public void saveOrUpdate(Session session, Brand brand){
    session.persist(brand);
  }
}
