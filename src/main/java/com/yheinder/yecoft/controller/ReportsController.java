package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.dto.PDF_DTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.service.ReportsService;
import com.yheinder.yecoft.util.OpenPDF;
import com.yheinder.yecoft.view.panels.reports.Report;

public class ReportsController {
  public ReportsController(MainController mainController) {
    this.mainController = mainController;
  }

  public Report createReportPanel(){
    reportsPanel = new Report();
    updateData();

    EventBus.subscribe(PDF_DTO.class,this::openPDF);
    return reportsPanel;

  }

  private void updateData(){
    ReportsService rs = new ReportsService();
    reportsPanel.setReportsData(rs.getReports());
  }

  private void openPDF(PDF_DTO id){
    ReportsService rs = new ReportsService();
    OpenPDF.openPDF(rs.getReportName(id));
  }

  //--VARIABLES--//
  private final MainController mainController;
  private Report reportsPanel;
}
