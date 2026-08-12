package com.yheinder.yecoft.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "Quotation")
public class Quotation {

  @Id
  @Column(name = "idQuotation")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer idQuotation;

  @Column(name = "quotationName", nullable = false)
  private String quotationName;

  @Column(name = "client", nullable = false)
  private String client;

  @Column(name = "gender", nullable = false)
  private Boolean gender;

  @ManyToOne
  @JoinColumn(name = "idSeller")
  private Seller seller;

  @Column(name = "totalPrice", nullable = false)
  private BigDecimal totalPrice;

  @Column(name = "date", nullable = false)
  private String date;

  @Column(name = "sold", nullable = false)
  private Boolean sold = false;

  @OneToMany(mappedBy = "quotation", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<QuoteProduct> quoteProducts;

  @OneToOne(mappedBy = "quotation")
  private Sale sale;

  public Quotation() {}

}
