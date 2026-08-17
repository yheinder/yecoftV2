package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.dto.QuoteProductDTO;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class ReportProductTableModel extends AbstractTableModel {
  private final String[] columnas = {"Producto", "Cant", "P. Unit", "S. Total"};
  private final List<QuoteProductDTO> products = new ArrayList<>();

  public ReportProductTableModel(List<QuoteProductDTO> pr){
    products.addAll(pr);
  }

  @Override
  public int getRowCount() {
    return products.size();
  }

  @Override
  public int getColumnCount() {
    return columnas.length;
  }

  @Override
  public String getColumnName(int column) {
    return columnas[column];
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    var item = products.get(rowIndex);
    return switch (columnIndex){
      case 0 -> item.productName();
      case 1 -> item.quantity();
      case 2 -> item.unitPrice();
      case 3 -> item.getSubtotal();
      default -> null;
    };
  }

  @Override
  public Class<?> getColumnClass(int columnIndex) {
    return String.class;
  }
}
