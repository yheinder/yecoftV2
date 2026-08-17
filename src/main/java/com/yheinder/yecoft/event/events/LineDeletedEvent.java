package com.yheinder.yecoft.event.events;

import java.math.BigDecimal;

public record LineDeletedEvent(
  int quantityToSubtract,
  BigDecimal priceToSubtract
) {}
