package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.dto.ReportsDTO;

import javax.swing.JPanel;
import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ReportsTableModel extends AbstractTableModel {
  private final String[] columns = {"ID","Cliente","Precio","Fecha Creación","Fecha Venta","Vendedor","Vendida","Detalles"};
  private final List<ReportsDTO> reports = new ArrayList<>();

  public ReportsTableModel() {}

  @Override
  public int getRowCount() {
    return reports.size();
  }

  @Override
  public String getColumnName(int column) {
    return columns[column];
  }

  @Override
  public Class<?> getColumnClass(int columnIndex) {
    return switch (columnIndex){
      case 0 -> Integer.class;
      case 2-> BigDecimal.class;
      case 7 -> JPanel.class;
      default -> String.class;
    };
  }

  @Override
  public boolean isCellEditable(int rowIndex, int columnIndex) {
    return columnIndex == 7;
  }

  @Override
  public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    super.setValueAt(aValue, rowIndex, columnIndex);
  }

  @Override
  public int getColumnCount() {
    return columns.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    ReportsDTO report = reports.get(rowIndex);
    return switch (columnIndex){
      case 0 -> report.id();
      case 1 -> report.client();
      case 2 -> report.price();
      case 3 -> report.createDate();
      case 4 -> report.sellDate();
      case 5 -> report.seller();
      case 6 -> report.sold() ? "SI" : "NO";
      default -> null;
    };
  }

  public void setReportsData(List<ReportsDTO> list){
    reports.clear();
    reports.addAll(list);

    fireTableDataChanged();
  }
}
