package com.yheinder.yecoft.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class LineProductDTO{
  private Integer idProduct;
  private String productName;
  private Integer idBrand;
  private String brandName;
  private Integer quantity;
  private BigDecimal price;

  @SuppressWarnings("unused")
  public BigDecimal getLinePrice() {
    if (price == null || quantity == null) {
      return BigDecimal.ZERO;
    }
    return price.multiply(BigDecimal.valueOf(quantity));
  }
}
