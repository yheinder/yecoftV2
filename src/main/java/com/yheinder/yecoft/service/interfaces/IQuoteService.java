package com.yheinder.yecoft.service.interfaces;
import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.dto.QuoteDataAndLinesDTO;


public interface IQuoteService {
  void createQuote(QuoteDataAndLinesDTO qdl);
  CounterDTO getQuoteCounts();

}
