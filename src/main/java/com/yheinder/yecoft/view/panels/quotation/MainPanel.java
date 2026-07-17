package com.yheinder.yecoft.view.panels.quotation;

import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;

public class MainPanel extends JPanel {
  public MainPanel(){
    setLayout(new MigLayout("fill","[75%][25%]"));

    tableAndFilter = new TableAndFilterPanel();
    dataPanel = new DataPanel();

    add(tableAndFilter,"grow");
    add(dataPanel,"grow");

  }

  private final TableAndFilterPanel tableAndFilter;
  private final DataPanel dataPanel;
}
