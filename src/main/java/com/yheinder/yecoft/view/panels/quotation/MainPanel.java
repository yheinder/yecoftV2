package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.dto.ProductDTO;
import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;
import java.util.List;

public class MainPanel extends JPanel {
  public MainPanel(){
    setLayout(new MigLayout("fill","[75%][25%]"));

    tableAndFilter = new TableAndFilterPanel();
    dataPanel = new DataPanel();

    add(tableAndFilter,"grow");
    add(dataPanel,"grow");

  }

  public void setData(List<ProductDTO> list){
    this.tableAndFilter.setData(list);
  }

  private final TableAndFilterPanel tableAndFilter;
  private final DataPanel dataPanel;
}
