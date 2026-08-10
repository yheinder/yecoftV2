package com.yheinder.yecoft.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Sale")
public class Sale {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "idSale")
  private Integer idSale;

  @OneToOne
  @JoinColumn(name = "idQuotationFK", unique = true)
  private Quotation quotation;

  @Column(name = "paymentMethod")
  private String paymentMethod;

  @Column(name = "date")
  private String date;

  @Column(name = "reference")
  private String reference;

  public Sale() {}

  public Integer getIdSale() { return idSale; }
  public void setIdSale(Integer idSale) { this.idSale = idSale; }

  public Quotation getQuotation() { return quotation; }
  public void setQuotation(Quotation quotation) { this.quotation = quotation; }

  public String getPaymentMethod() { return paymentMethod; }
  public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

  public String getDate() { return date; }
  public void setDate(String date) { this.date = date; }

  public String getReference() { return reference; }
  public void setReference(String reference){ this.reference=reference; }
}