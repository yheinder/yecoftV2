package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.interfaces.ISellerService;
import com.yheinder.yecoft.view.panels.sellers.Seller;

public class SellerController {

  public SellerController(ISellerService sellerService) {
    this.sellerService = sellerService;
  }

  public Seller createSellersPanel(){
    sellersPanel = new Seller();
    loadData();
    return sellersPanel;
  }

  private void loadData() {
    sellersPanel.setSellerData(sellerService.getSellersReport());
  }

  //--VARIABLES--//
  private Seller sellersPanel;
  private final ISellerService sellerService;
}
