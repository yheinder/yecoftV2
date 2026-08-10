package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record QuoteDataDTO(
  String date,
  String name,
  String client,
  boolean gender,
  boolean sold,
  String seller,
  String payMethod,
  String reference,
  BigDecimal totalPrice
) {}
