package com.yheinder.yecoft.view.components.models;

import com.yheinder.yecoft.dto.ProductDTO;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductTableModel extends AbstractTableModel {
  private final String[] columnas={"Select","ID","Nombre", "Marca", "Medida",
    "Precio","Reserva", "Stock" };

  private final List<ProductDTO> datos = new ArrayList<>();
  private List<Boolean> seleccionado = new ArrayList<>();

  public ProductTableModel(){
  }
  public void setDatos(List<ProductDTO> list){
    datos.clear();
    datos.addAll(list);
    seleccionado = new ArrayList<>(Collections.nCopies(list.size(),false));
    fireTableDataChanged();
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
      case 0 -> seleccionado.get(rowIndex);
      case 1 -> object.idProduct();
      case 2 -> object.productName();
      case 3 -> object.brandName();
      case 4 -> object.measurementUnit();
      case 5 -> object.price();
      case 6 -> object.reservedQuantity();
      case 7 -> object.quantity();
      default -> null;
    };
  }

  @Override
  public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    if (columnIndex == 0 && aValue instanceof Boolean check) {
      seleccionado.set(rowIndex,check);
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
