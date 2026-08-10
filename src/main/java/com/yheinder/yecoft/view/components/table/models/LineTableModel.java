package com.yheinder.yecoft.view.components.table.models;

import com.yheinder.yecoft.dto.DeleteLineDTO;
import com.yheinder.yecoft.dto.DeleteLineRowDTO;
import com.yheinder.yecoft.dto.LineProductDTO;
import com.yheinder.yecoft.dto.NotificationDTO;
import com.yheinder.yecoft.event.EventBus;
import raven.toast.Notifications;

import javax.swing.JButton;
import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class LineTableModel extends AbstractTableModel {
  private final String[] columnas = {"ID","Nombre","Cantidad",  "Precio Unitario", "Precio Total", "quitar"};

  private final List<LineProductDTO> lines = new ArrayList<>();

  public LineTableModel(){

  }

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
      case 0 -> line.idProduct();
      case 1 -> line.productName();
      case 2 -> line.quantity();
      case 3 -> line.price();
      case 4 -> (line.price().multiply(BigDecimal.valueOf(line.quantity())));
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
      if(current.idProduct().equals(line.idProduct())){
        int index = lines.indexOf(current);
        LineProductDTO oldLine= lines.get(index);
        LineProductDTO newLine =new LineProductDTO(
          line.idProduct(),
          line.productName(),
          line.idBrand(),
          line.brandName(),
          oldLine.quantity() + line.quantity(),
          line.price()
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

  public void deleteRow(DeleteLineRowDTO line){
    int index = line.row();
    LineProductDTO lineToDelete = lines.get(index);
    int quantityToSubtract = lineToDelete.quantity();
    BigDecimal priceToSubtract = lineToDelete.price().multiply(BigDecimal.valueOf(lineToDelete.quantity()));

    DeleteLineDTO deleteLine = new DeleteLineDTO(
      quantityToSubtract,
      priceToSubtract
    );
    EventBus.publish(deleteLine);

    lines.remove(index);
    fireTableRowsDeleted(index,index);

    EventBus.publish(new NotificationDTO("Producto Eliminado de la Cotización",Notifications.Type.WARNING));
  }

  public List<LineProductDTO> getLines() {
    return lines;
  }

  public void refreshData(){
    lines.clear();
  }
}
