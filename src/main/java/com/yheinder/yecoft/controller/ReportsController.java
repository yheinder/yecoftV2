package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.view.panels.reports.Report;

public class ReportsController {
  public ReportsController(MainController mainController) {
    this.mainController = mainController;
  }

  public Report createReportPanel(){
    reportsPanel = new Report();
    return reportsPanel;
  }

  //--VARIABLES--//
  private final MainController mainController;
  private Report reportsPanel;
}
