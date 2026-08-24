package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record UpdateProductDTO(
  int idProduct,
  BigDecimal cost,
  BigDecimal price,
  int reservedQuantity,
  int quantity
) {}
