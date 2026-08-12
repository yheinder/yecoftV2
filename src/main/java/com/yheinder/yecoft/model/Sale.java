package com.yheinder.yecoft.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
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

}