package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.dto.NewSaleDTO;
import com.yheinder.yecoft.event.EventListener;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.events.QuoteConvertedEvent;
import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.QuoteReviewEvent;
import com.yheinder.yecoft.event.events.RefreshEvent;
import com.yheinder.yecoft.service.interfaces.IReportsService;
import com.yheinder.yecoft.util.OpenPDF;
import com.yheinder.yecoft.util.ui.ModalManager;
import com.yheinder.yecoft.view.panels.modals.ConvertConfirmation;
import com.yheinder.yecoft.view.panels.modals.ReportModal;
import com.yheinder.yecoft.view.panels.reports.Report;
import raven.toast.Notifications;

import javax.swing.JOptionPane;

public class ReportsController {
  public ReportsController(IReportsService reportsService) {
    this.reportsService = reportsService;
  }

  public Report createReportPanel(){
    reportsPanel = new Report(this);

    EventBus.subscribe(QuotePDFEvent.class,quotePDF);
    EventBus.subscribe(QuoteReviewEvent.class, reviewPDF);
    EventBus.subscribe(QuoteConvertedEvent.class, convertPDF);
    EventBus.subscribe(RefreshEvent.class,refreshE);
    return reportsPanel;
  }

  public void updateData(){
    reportsPanel.setReportsData(reportsService.getReports());
  }

  private void refresh(RefreshEvent r){
    updateData();
  }

  private void openPDF(QuotePDFEvent id){
    OpenPDF.openPDF(reportsService.getReportName(id));
  }

  private void reviewQuote(QuoteReviewEvent id) {
    var s = reportsService.getReportView(id);

    s.ifPresent(dto -> {
      ReportModal modal = new ReportModal(dto);
      var table = reportsPanel.getTable();
      ModalManager.showModal(table, "Revisar Cotización", modal);
    });
  }

  private void convertQuote(QuoteConvertedEvent quote){
    if (reportsService.isReportSold(quote.idQuote())){
      EventBus.publish(new NotificationSentEvent("Esta cotización ya fue vendida", Notifications.Type.ERROR));
      return;
    }

    ConvertConfirmation cc = new ConvertConfirmation();
    int confirm = JOptionPane.showConfirmDialog(
      null,
      cc,
      "¿Desea convertir esta cotización en una venta?",
      JOptionPane.OK_CANCEL_OPTION,
      JOptionPane.PLAIN_MESSAGE
    );

    if (confirm != JOptionPane.OK_OPTION) {
      return;
    }

    // Validar datos ingresados en el panel
    if (!cc.isReferenceValid()) {
      JOptionPane.showMessageDialog(
        null,
        "Para pagos en Bolívares, la referencia debe ser un número con exactamente dos decimales (ej. 125.00 o 45.50).",
        "Referencia Inválida",
        JOptionPane.ERROR_MESSAGE
      );
      return;
    }

    try {
      boolean success = reportsService.convertQuotation(new NewSaleDTO(
        quote.idQuote(),
        cc.getPaymentMethod(),
        cc.getReference()
      ));

      if (success) {
        EventBus.publish(new NotificationSentEvent("Cotización convertida en venta exitosamente", Notifications.Type.SUCCESS));
        EventBus.publish(new RefreshEvent());
      }
    } catch (Exception ex) {
      EventBus.publish(new NotificationSentEvent("Error al convertir cotización: " + ex.getMessage(), Notifications.Type.ERROR));
    }
  }

  public void cleanup(){
    EventBus.unsubscribe(QuotePDFEvent.class,quotePDF);
    EventBus.unsubscribe(QuoteReviewEvent.class, reviewPDF);
    EventBus.unsubscribe(QuoteConvertedEvent.class, convertPDF);
    EventBus.unsubscribe(RefreshEvent.class,refreshE);
  }

  //--VARIABLES--//
  private final EventListener<QuotePDFEvent> quotePDF = this::openPDF;
  private final EventListener<RefreshEvent> refreshE = this::refresh;
  private final EventListener<QuoteReviewEvent> reviewPDF = this::reviewQuote;
  private final EventListener<QuoteConvertedEvent> convertPDF = this::convertQuote;
  private final IReportsService reportsService;
  private Report reportsPanel;
}
