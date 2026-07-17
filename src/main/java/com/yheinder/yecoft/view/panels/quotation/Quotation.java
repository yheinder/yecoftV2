package com.yheinder.yecoft.view.panels.quotation;

import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JPanel;



public class Quotation extends JPanel {
  public Quotation(){
    setLayout(new MigLayout("fill","[fill]","[95%][fill]"));

    ProductPanel productPanel = new ProductPanel();

    JPanel panelBotones = new JPanel(new MigLayout("align right"));

    panelBotones.add(new JButton("Generar Cotización"));

    add(productPanel, "grow, wrap");
    add(panelBotones, "grow");

  }
}
