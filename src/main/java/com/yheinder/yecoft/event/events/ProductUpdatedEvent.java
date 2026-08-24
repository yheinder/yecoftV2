package com.yheinder.yecoft.event.events;

import com.yheinder.yecoft.dto.UpdateProductDTO;

public record ProductUpdatedEvent(
  UpdateProductDTO updateProduct
) {}
