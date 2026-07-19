package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.view.panels.sellers.Seller;


public class SellerController {

  public SellerController(MainController mainController) {
    this.mainController = mainController;
  }

  public Seller createSellersPanel(){
    sellersPanel = new Seller();
    return sellersPanel;
  }

  //--VARIABLES--//
  private final MainController mainController;
  private Seller sellersPanel;
}
