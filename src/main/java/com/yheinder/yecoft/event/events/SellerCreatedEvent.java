package com.yheinder.yecoft.event.events;

import com.yheinder.yecoft.dto.NewSellerDTO;

public record SellerCreatedEvent(
  NewSellerDTO newSeller
) {
}
