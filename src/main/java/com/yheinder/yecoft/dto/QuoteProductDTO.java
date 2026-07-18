package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record QuoteProductDTO(
  Integer idQuotationFK,
  Integer idProductFK,
  Integer quantity,
  BigDecimal specialPrice
) {}
