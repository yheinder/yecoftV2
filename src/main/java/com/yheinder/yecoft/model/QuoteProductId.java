package com.yheinder.yecoft.model;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

/*
* helper class to set a composite primary key on the QuoteProduct table
* */
@Setter
@Getter
@Embeddable
public class QuoteProductId implements Serializable {

  private Integer idProductFK;
  private Integer idQuotationFK;

  public QuoteProductId() {}

  public QuoteProductId(Integer idProductFK, Integer idQuotationFK) {
    this.idProductFK = idProductFK;
    this.idQuotationFK = idQuotationFK;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    QuoteProductId that = (QuoteProductId) o;
    return Objects.equals(idProductFK, that.idProductFK) &&
      Objects.equals(idQuotationFK, that.idQuotationFK);
  }

  @Override
  public int hashCode() {
    return Objects.hash(idProductFK, idQuotationFK);
  }
}