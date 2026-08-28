package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.dto.SellerReportDTO;
import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SellerTableModel extends AbstractTableModel {

  private final String[] columns = {"ID", "Nombre", "Ventas", "Última Venta", "Total ($)", "Acciones"};
  private List<SellerReportDTO> data = new ArrayList<>();

  public void setSellerData(List<SellerReportDTO> data) {
    this.data = data;
    fireTableDataChanged();
  }

  @Override
  public int getRowCount() { return data.size(); }

  @Override
  public int getColumnCount() { return columns.length; }

  @Override
  public String getColumnName(int column) { return columns[column]; }

  @Override
  public Class<?> getColumnClass(int columnIndex) {
    return switch (columnIndex) {
      case 0 -> Integer.class;
      case 2 -> Long.class;
      case 4 -> BigDecimal.class;
      default -> String.class;
    };
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    SellerReportDTO row = data.get(rowIndex);
    return switch (columnIndex) {
      case 0 -> row.idSeller();
      case 1 -> row.sellerName();
      case 2 -> row.totalSalesCount();
      case 3 -> row.lastSaleDate();
      case 4 -> row.totalSalesAmount();
      case 5 -> "Acción";
      default -> null;
    };
  }
}
