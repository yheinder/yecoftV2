package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.events.QuoteConvertedEvent;
import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.QuoteReviewEvent;
import com.yheinder.yecoft.event.events.RefreshEvent;
import com.yheinder.yecoft.service.ReportsService;
import com.yheinder.yecoft.service.interfaces.IReportsService;
import com.yheinder.yecoft.util.OpenPDF;
import com.yheinder.yecoft.util.ui.ModalManager;
import com.yheinder.yecoft.view.panels.modals.ReportModal;
import com.yheinder.yecoft.view.panels.reports.Report;
import raven.toast.Notifications;

public class ReportsController {
  public ReportsController(IReportsService reportsService) {
    this.reportsService = reportsService;
  }

  public Report createReportPanel(){
    reportsPanel = new Report();
    updateData();

    EventBus.subscribe(QuotePDFEvent.class,this::openPDF);
    EventBus.subscribe(QuoteReviewEvent.class,this::reviewQuote);
    EventBus.subscribe(QuoteConvertedEvent.class, this::convertQuote);
    EventBus.subscribe(RefreshEvent.class,this::refresh);
    return reportsPanel;

  }

  private void updateData(){
    ReportsService rs = new ReportsService();
    reportsPanel.setReportsData(rs.getReports());
  }


  private void refresh(RefreshEvent r){
    updateData();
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

  private void convertQuote(QuoteConvertedEvent sale){
    ReportsService rs = new ReportsService();

    try {
      boolean success = rs.convertQuotation(sale);

      if (success) {
        EventBus.publish(new NotificationSentEvent("Cotización convertida en venta exitosamente", Notifications.Type.SUCCESS));
        EventBus.publish(new RefreshEvent());
      }
    } catch (Exception ex) {
      EventBus.publish(new NotificationSentEvent("Error al convertir cotización: " + ex.getMessage(), Notifications.Type.ERROR));
    }
  }

  //--VARIABLES--//
  private final IReportsService reportsService;
  private Report reportsPanel;
}
