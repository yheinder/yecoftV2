package com.yheinder.yecoft.service.interfaces;
import com.yheinder.yecoft.dto.NewSaleDTO;
import com.yheinder.yecoft.dto.QuoteReportDTO;
import com.yheinder.yecoft.dto.ReportsDTO;
import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.event.events.QuoteReviewEvent;

import java.util.List;
import java.util.Optional;

public interface IReportsService {
  List<ReportsDTO> getReports();
  String getReportName(QuotePDFEvent id);
  Optional<QuoteReportDTO> getReportView(QuoteReviewEvent id);
  boolean isReportSold(int id);
  boolean convertQuotation(NewSaleDTO NewSale);
}
