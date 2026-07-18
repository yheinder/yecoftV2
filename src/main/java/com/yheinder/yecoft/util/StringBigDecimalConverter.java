package com.yheinder.yecoft.util;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.math.BigDecimal;

@Converter(autoApply = true)
public class StringBigDecimalConverter implements AttributeConverter<BigDecimal, String> {

  @Override
  public String convertToDatabaseColumn(BigDecimal attribute) {
    return attribute == null ? "0.0" : attribute.toPlainString();
  }

  @Override
  public BigDecimal convertToEntityAttribute(String dbData) {
    if (dbData == null || dbData.trim().isEmpty()) {
      return BigDecimal.ZERO;
    }
    try {
      return new BigDecimal(dbData);
    } catch (NumberFormatException e) {
      return BigDecimal.ZERO;
    }
  }
}
