package com.yheinder.yecoft.dao;

import com.yheinder.yecoft.model.Brand;
import org.hibernate.Session;

import java.util.List;

public class BrandDAO {

  public List<Brand> getAllBrands(Session session) {
    return session.createQuery("from Brand order by brandName", Brand.class).getResultList();
  }

  public Brand findBrandByName(Session session, String brandName){
    return session.createQuery(
        "from Brand where lower(brandName) = lower(:name)", Brand.class)
      .setParameter("name", brandName.trim())
      .uniqueResult();
  }

  public void saveBrand(Session session, Brand brand){
    session.persist(brand);
  }
}
