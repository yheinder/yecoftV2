package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record ReportsDTO(
  int id,
  String client,
  BigDecimal price,
  String createDate,
  String sellDate,
  String seller,
  boolean sold
) {}
