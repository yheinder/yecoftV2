package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.ProductService;
import com.yheinder.yecoft.view.panels.products.Products;

import javax.swing.JPanel;

public class ProductController {

  public ProductController(MainController mainController){
    this.mainController = mainController;
  }

  public JPanel createProductsPanel(){
    productsPanel = new Products();
    updateData();
    return productsPanel;
  }

  public void inventoryUpdate(){

  }

  public void updateData(){
    productService = new ProductService();
    productsPanel.setDataTable(productService.getProducts());
  }

  //--VARIABLES--//
  private final MainController mainController;
  private ProductService productService;
  private Products productsPanel;
}
