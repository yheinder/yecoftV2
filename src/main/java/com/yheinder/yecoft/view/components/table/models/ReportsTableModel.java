package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.dto.QuoteDTO;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ReportsTableModel extends AbstractTableModel {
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
      //case 3,4 -> LocalDate.class;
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
    QuoteDTO aa = reports.get(rowIndex);
    return switch (columnIndex){
      case 0 -> aa.idQuotation();
      case 1 -> aa.client();
      case 2 -> aa.totalPrice();
      case 3 -> aa.date();
      case 4 -> aa.date() + "fecha venta";
      case 5 -> aa.sellerName();
      case 6 -> aa.sold();
      default -> null;
    };
  }

  public ReportsTableModel() {

  }



  List<QuoteDTO> reports = new ArrayList<>();
  private final String[] columns = {"ID","Cliente","Precio","Fecha Creación","Fecha Venta","Vendedor","Vendida","Detalles"};
}
