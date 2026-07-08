package yheinder.view.components.paneles.cotizacion;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.components.FlatTriStateCheckBox;
import yheinder.view.components.models.quotationTableModel;
import yheinder.view.components.renders.customHeaderRenderer;
import java.math.BigDecimal;


/**
 *
 */
public class scrollTablePanel extends JScrollPane {
  public scrollTablePanel(){
    setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    init();

    setViewportView(productTable);
  }

  private void init(){
    model = new quotationTableModel();

    productTable = new JTable(model);
    productTable.setAutoCreateRowSorter(false);
    productTable.getTableHeader().setReorderingAllowed(false);

    // 1. Asignar el renderer personalizado a la columna deseada
    TableColumn column = productTable.getColumnModel().getColumn(0);
    customHeaderRenderer headerRenderer = new customHeaderRenderer(productTable,0);
    column.setHeaderRenderer(headerRenderer);
    column.setHeaderValue(FlatTriStateCheckBox.State.UNSELECTED);

    productTable.getTableHeader().putClientProperty(FlatClientProperties.STYLE,
      "separatorColor: $TableHeader.background"
    );

    TableColumnModel columnModel = productTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(30);
    columnModel.getColumn(1).setMaxWidth(30);
    columnModel.getColumn(2).setMinWidth(120);
    columnModel.getColumn(5).setMaxWidth(40);
    columnModel.getColumn(6).setMaxWidth(60);
    columnModel.getColumn(7).setMaxWidth(40);


    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
    DefaultTableCellRenderer leadingRenderer =  new DefaultTableCellRenderer();
    leadingRenderer.setHorizontalAlignment(SwingConstants.LEADING);

    productTable.setDefaultRenderer(Integer.class, centerRenderer);
    productTable.setDefaultRenderer(String.class, leadingRenderer);
    productTable.setDefaultRenderer(BigDecimal.class, centerRenderer);



  }

  public JTable getProductTable(){
    return productTable;
  }

  private JTable productTable;
  private quotationTableModel model;
}
