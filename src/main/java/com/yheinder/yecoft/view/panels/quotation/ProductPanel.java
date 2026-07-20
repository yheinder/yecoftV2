package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.dto.ProductDTO;

import javax.swing.JTabbedPane;
import java.util.List;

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

  public void setData(List<ProductDTO> list){
    this.mainPanel.setData(list);
  }

  private final MainPanel mainPanel;
  private final ScrollLinePanel productLinePanel;
}
