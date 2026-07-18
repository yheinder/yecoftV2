package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "Seller")
public class Seller {

  @Id
  @Column(name = "idSeller")
  private Integer idSeller;

  @Column(name = "sellerName", nullable = false)
  private String sellerName;

  @Column(name = "sales")
  private Integer sales = 0;

  @OneToMany(mappedBy = "seller")
  private List<Quotation> quotations;

  public Seller() {}

  public Integer getIdSeller() { return idSeller; }
  public void setIdSeller(Integer idSeller) { this.idSeller = idSeller; }

  public String getSellerName() { return sellerName; }
  public void setSellerName(String sellerName) { this.sellerName = sellerName; }

  public Integer getSales() { return sales; }
  public void setSales(Integer sales) { this.sales = sales; }

  public List<Quotation> getQuotations() { return quotations; }
  public void setQuotations(List<Quotation> quotations) { this.quotations = quotations; }
}
