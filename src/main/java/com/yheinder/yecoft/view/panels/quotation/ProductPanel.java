package com.yheinder.yecoft.view.panels.quotation;

import javax.swing.JTabbedPane;

public class ProductPanel extends JTabbedPane {
  public ProductPanel(){
    setTabPlacement(JTabbedPane.TOP);
    setTabLayoutPolicy(JTabbedPane.WRAP_TAB_LAYOUT);

    mainPanel = new MainPanel();
    productLinePanel = new ScrollLinePanel();

    add("Cotización",mainPanel);
    add("Productos", productLinePanel);

    setSelectedIndex(0);
  }
  private final MainPanel mainPanel;
  private final ScrollLinePanel productLinePanel;
}
