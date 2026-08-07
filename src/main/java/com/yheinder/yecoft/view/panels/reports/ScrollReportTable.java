package com.yheinder.yecoft.view.panels.reports;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;

import com.yheinder.yecoft.view.components.table.models.ReportsTableModel;

import java.math.BigDecimal;

public class ScrollReportTable extends JScrollPane {
  public ScrollReportTable(){
    init();
  }

  private void init(){
    reportTable = new JTable(new ReportsTableModel());

    TableColumnModel columnModel = reportTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(50);
    columnModel.getColumn(2).setMaxWidth(80);
    columnModel.getColumn(6).setMaxWidth(50);

    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
    DefaultTableCellRenderer leadingRenderer =  new DefaultTableCellRenderer();
    leadingRenderer.setHorizontalAlignment(SwingConstants.LEADING);

    reportTable.setDefaultRenderer(Integer.class, centerRenderer);
    reportTable.setDefaultRenderer(String.class, leadingRenderer);
    reportTable.setDefaultRenderer(BigDecimal.class, centerRenderer);

    setViewportView(reportTable);
  }



  public JTable getReportTable(){
    return reportTable;
  }

  private JTable reportTable;
}
