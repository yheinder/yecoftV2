package com.yheinder.yecoft.view.components.table.renders;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.components.FlatTriStateCheckBox;
import com.formdev.flatlaf.util.UIScale;

import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.TableCellRenderer;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;


public class CustomHeaderRenderer extends FlatTriStateCheckBox implements TableCellRenderer {
  public CustomHeaderRenderer(JTable table, int i) {
    this.table= table;
    this.column=i;

    init();
  }

  public void init(){
    setHorizontalAlignment(SwingConstants.CENTER);
    putClientProperty(FlatClientProperties.STYLE,
      "background: $Table.background;"
    );

    table.getTableHeader().addMouseListener(new MouseAdapter() {
      @Override
      public void mousePressed(MouseEvent me) {
        if (SwingUtilities.isLeftMouseButton(me)) {
          int col = table.columnAtPoint(me.getPoint());

          if (col == column) {
            var header = table.getTableHeader().getColumnModel().getColumn(0);
            if (header.getHeaderValue() == State.SELECTED){
              header.setHeaderValue(State.UNSELECTED);
              selectedTableRow(false);
            }else{
              header.setHeaderValue(State.SELECTED);
              selectedTableRow(true);
            }
          }
        }
      }
    });
    table.getModel().addTableModelListener((tme) -> {
      if (tme.getColumn() == 0) {
        checkRow();
      }
    });

  }

  private void checkRow() {
    boolean initValue = table.getRowCount() != 0 && (boolean) table.getValueAt(0, column);
    for (int i = 1; i < table.getRowCount(); i++) {
      boolean v = (boolean) table.getValueAt(i, column);
      if (initValue != v) {
        putClientProperty(FlatClientProperties.SELECTED_STATE, FlatClientProperties.SELECTED_STATE_INDETERMINATE);
        table.getTableHeader().repaint();
        return;
      }
    }
    putClientProperty(FlatClientProperties.SELECTED_STATE, null);
    setSelected(initValue);
    table.getTableHeader().repaint();
  }

  private void selectedTableRow(boolean selected) {
    for (int i = 0; i < table.getRowCount(); i++) {
      table.setValueAt(selected, i, column);
    }
  }

  @Override
  public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
    // Asignar el estado actual almacenado en el valor de la columna
    if (value instanceof FlatTriStateCheckBox.State) {
      setState((FlatTriStateCheckBox.State) value);
    } else if (value instanceof Boolean) {
      setState((Boolean) value ? State.SELECTED : State.UNSELECTED);
    }
    return this;
  }

  @Override
  protected void paintComponent(Graphics g) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setColor(UIManager.getColor("TableHeader.bottomSeparatorColor"));
    float size = UIScale.scale(1f);
    g2.fill(new Rectangle2D.Float(0,getHeight()-size,getWidth(),size));
    g2.dispose();
    super.paintComponent(g);
  }

  private final JTable table;
  private final int column;
}
