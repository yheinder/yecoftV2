package yheinder.view.components.paneles.cotizacion;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import yheinder.view.components.models.quotationTableModel;

/**
 *
 */
public class scrollTablePanel extends JScrollPane {
  public scrollTablePanel(){
    setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

    model = new quotationTableModel();

    productTable = new JTable();
    productTable.setModel(model);

    setViewportView(productTable);
  }

  private final JTable productTable;
  private final quotationTableModel model;
}
