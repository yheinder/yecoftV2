package yheinder.view.components.paneles.cotizacion;

import yheinder.editors.buttonCellEditor;
import yheinder.view.components.models.LineTableModel;
import yheinder.view.components.renders.buttonCellRenderer;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.math.BigDecimal;

public class scrollLinePanel extends JScrollPane {
  public scrollLinePanel(){
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    init();

    setViewportView(lineTable);
  }

  private void init(){
    lineTable = new JTable(new LineTableModel());
    lineTable.setAutoCreateRowSorter(false);
    lineTable.getTableHeader().setReorderingAllowed(false);
    lineTable.setRowHeight(35);

    TableColumnModel columnModel = lineTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(30);
    columnModel.getColumn(1).setMinWidth(120);
    columnModel.getColumn(2).setMaxWidth(80);
    columnModel.getColumn(3).setMinWidth(100);
    columnModel.getColumn(3).setMaxWidth(110);
    columnModel.getColumn(4).setMaxWidth(120);
    columnModel.getColumn(5).setMinWidth(120);
    columnModel.getColumn(5).setMaxWidth(120);

    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

    lineTable.setDefaultRenderer(Integer.class, centerRenderer);
    lineTable.setDefaultRenderer(String.class,centerRenderer);
    lineTable.setDefaultRenderer(BigDecimal.class,centerRenderer);

    lineTable.getColumnModel().getColumn(5).setCellRenderer(new buttonCellRenderer());
    lineTable.getColumnModel().getColumn(5).setCellEditor(new buttonCellEditor());

  }

  private JTable lineTable;
}
