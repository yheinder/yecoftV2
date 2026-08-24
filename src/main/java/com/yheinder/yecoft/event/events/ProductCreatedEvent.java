package com.yheinder.yecoft.event.events;

import com.yheinder.yecoft.dto.CreateProductDTO;

public record ProductCreatedEvent(CreateProductDTO product) {}
