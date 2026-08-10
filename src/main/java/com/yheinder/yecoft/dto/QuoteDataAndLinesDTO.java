package com.yheinder.yecoft.dto;

import java.util.List;

public record QuoteDataAndLinesDTO(
  List<LineProductDTO> lines,
  QuoteDataDTO data
) {}
