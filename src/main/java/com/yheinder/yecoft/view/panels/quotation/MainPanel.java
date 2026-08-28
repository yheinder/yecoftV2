package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.QuoteDataDTO;
import com.yheinder.yecoft.dto.SellerDTO;
import com.yheinder.yecoft.util.ILifeCycle;
import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;
import java.util.List;

public class MainPanel extends JPanel implements ILifeCycle {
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

  public void cleanup(){
    dataPanel.cleanup();
  }

  private final TableAndFilterPanel tableAndFilter;
  private final DataPanel dataPanel;
}
