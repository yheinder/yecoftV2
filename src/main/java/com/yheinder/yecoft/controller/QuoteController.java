package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.view.panels.quotation.Quotation;

import javax.swing.JPanel;

public class QuoteController {
  public QuoteController(MainController controller) {
    this.mainController = controller;
  }

  public Quotation createQuotePanel(){
    quotationPanel = new Quotation();
    return quotationPanel;
  }

  //--VARIABLES--//
  private final MainController mainController;
  private Quotation quotationPanel;
}
