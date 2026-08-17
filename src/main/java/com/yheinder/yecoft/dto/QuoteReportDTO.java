package com.yheinder.yecoft.dto;

import java.math.BigDecimal;
import java.util.List;

public record QuoteReportDTO(
  Integer idQuotation,
  String quotationName,
  String client,
  boolean gender,
  String sellerName,
  BigDecimal totalPrice,
  String date,
  boolean sold,
  String payMethod,
  String reference,
  String soldDate,
  List<QuoteProductDTO> products
) {}
