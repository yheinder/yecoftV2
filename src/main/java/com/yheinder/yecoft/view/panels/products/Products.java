package com.yheinder.yecoft.view.panels.products;

import net.miginfocom.swing.MigLayout;
import com.yheinder.yecoft.view.components.tables.ProductTablePanel;

import javax.swing.JPanel;

public class Products extends JPanel {
  public Products() {
    init();
  }

  private void init(){
    setLayout(new MigLayout("fill, insets 0","","[][95%]"));

    productsTable = new ProductTablePanel(0);

    filterAndAction = new FilterAndActionPanel(productsTable.getProductTable());

    add(filterAndAction,"grow, wrap");
    add(productsTable,"grow");

  }


  //--------//
  private FilterAndActionPanel filterAndAction;
  private ProductTablePanel productsTable;
}
