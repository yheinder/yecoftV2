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

import java.math.BigDecimal;
import java.util.List;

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

  public Integer getIdQuotation() { return idQuotation; }
  public void setIdQuotation(Integer idQuotation) { this.idQuotation = idQuotation; }

  public String getQuotationName() { return quotationName; }
  public void setQuotationName(String quotationName) { this.quotationName = quotationName; }

  public String getClient() { return client; }
  public void setClient(String client) { this.client = client; }

  public Boolean getGender() { return gender; }
  public void setGender(Boolean gender) { this.gender = gender; }

  public Seller getSeller() { return seller; }
  public void setSeller(Seller seller) { this.seller = seller; }

  public BigDecimal getTotalPrice() { return totalPrice; }
  public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

  public String getDate() { return date; }
  public void setDate(String date) { this.date = date; }

  public Boolean getSold() { return sold; }
  public void setSold(Boolean sold) { this.sold = sold; }

  public List<QuoteProduct> getQuoteProducts() { return quoteProducts; }
  public void setQuoteProducts(List<QuoteProduct> quoteProducts) { this.quoteProducts = quoteProducts; }

  public Sale getSale() { return sale; }
  public void setSale(Sale sale) { this.sale = sale; }
}
