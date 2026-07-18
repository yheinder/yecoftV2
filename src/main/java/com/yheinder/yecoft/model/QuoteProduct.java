package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "QuoteProducts")
public class QuoteProduct {

  @EmbeddedId
  private QuoteProductId id;

  @ManyToOne
  @MapsId("idProductFK")
  @JoinColumn(name = "idProductFK")
  private Product product;

  @ManyToOne
  @MapsId("idQuotationFK")
  @JoinColumn(name = "idQuotationFK")
  private Quotation quotation;

  @Column(name = "quantity", nullable = false)
  private Integer quantity;

  @Column(name = "specialPrice")
  private BigDecimal specialPrice = BigDecimal.ZERO;

  public QuoteProduct() {}

  public QuoteProductId getId() { return id; }
  public void setId(QuoteProductId id) { this.id = id; }

  public Product getProduct() { return product; }
  public void setProduct(Product product) { this.product = product; }

  public Quotation getQuotation() { return quotation; }
  public void setQuotation(Quotation quotation) { this.quotation = quotation; }

  public Integer getQuantity() { return quantity; }
  public void setQuantity(Integer quantity) { this.quantity = quantity; }

  public BigDecimal getSpecialPrice() { return specialPrice; }
  public void setSpecialPrice(BigDecimal specialPrice) { this.specialPrice = specialPrice; }
}
