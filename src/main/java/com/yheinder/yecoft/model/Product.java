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
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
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

}
