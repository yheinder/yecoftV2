package yheinder.view.components.models;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;

public class quotationTableModel extends AbstractTableModel {
  private final String[] columnas={"Select","ID","Nombre", "Marca", "Medida",
    "Precio","Reserva", "Stock" };

  @Override
  public int getRowCount() {
    return 10;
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
  public int getColumnCount() {
    return columnas.length;
  }

  @Override
  public Object getValueAt(int rowIndex, int columnIndex) {
    return null;
  }
}
