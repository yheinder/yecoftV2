package com.yheinder.yecoft.view.components.models;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductTableModel extends AbstractTableModel {
  private final String[] columnas={"Select","ID","Nombre", "Marca", "Medida",
    "Precio","Reserva", "Stock" };

  private final List<FilaCotizacion> datos = new ArrayList<>();

  public ProductTableModel(){
      datos.add(new FilaCotizacion(false,  1, "Lápiz ", "Mongol", "M", BigDecimal.ZERO, 0, 10));
    datos.add(new FilaCotizacion(false,  2, "marcador ", "sharpie", "M", BigDecimal.ZERO, 0, 10));
    datos.add(new FilaCotizacion(false,  3, "Lapicero ", "bic", "M", BigDecimal.ZERO, 0, 10));
    datos.add(new FilaCotizacion(false,  4, "colores ", "Mongol", "M", BigDecimal.ZERO, 0, 10));
    datos.add(new FilaCotizacion(false,  5, "juego reglas ", "Mongol", "M", BigDecimal.ZERO, 0, 10));
    datos.add(new FilaCotizacion(false,  6, "pinta dedos ", "Sharpie", "M", BigDecimal.ZERO, 0, 10));

  }

  @Override
  public int getRowCount() {
    return datos.size();
  }

  @Override
  public String getColumnName(int column) {
    return columnas[column];
  }

  @Override
  public Class<?> getColumnClass(int columnIndex) {
    return switch(columnIndex){
      case 0 -> Boolean.class;
      case 5 -> BigDecimal.class;
      case 1,6,7 -> Integer.class;
      default -> String.class;
    };

  }

  @Override
  public boolean isCellEditable(int rowIndex, int columnIndex) {
    return columnIndex == 0;
  }

  @Override
  public int getColumnCount() {
    return columnas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    var object = datos.get(rowIndex);
    return switch (columnIndex){
      case 0 -> object.seleccionado;
      case 1 -> object.id;
      case 2 -> object.nombre;
      case 3 -> object.marca;
      case 4 -> object.medida;
      case 5 -> object.precio;
      case 6 -> object.reserva;
      case 7 -> object.stock;
      default -> null;
    };
  }

  @Override
  public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    if (columnIndex == 0 && aValue instanceof Boolean) {
      FilaCotizacion fila = datos.get(rowIndex);
      fila.seleccionado = (Boolean) aValue;

      // Avisar a la tabla que este dato cambió para que se repinte
      fireTableCellUpdated(rowIndex, columnIndex);
    }
  }

  private static class FilaCotizacion {
    boolean seleccionado;
    int id;
    String nombre;
    String marca;
    String medida;
    BigDecimal precio;
    int reserva;
    int stock;

    public FilaCotizacion(boolean seleccionado, int id, String nombre, String marca, String medida, BigDecimal precio, int reserva, int stock) {
      this.seleccionado = seleccionado;
      this.id = id;
      this.nombre = nombre;
      this.marca = marca;
      this.medida = medida;
      this.precio = precio;
      this.reserva = reserva;
      this.stock = stock;
    }
  }
}
