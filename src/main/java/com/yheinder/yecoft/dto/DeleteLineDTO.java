package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record DeleteLineDTO(
  int quantityToSubtract,
  BigDecimal priceToSubtract
) {}
