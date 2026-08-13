package com.yheinder.yecoft.view.panels.reports;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;

import com.yheinder.yecoft.dto.ReportsDTO;
import com.yheinder.yecoft.view.components.table.editors.ReportButtonEditor;
import com.yheinder.yecoft.view.components.table.models.ReportsTableModel;
import com.yheinder.yecoft.view.components.table.renders.ReportButtonRender;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Getter
public class ScrollReportTable extends JScrollPane {
  public ScrollReportTable(){
    init();
  }

  private void init(){
    reportTable = new JTable(new ReportsTableModel());

    reportTable.setRowHeight(35);

    TableColumnModel columnModel = reportTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(30);
    columnModel.getColumn(1).setMinWidth(110);
    columnModel.getColumn(2).setMaxWidth(70);
    columnModel.getColumn(6).setMaxWidth(70);

    columnModel.getColumn(7).setCellRenderer(new ReportButtonRender());
    columnModel.getColumn(7).setCellEditor(new ReportButtonEditor());

    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

    reportTable.setDefaultRenderer(Integer.class, centerRenderer);
    reportTable.setDefaultRenderer(String.class, centerRenderer);
    reportTable.setDefaultRenderer(BigDecimal.class, centerRenderer);

    setViewportView(reportTable);
  }


  public void setReportsData(List<ReportsDTO> list){
    var model = (ReportsTableModel) reportTable.getModel();
    model.setReportsData(list);
  }

  private JTable reportTable;
}
