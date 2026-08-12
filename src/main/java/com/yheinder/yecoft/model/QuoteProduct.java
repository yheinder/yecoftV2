package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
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

}
