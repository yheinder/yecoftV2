package com.yheinder.yecoft.dto;

public record SaleDTO(
  Integer idSale,
  Integer idQuotationFK,
  String quotationName,
  String paymentMethod,
  String reference
) {}
