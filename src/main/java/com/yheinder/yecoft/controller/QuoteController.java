package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.ProductService;
import com.yheinder.yecoft.view.panels.quotation.Quotation;

public class QuoteController {
  public QuoteController(MainController controller) {
    this.mainController = controller;
  }

  public Quotation createQuotePanel(){
    quotationPanel = new Quotation(this);
    updateData();
    return quotationPanel;
  }

  public void updateData(){
    productService = new ProductService();
    this.quotationPanel.setProductsData(productService.getProducts());
  }

  //--VARIABLES--//
  private final MainController mainController;
  private ProductService productService;
  private Quotation quotationPanel;
}
