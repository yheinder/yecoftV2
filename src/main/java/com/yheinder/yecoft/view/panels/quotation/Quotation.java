package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.controller.QuoteController;
import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.SellerDTO;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.util.List;



public class Quotation extends JPanel {
  public Quotation(QuoteController controller){
    this.quoteController=controller;

    setLayout(new MigLayout("fill","[fill]","[95%][fill]"));

    productPanel = new ProductPanel();

    JPanel panelBotones = new JPanel(new MigLayout("align right"));

    panelBotones.add(new JButton("Generar Cotización"));

    add(productPanel, "grow, wrap");
    add(panelBotones, "grow");

  }

  public void setProductsData(List<ProductDTO> list){
    this.productPanel.setData(list);
  }

  public void setPanelData(List<SellerDTO> list, CounterDTO counter){
    this.productPanel.setPanelData(list, counter);
  }

  private final QuoteController quoteController;
  private final ProductPanel productPanel;
}
