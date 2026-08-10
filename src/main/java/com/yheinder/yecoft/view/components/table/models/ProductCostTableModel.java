package com.yheinder.yecoft.view.components.table.models;

import java.math.BigDecimal;

public class ProductCostTableModel extends ProductTableModel{
  @Override
  public int getColumnCount() { return super.getColumnCount() + 1; }

  @Override
  public String getColumnName(int column) {
    if (column == 5) return "Costo"; // Inserta "Costo" en el índice 5
    // Ajusta los índices para los demás
    return (column < 5) ? super.getColumnName(column) : super.getColumnName(column - 1);
  }

  @Override
  public Class<?> getColumnClass(int columnIndex) {
    if (columnIndex == 5) return BigDecimal.class;
    return super.getColumnClass(columnIndex < 5 ? columnIndex : columnIndex - 1);
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    if (columnIndex == 5) {
      return datos.get(rowIndex).cost();
    }
    return super.getValueAt(rowIndex, columnIndex < 5 ? columnIndex : columnIndex - 1);
  }
}
