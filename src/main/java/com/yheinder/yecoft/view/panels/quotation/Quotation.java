package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.controller.QuoteController;
import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.QuoteDataAndLinesDTO;
import com.yheinder.yecoft.dto.SellerDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.util.ILifeCycle;
import net.miginfocom.swing.MigLayout;
import raven.toast.Notifications;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.util.List;



public class Quotation extends JPanel implements ILifeCycle {
  public Quotation(QuoteController controller){
    this.quoteController=controller;

    setLayout(new MigLayout("fill","[fill]","[95%][fill]"));

    productPanel = new ProductPanel();

    initBotones();

    add(productPanel, "grow, wrap");
    add(panelBotones, "grow");

  }

  public void setProductsData(List<ProductDTO> list){
    this.productPanel.setData(list);
  }

  public void setPanelData(List<SellerDTO> list, CounterDTO counter){
    this.productPanel.setPanelData(list, counter);
  }

  public void initBotones(){
    panelBotones = new JPanel(new MigLayout("align right"));

    JButton generateButton = new JButton("Generar Cotización");

    generateButton.addActionListener(_-> {
      QuoteDataAndLinesDTO data = productPanel.newQuote();

      if (data.data() != null && data.lines() != null) {
        quoteController.createQuote(data);
      }else{
        EventBus.publish(new NotificationSentEvent("No es posible generar la cotización, existen campos vacíos", Notifications.Type.WARNING));
      }

    });

    panelBotones.add(generateButton);
  }

  @Override
  public void cleanup(){
    productPanel.cleanup();
  }

  private final QuoteController quoteController;
  private final ProductPanel productPanel;
  private JPanel panelBotones;
}
