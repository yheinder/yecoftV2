package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.QuoteReviewEvent;
import com.yheinder.yecoft.service.ReportsService;
import com.yheinder.yecoft.util.OpenPDF;
import com.yheinder.yecoft.util.ui.ModalManager;
import com.yheinder.yecoft.view.panels.modals.ReportModal;
import com.yheinder.yecoft.view.panels.reports.Report;

public class ReportsController {
  public ReportsController(MainController mainController) {
    this.mainController = mainController;
  }

  public Report createReportPanel(){
    reportsPanel = new Report();
    updateData();

    EventBus.subscribe(QuotePDFEvent.class,this::openPDF);
    EventBus.subscribe(QuoteReviewEvent.class,this::reviewQuote);
    return reportsPanel;

  }

  private void updateData(){
    ReportsService rs = new ReportsService();
    reportsPanel.setReportsData(rs.getReports());
  }

  private void openPDF(QuotePDFEvent id){
    ReportsService rs = new ReportsService();
    OpenPDF.openPDF(rs.getReportName(id));
  }

  private void reviewQuote(QuoteReviewEvent id) {
    ReportsService rs = new ReportsService();
    var s = rs.getReportView(id);

    s.ifPresent(dto -> {
      ReportModal modal = new ReportModal(dto);
      var table = reportsPanel.getTable();
      ModalManager.showModal(table, "Revisar Cotización", modal);
    });


  }


  //--VARIABLES--//
  private final MainController mainController;
  private Report reportsPanel;
}
