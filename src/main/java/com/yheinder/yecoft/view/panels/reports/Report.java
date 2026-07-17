package com.yheinder.yecoft.view.panels.reports;

import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;

public class Report extends JPanel {
  public Report(){
    setLayout(new MigLayout("fill, insets n 8 n n","fill","[][90%]"));
    init();

    add(filterPane,"grow,wrap");
    add(scrollReport,"grow");

  }

  private void init(){
    scrollReport = new ScrollReportTable();
    filterPane = new FilterPanel(scrollReport.getReportTable());
  }

  private FilterPanel filterPane;
  private ScrollReportTable scrollReport;

}
