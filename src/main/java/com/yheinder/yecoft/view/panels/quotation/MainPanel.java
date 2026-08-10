package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.QuoteDataDTO;
import com.yheinder.yecoft.dto.SellerDTO;
import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;
import java.util.List;

public class MainPanel extends JPanel {
  public MainPanel(){
    setLayout(new MigLayout("fill","[70%]5[30%]"));

    tableAndFilter = new TableAndFilterPanel();
    dataPanel = new DataPanel();

    add(tableAndFilter,"grow");
    add(dataPanel,"grow");

  }

  public void setData(List<ProductDTO> list){
    this.tableAndFilter.setData(list);
  }

  public void setPanelData(List<SellerDTO> list, CounterDTO counter){
    this.dataPanel.setPanelData(list, counter);
  }

  public QuoteDataDTO getQuoteData(){
    return dataPanel.getQuoteData();
  }

  private final TableAndFilterPanel tableAndFilter;
  private final DataPanel dataPanel;
}
