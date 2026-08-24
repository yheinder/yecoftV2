package com.yheinder.yecoft.dto;

import java.math.BigDecimal;

public record CreateProductDTO(
  String productName,
  Integer brandId,        // idBrand existente (null si es una marca nueva)
  String newBrandName,    // Nombre de marca nueva (null si se eligió existente)
  String measurementUnit,
  BigDecimal cost,
  BigDecimal price,
  int quantity,
  int reservedQuantity
) {}
