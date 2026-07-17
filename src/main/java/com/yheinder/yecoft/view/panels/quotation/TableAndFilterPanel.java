package com.yheinder.yecoft.view.panels.quotation;

import net.miginfocom.swing.MigLayout;
import com.yheinder.yecoft.view.components.tables.ProductTablePanel;

import javax.swing.JPanel;

public class TableAndFilterPanel extends JPanel {
  public TableAndFilterPanel(){
    setLayout(new MigLayout("fill","","[][90%]"));
    scrollPanel = new ProductTablePanel();
    filterPanel = new FilterPanel(scrollPanel.getProductTable());

    add(filterPanel,"grow, wrap");
    add(scrollPanel,"grow");


  }
  private final FilterPanel filterPanel;
  private final ProductTablePanel scrollPanel;
}
