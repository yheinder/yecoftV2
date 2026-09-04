package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "Seller")
public class Seller {

  @Id
  @Column(name = "idSeller")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer idSeller;

  @Column(name = "sellerName", nullable = false)
  private String sellerName;

  @OneToMany(mappedBy = "seller")
  private List<Quotation> quotations;

  public Seller() {}

}
