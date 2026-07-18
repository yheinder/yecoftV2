package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record ProductDTO(
  Integer idProduct,
  String productName,
  Integer brandId,
  String brandName,
  String measurementUnit,
  BigDecimal cost,
  BigDecimal price,
  Integer reservedQuantity,
  Integer quantity
) {}
