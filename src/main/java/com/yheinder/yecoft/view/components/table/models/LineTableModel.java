package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.event.events.LineDeletedEvent;
import com.yheinder.yecoft.event.events.LineRowDeletedEvent;
import com.yheinder.yecoft.dto.LineProductDTO;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.EventBus;
import lombok.Getter;
import raven.toast.Notifications;

import javax.swing.JButton;
import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class LineTableModel extends AbstractTableModel {
  private final String[] columnas = {"ID","Nombre","Cantidad",  "Precio Unitario", "Precio Total", "quitar"};

  @Getter
  private final List<LineProductDTO> lines = new ArrayList<>();

  public LineTableModel(){}

  @Override
  public int getRowCount() {
    return lines.size();
  }

  @Override
  public int getColumnCount() {
    return columnas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    LineProductDTO line=lines.get(rowIndex);
    return switch (columnIndex){
      case 0 -> line.getIdProduct();
      case 1 -> line.getProductName();
      case 2 -> line.getQuantity();
      case 3 -> line.getPrice();
      case 4 -> (line.getPrice().multiply(BigDecimal.valueOf(line.getQuantity())));
      default -> null;
    };
  }

  @Override
  public String getColumnName(int column) {
    return columnas[column];
  }

  @Override
  public boolean isCellEditable(int rowIndex, int columnIndex) {
    return columnIndex == 2 || columnIndex ==3 ||columnIndex == 5;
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

  public void addRow(LineProductDTO line){
    for (LineProductDTO current : lines){
      if(current.getIdProduct().equals(line.getIdProduct())){
        int index = lines.indexOf(current);
        LineProductDTO oldLine= lines.get(index);
        LineProductDTO newLine =new LineProductDTO(
          line.getIdProduct(),
          line.getProductName(),
          line.getIdBrand(),
          line.getBrandName(),
          oldLine.getQuantity() + line.getQuantity(),
          line.getPrice()
        );
        lines.set(index, newLine);
        fireTableRowsUpdated(index,index);
        return;
      }
    }
    lines.add(line);
    int lastIndex = lines.size() - 1;
    fireTableRowsInserted(lastIndex, lastIndex);
  }

  public void deleteRow(LineRowDeletedEvent line){
    int index = line.row();
    LineProductDTO lineToDelete = lines.get(index);
    int quantityToSubtract = lineToDelete.getQuantity();
    BigDecimal priceToSubtract = lineToDelete.getPrice().multiply(BigDecimal.valueOf(lineToDelete.getQuantity()));

    LineDeletedEvent deleteLine = new LineDeletedEvent(
      quantityToSubtract,
      priceToSubtract
    );
    EventBus.publish(deleteLine);

    lines.remove(index);
    fireTableRowsDeleted(index,index);

    EventBus.publish(new NotificationSentEvent("Producto Eliminado de la Cotización",Notifications.Type.WARNING));
  }

  public void refreshData(){
    lines.clear();
    fireTableDataChanged();
  }
}
