package com.yheinder.yecoft.view.components.editors;

import com.yheinder.yecoft.view.components.renders.ButtonCellRenderer;

import javax.swing.AbstractCellEditor;
import javax.swing.JPanel;
import javax.swing.JTable;

import javax.swing.table.TableCellEditor;
import java.awt.Component;


public class ButtonCellEditor extends AbstractCellEditor implements TableCellEditor {
  private final JPanel deleteButtonPanel;
  //private final JTable table;
  private int filaModeloActual;

  public ButtonCellEditor() {


    this.deleteButtonPanel = new ButtonCellRenderer();

    // Configurar la acción de eliminar al hacer clic real
    ((ButtonCellRenderer) this.deleteButtonPanel).getBoton().addActionListener(_ -> {

      fireEditingStopped();

      eliminarFila(filaModeloActual);
    });
  }

  private void eliminarFila(int filaModelo) {
    // TODO: Conecta esto con tu ProductTableModel cuando manejes los datos reales.


    System.out.println("Fila eliminada exitosamente desde el modelo: " + filaModelo);
  }

  @Override
  public Component getTableCellEditorComponent(JTable table, Object value,
                                               boolean isSelected, int row, int column) {
    this.filaModeloActual = table.convertRowIndexToModel(row);

    if (table.isRowSelected(row)) {
      deleteButtonPanel.setBackground(table.getSelectionBackground());
    } else {
      deleteButtonPanel.setBackground(table.getBackground());
    }

    return deleteButtonPanel;
  }

  @Override
  public Object getCellEditorValue() {

    return null;
  }
}
