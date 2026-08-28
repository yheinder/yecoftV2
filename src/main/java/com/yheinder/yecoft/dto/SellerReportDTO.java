package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record SellerReportDTO(
  Integer idSeller,
  String sellerName,
  Long totalSalesCount,
  String lastSaleDate,
  BigDecimal totalSalesAmount
) {}
