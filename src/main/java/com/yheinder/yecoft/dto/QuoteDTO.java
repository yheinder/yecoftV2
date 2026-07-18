package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record QuoteDTO(
  Integer idQuotation,
  String quotationName,
  String client,
  Boolean gender,
  String sellerName,
  BigDecimal totalPrice,
  String date,
  Boolean sold
) {}
