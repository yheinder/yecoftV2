package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record LineProductDTO(
  Integer idProduct,
  String productName,
  Integer idBrand,
  String brandName,
  Integer quantity,
  BigDecimal price
){}
