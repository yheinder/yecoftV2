package com.yheinder.yecoft.view.panels.reports;

import com.yheinder.yecoft.controller.ReportsController;
import com.yheinder.yecoft.dto.ReportsDTO;
import com.yheinder.yecoft.util.ILifeCycle;
import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;
import javax.swing.JTable;
import java.util.List;

public class Report extends JPanel implements ILifeCycle {
  public Report(ReportsController controller){
    this.controller = controller;
    setLayout(new MigLayout("fill, insets n 8 n n","fill","[][90%]"));
    init();

    add(filterPane,"grow,wrap");
    add(scrollReport,"grow");

  }

  private void init(){
    scrollReport = new ScrollReportTable();
    filterPane = new FilterPanel(scrollReport.getReportTable());
  }

  public void setReportsData(List<ReportsDTO> list){
    scrollReport.setReportsData(list);
  }

  public JTable getTable(){
    return scrollReport.getReportTable();
  }

  @Override
  public void cleanup() {
    controller.cleanup();
  }

  private final ReportsController controller;
  private FilterPanel filterPane;
  private ScrollReportTable scrollReport;

}
