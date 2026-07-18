package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "Product", uniqueConstraints = {
  @UniqueConstraint(columnNames = {"productName", "idBrand", "measurementUnit"})
})
public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "idProduct")
  private Integer idProduct;

  @Column(name = "productName", nullable = false)
  private String productName;

  @ManyToOne
  @JoinColumn(name = "idBrand", nullable = false)
  private Brand brand;

  @Column(name = "measurementUnit", nullable = false)
  private String measurementUnit;

  @Column(name = "cost", nullable = false)
  private BigDecimal cost;

  @Column(name = "price", nullable = false)
  private BigDecimal price;

  @Column(name = "quantity", nullable = false)
  private Integer quantity;

  @Column(name = "reservedQuantity")
  private Integer reservedQuantity = 0;

  @OneToMany(mappedBy = "product")
  private List<QuoteProduct> quoteProducts;

  public Product() {}

  public Integer getIdProduct() { return idProduct; }
  public void setIdProduct(Integer idProduct) { this.idProduct = idProduct; }

  public String getProductName() { return productName; }
  public void setProductName(String productName) { this.productName = productName; }

  public Brand getBrand() { return brand; }
  public void setBrand(Brand brand) { this.brand = brand; }

  public String getMeasurementUnit() { return measurementUnit; }
  public void setMeasurementUnit(String measurementUnit) { this.measurementUnit = measurementUnit; }

  public BigDecimal getCost() { return cost; }
  public void setCost(BigDecimal cost) { this.cost = cost; }

  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }

  public Integer getQuantity() { return quantity; }
  public void setQuantity(Integer quantity) { this.quantity = quantity; }

  public Integer getReservedQuantity() { return reservedQuantity; }
  public void setReservedQuantity(Integer reservedQuantity) { this.reservedQuantity = reservedQuantity; }

  public List<QuoteProduct> getQuoteProducts() { return quoteProducts; }
  public void setQuoteProducts(List<QuoteProduct> quoteProducts) { this.quoteProducts = quoteProducts; }
}
