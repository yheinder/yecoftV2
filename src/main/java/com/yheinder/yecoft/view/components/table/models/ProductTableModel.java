package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.dto.ProductDTO;
import lombok.Getter;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
public class ProductTableModel extends AbstractTableModel {
  protected final String[] columnas={"Select","ID","Nombre", "Marca", "Medida",
    "Precio","Reserva", "Stock" };
  protected final List<ProductDTO> datos = new ArrayList<>();
  protected List<Boolean> seleccionado = new ArrayList<>();

  public ProductTableModel(){}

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
    if (columnIndex == 0){
      return seleccionado.get(rowIndex);
    }

    ProductDTO product = datos.get(rowIndex);
    return switch (columnIndex){
      case 1 -> product.idProduct();
      case 2 -> product.productName();
      case 3 -> product.brandName();
      case 4 -> product.measurementUnit();
      case 5 -> product.price();
      case 6 -> product.reservedQuantity();
      case 7 -> product.quantity();
      default -> null;
    };
  }

  @Override
  public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    if (columnIndex == 0 && aValue instanceof Boolean check) {
      seleccionado.set(rowIndex,check);
      fireTableCellUpdated(rowIndex, columnIndex);
    }
  }

  public ProductDTO getRow(int row){
    return datos.get(row);
  }
}
