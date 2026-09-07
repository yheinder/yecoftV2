package com.yheinder.yecoft.view.components.table.editors;

import com.yheinder.yecoft.event.events.LineRowDeletedEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.view.components.table.renders.DeleteButtonRender;

import javax.swing.AbstractCellEditor;
import javax.swing.JPanel;
import javax.swing.JTable;

import javax.swing.table.TableCellEditor;
import java.awt.Component;


public class DeleteButtonEditor extends AbstractCellEditor implements TableCellEditor {
  private final JPanel deleteButtonPanel;
  private int filaModeloActual;

  public DeleteButtonEditor() {

    this.deleteButtonPanel = new DeleteButtonRender();

    ((DeleteButtonRender) this.deleteButtonPanel).getBoton().addActionListener(_ -> {
      fireEditingStopped();

      eliminarFila(filaModeloActual);
    });
  }

  private void eliminarFila(int filaModelo) {
    EventBus.publish(new LineRowDeletedEvent(filaModelo));
  }

  @Override
  public Component getTableCellEditorComponent(JTable table, Object value,
                                               boolean isSelected, int row, int column) {
    this.filaModeloActual = table.convertRowIndexToModel(row);

    if (table.isRowSelected(row)) {
      deleteButtonPanel.setBackground(table.getSelectionBackground());
    } else {
      if (row % 2 == 0) {
        deleteButtonPanel.setBackground(table.getBackground());
      } else {
        deleteButtonPanel.setBackground(table.getBackground().brighter());
      }
    }


    return deleteButtonPanel;
  }

  @Override
  public Object getCellEditorValue() {
    return null;
  }
}
