package com.yheinder.yecoft.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/*
* helper class to set a composite primary key on the QuoteProduct table
* */
@Embeddable
public class QuoteProductId implements Serializable {

  private Integer idProductFK;
  private Integer idQuotationFK;

  public QuoteProductId() {}

  public QuoteProductId(Integer idProductFK, Integer idQuotationFK) {
    this.idProductFK = idProductFK;
    this.idQuotationFK = idQuotationFK;
  }

  public Integer getIdProductFK() { return idProductFK; }
  public void setIdProductFK(Integer idProductFK) { this.idProductFK = idProductFK; }

  public Integer getIdQuotationFK() { return idQuotationFK; }
  public void setIdQuotationFK(Integer idQuotationFK) { this.idQuotationFK = idQuotationFK; }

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