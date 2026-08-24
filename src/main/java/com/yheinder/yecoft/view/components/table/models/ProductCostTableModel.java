package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.UpdateProductDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.ProductUpdatedEvent;

import java.math.BigDecimal;
import java.util.Collections;

public class ProductCostTableModel extends ProductTableModel{
  public ProductCostTableModel() {
    super();
    EventBus.subscribe(ProductUpdatedEvent.class, this::updateProductInMem);
  }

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

  @Override
  public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    Collections.fill(seleccionado,false);
    if (columnIndex == 0 && aValue instanceof Boolean check) {
      seleccionado.set(rowIndex,check);
      fireTableDataChanged();
    }
  }

  public void updateProductInMem(ProductUpdatedEvent ue){
    System.out.println("IMPRIMIENDO DESDE MODELO");
    UpdateProductDTO up = ue.updateProduct();
    for (int i = 0; i < datos.size(); i++){
      ProductDTO p = datos.get(i);
      if(p.idProduct() == up.idProduct()){
        ProductDTO updateProduct = new ProductDTO(
          p.idProduct(),
          p.productName(),
          p.brandId(),
          p.brandName(),
          p.measurementUnit(),
          up.cost(),
          up.price(),
          up.reservedQuantity(),
          up.quantity()
        );
        seleccionado.set(i, false);
        datos.set(i, updateProduct);
        fireTableRowsUpdated(i,i);
        break;
      }
    }
  }
}
