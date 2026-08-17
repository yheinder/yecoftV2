package com.yheinder.yecoft.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record QuoteProductDTO(
  String productName,
  int quantity,
  BigDecimal unitPrice
) {
  public BigDecimal getSubtotal() {
    if (unitPrice == null) return BigDecimal.ZERO;
    return unitPrice.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
  }
}
