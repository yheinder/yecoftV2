package com.yheinder.yecoft.view.components.models;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReportsTableModel extends AbstractTableModel {
  @Override
  public int getRowCount() {
    return a.size();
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
    fila aa = a.get(rowIndex);
    return switch (columnIndex){
      case 0 -> aa.id;
      case 1 -> aa.cliente;
      case 2 -> aa.precio;
      case 3 -> aa.fechacreada;
      case 4 -> aa.fechaventa;
      case 5 -> aa.vendedor;
      case 6 -> aa.vendida;
      case 7 -> aa.detalle;
      default -> null;
    };
  }

  public ReportsTableModel() {
    a= new ArrayList<>();
    a.add(new fila(1,"yheinder Echeverria", new BigDecimal("12.36"),LocalDate.of(2026,7,1), LocalDate.of(2026,7,3),"Luis Echeverria", "Si", "Detalles"));
    a.add(new fila(2,"jose Echeverria", new BigDecimal("12.36"),LocalDate.of(2026,5,1), LocalDate.of(2026,7,3),"Luis Echeverria", "Si", "Detalles"));
    a.add(new fila(3,"yhetsa Echeverria", new BigDecimal("12.36"),LocalDate.of(2026,6,1), LocalDate.of(2026,7,7),"Flor Delgado", "Si", "Detalles"));
    a.add(new fila(4,"emily delgado", new BigDecimal("12.36"),LocalDate.of(2026,7,6), LocalDate.of(2026,7,8),"Eduar Echeverria", "Si", "Detalles"));
    a.add(new fila(5,"yheinder Echeverria", new BigDecimal("12.36"),LocalDate.of(2025,2,1), LocalDate.of(2026,7,3),"Luis Echeverria", "Si", "Detalles"));
  }

  private class fila{
    int id;
    String cliente, vendedor,vendida,detalle;
    BigDecimal precio;
    private LocalDate fechacreada,fechaventa;

    public fila(int id, String cliente,BigDecimal precio, LocalDate fechacreada, LocalDate fechaventa,String vendedor,String vendida,String detalle) {
      this.id = id;
      this.cliente = cliente;
      this.vendedor = vendedor;
      this.vendida = vendida;
      this.detalle = detalle;
      this.precio = precio;
      this.fechacreada = fechacreada;
      this.fechaventa = fechaventa;
    }
  }

  List<fila> a;
  private final String[] columns = {"ID","Cliente","Precio","Fecha Creación","Fecha Venta","Vendedor","Vendida","Detalles"};
}
