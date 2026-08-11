package com.yheinder.yecoft.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "QuoteCounters")
public class QuoteCounters {

  @Id
  @Column(name = "year")
  private Integer year;

  @Column(name = "counter")
  private Integer counter = 0;

  public QuoteCounters() {}

  public Integer getYear() { return year; }
  public void setYear(Integer year) { this.year = year; }

  public Integer getCounter() { return counter; }
  public void setCounter(Integer counter) { this.counter = counter; }
}
