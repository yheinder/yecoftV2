package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.QuoteDataAndLinesDTO;
import com.yheinder.yecoft.dto.SellerDTO;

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

  public void setPanelData(List<SellerDTO> list, CounterDTO counter){
    this.mainPanel.setPanelData(list,counter);
  }

  public QuoteDataAndLinesDTO newQuote(){
    var lines= productLinePanel.getSelectedProducts();
    var quoteData = mainPanel.getQuoteData();

    return new QuoteDataAndLinesDTO(
      lines,
      quoteData
    );
  }

  private final MainPanel mainPanel;
  private final ScrollLinePanel productLinePanel;
}
