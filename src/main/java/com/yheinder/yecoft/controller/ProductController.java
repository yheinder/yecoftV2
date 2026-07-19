package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.view.panels.products.Products;

import javax.swing.JPanel;

public class ProductController {

  public ProductController(MainController mainController){
    this.mainController = mainController;
  }

  public JPanel createProductsPanel(){
    productsPanel = new Products();
    return productsPanel;
  }



  //--VARIABLES--//
  private final MainController mainController;
  private Products productsPanel;
}
