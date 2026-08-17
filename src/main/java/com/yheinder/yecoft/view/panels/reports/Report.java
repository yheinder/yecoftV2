package com.yheinder.yecoft.view.panels.reports;

import com.yheinder.yecoft.dto.ReportsDTO;
import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;
import javax.swing.JTable;
import java.util.List;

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

  public void setReportsData(List<ReportsDTO> list){
    scrollReport.setReportsData(list);
  }

  public JTable getTable(){
    return scrollReport.getReportTable();
  }

  private FilterPanel filterPane;
  private ScrollReportTable scrollReport;

}
