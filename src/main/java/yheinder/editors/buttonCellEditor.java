package yheinder.editors;

import yheinder.view.components.renders.buttonCellRenderer;

import javax.swing.AbstractCellEditor;
import javax.swing.JPanel;
import javax.swing.JTable;

import javax.swing.table.TableCellEditor;
import java.awt.Component;
import java.awt.event.ActionEvent;

public class buttonCellEditor extends AbstractCellEditor implements TableCellEditor {
  private final JPanel deleteButtonPanel;
  //private final JTable table;
  private int filaModeloActual;

  public buttonCellEditor() {


    this.deleteButtonPanel = new buttonCellRenderer();

    // Configurar la acción de eliminar al hacer clic real
    ((buttonCellRenderer) this.deleteButtonPanel).getBoton().addActionListener((ActionEvent e) -> {

      fireEditingStopped();

      eliminarFila(filaModeloActual);
    });
  }

  private void eliminarFila(int filaModelo) {
    // TODO: Conecta esto con tu quotationTableModel cuando manejes los datos reales.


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
