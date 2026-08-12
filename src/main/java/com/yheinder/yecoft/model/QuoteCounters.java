package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "QuoteCounters")
public class QuoteCounters {

  @Id
  @Column(name = "year")
  private Integer year;

  @Column(name = "counter")
  private Integer counter = 0;

  public QuoteCounters() {}

}
