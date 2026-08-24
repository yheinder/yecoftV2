package com.yheinder.yecoft.event.events;

public record QuoteConvertedEvent(
  int idQuote,
  String payMethod,
  String Reference
){}
