package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.dto.NotificationDTO;
import com.yheinder.yecoft.dto.QuoteDataAndLinesDTO;
import com.yheinder.yecoft.dto.RefreshDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.service.QuoteService;
import com.yheinder.yecoft.service.ProductService;
import com.yheinder.yecoft.service.SellerService;
import com.yheinder.yecoft.view.panels.quotation.Quotation;
import raven.toast.Notifications;

public class QuoteController {
  public QuoteController(MainController controller) {
    this.mainController = controller;
  }

  public Quotation createQuotePanel(){
    quotationPanel = new Quotation(this);
    updateData();
    initDataPanelValues();
    return quotationPanel;
  }

  public void updateData(){
    productService = new ProductService();
    this.quotationPanel.setProductsData(productService.getProducts());
  }

  public void initDataPanelValues(){
    var sellerService = new SellerService();
    var quoteService = new QuoteService();
    var sellers = sellerService.getSellersArray();
    var count = quoteService.getQuoteCounts();

    this.quotationPanel.setPanelData(sellers,count);
  }

  public void generateQuote(QuoteDataAndLinesDTO quote){
    QuoteService qs = new QuoteService();

    qs.createQuote(quote);
    EventBus.publish(new NotificationDTO("Cotización generada exitosamente", Notifications.Type.SUCCESS));
    EventBus.publish(new RefreshDTO(true));
    updateData();
  }

  //--VARIABLES--//
  private final MainController mainController;
  private ProductService productService;
  private Quotation quotationPanel;
}
