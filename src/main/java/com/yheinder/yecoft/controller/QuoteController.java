package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.dto.LineProductDTO;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.dto.QuoteDataAndLinesDTO;
import com.yheinder.yecoft.event.events.RefreshEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.service.interfaces.IProductService;
import com.yheinder.yecoft.service.interfaces.IQuoteService;
import com.yheinder.yecoft.service.interfaces.ISellerService;
import com.yheinder.yecoft.util.PDFCreator;
import com.yheinder.yecoft.view.panels.quotation.Quotation;
import raven.toast.Notifications;

import javax.swing.SwingWorker;
import java.util.ArrayList;
import java.util.List;

public class QuoteController{
  public QuoteController(IQuoteService quoteService, ISellerService sellerService, IProductService productService) {
    this.quoteService = quoteService;
    this.sellerService = sellerService;
    this.productService = productService;
  }

  public Quotation createQuotePanel(){
    quotationPanel = new Quotation(this);
    updateData();
    initDataPanelValues();
    return quotationPanel;
  }

  public void updateData(){
    this.quotationPanel.setProductsData(productService.getProducts());
  }

  public void initDataPanelValues(){
    this.quotationPanel.setPanelData(sellerService.getSellersArray(),quoteService.getQuoteCounts());
  }

  public void createQuote(QuoteDataAndLinesDTO quote){
    quoteService.createQuote(quote);

    List<LineProductDTO> copyLines = new ArrayList<>(quote.lines());
    QuoteDataAndLinesDTO quoteForPDF = new QuoteDataAndLinesDTO(copyLines, quote.data());

    EventBus.publish(new NotificationSentEvent("Cotización generada exitosamente", Notifications.Type.SUCCESS));
    EventBus.publish(new RefreshEvent());
    updateData();

    SwingWorker<Void, Void> pdfWorker = new SwingWorker<>() {
      String pdfPath = "";

      @Override
      protected Void doInBackground() throws Exception {
        PDFCreator creator = new PDFCreator();
        pdfPath = creator.makePDF(quoteForPDF);
        return null;
      }

      @Override
      protected void done() {
        try{
          get();
          EventBus.publish(new NotificationSentEvent("PDF Creado Exitosamente", Notifications.Type.SUCCESS));
        }catch (Exception e){
          EventBus.publish(new NotificationSentEvent("Error al generar el PDF: " + e.getMessage(), Notifications.Type.ERROR));
          System.out.println(e.getMessage());
        }
      }
    };
    pdfWorker.execute();
  }

  //--VARIABLES--//
  private final IProductService productService;
  private final ISellerService sellerService;
  private final IQuoteService quoteService;

  private Quotation quotationPanel;
}
