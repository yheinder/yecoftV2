package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "Brand")
public class Brand {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "idBrand")
  private Integer idBrand;

  @Column(name = "brandName", unique = true)
  private String brandName;

  @OneToMany(mappedBy = "brand")
  private List<Product> products;

  public Brand() {}

  public Integer getIdBrand() { return idBrand; }
  public void setIdBrand(Integer idBrand) { this.idBrand = idBrand; }

  public String getBrandName() { return brandName; }
  public void setBrandName(String brandName) { this.brandName = brandName; }

  public List<Product> getProducts() { return products; }
  public void setProducts(List<Product> products) { this.products = products; }
}