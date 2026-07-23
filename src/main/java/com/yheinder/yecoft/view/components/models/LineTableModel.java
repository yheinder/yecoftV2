package com.yheinder.yecoft.view.components.models;

import javax.swing.JButton;
import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class LineTableModel extends AbstractTableModel {
  private final String[] columnas = {"ID","Nombre","Cantidad",  "Precio Unitario", "Precio Total", "quitar"};

  private final List<linea> prueba = new ArrayList<>();

  public LineTableModel(){
    for (int i=0;i<4;i++){
      prueba.add(new linea(i, "producto " + i,10, BigDecimal.ONE, BigDecimal.TEN ));
    }
  }

  @Override
  public int getRowCount() {
    return prueba.size();
  }

  @Override
  public int getColumnCount() {
    return columnas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    var linea=prueba.get(rowIndex);
    return switch (columnIndex){
      case 0 -> linea.id;
      case 1 -> linea.nombre;
      case 2 -> linea.cantidad;
      case 3 -> linea.precioU;
      case 4 -> linea.PrecioTotal;
      default -> null;
    };
  }

  @Override
  public String getColumnName(int column) {
    return columnas[column];
  }

  @Override
  public boolean isCellEditable(int rowIndex, int columnIndex) {
    return columnIndex == 2 || columnIndex == 5;
  }

  @Override
  public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    super.setValueAt(aValue, rowIndex, columnIndex);
  }

  @Override
  public Class<?> getColumnClass(int columnIndex) {
    return
      switch (columnIndex){
        case 0 -> Integer.class;
        case 2,3,4 -> BigDecimal.class;
        case 5 -> JButton.class;
        default -> String.class;
      };
  }

  private static class linea{
    int id,cantidad;
    String nombre;
    BigDecimal precioU, PrecioTotal;
    JButton quitar;

    public linea(int id, String nombre,int cantidad, BigDecimal precioU, BigDecimal precioTotal) {
      this.id = id;
      this.cantidad = cantidad;
      this.nombre = nombre;
      this.precioU = precioU;
      this.PrecioTotal = precioTotal;
      quitar = new JButton("quitar");

    }
  }
}
