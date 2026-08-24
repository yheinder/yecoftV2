package com.yheinder.yecoft.event.events;

import com.yheinder.yecoft.dto.ProductDTO;

public record EditProductRequestedEvent(
  ProductDTO product
) {}
