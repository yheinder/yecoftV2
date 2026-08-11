package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.ReportsService;
import com.yheinder.yecoft.view.panels.reports.Report;

public class ReportsController {
  public ReportsController(MainController mainController) {
    this.mainController = mainController;
  }

  public Report createReportPanel(){
    reportsPanel = new Report();
    updateData();
    return reportsPanel;
  }

  private void updateData(){
    ReportsService rs = new ReportsService();
    reportsPanel.setReportsData(rs.getReports());
  }

  //--VARIABLES--//
  private final MainController mainController;
  private Report reportsPanel;
}
