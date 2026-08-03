package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.CounterService;
import com.yheinder.yecoft.service.ProductService;
import com.yheinder.yecoft.service.SellerService;
import com.yheinder.yecoft.view.panels.quotation.Quotation;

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
    var counterService = new CounterService();
    var sellers = sellerService.getSellersArray();
    var count = counterService.getQuoteCounts();

    this.quotationPanel.setPanelData(sellers,count);
  }

  //--VARIABLES--//
  private final MainController mainController;
  private ProductService productService;
  private Quotation quotationPanel;
}
