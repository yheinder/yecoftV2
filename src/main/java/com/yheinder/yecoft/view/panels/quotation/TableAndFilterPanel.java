package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.dto.ProductDTO;
import net.miginfocom.swing.MigLayout;
import com.yheinder.yecoft.view.components.table.panel.ProductTablePanel;

import javax.swing.JPanel;
import java.util.List;

public class TableAndFilterPanel extends JPanel {
  public TableAndFilterPanel(){
    setLayout(new MigLayout("fill","","[][90%]"));
    scrollPanel = new ProductTablePanel(true);
    filterPanel = new FilterPanel(scrollPanel.getProductTable());

    add(filterPanel,"grow, wrap");
    add(scrollPanel,"grow");


  }

  public void setData(List<ProductDTO> list){
    this.scrollPanel.setData(list);
  }

  private final FilterPanel filterPanel;
  private final ProductTablePanel scrollPanel;
}
