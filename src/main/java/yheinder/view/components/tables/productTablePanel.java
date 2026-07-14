package yheinder.view.components.tables;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import com.formdev.flatlaf.extras.components.FlatTriStateCheckBox;
import yheinder.view.components.models.productTableModel;
import yheinder.view.components.renders.customHeaderRenderer;
import java.math.BigDecimal;


/**
 *
 */
public class productTablePanel extends JScrollPane {
  public productTablePanel(){
    setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    productTable = new JTable();
    productTable.setModel(new productTableModel());
    init();

    setViewportView(productTable);
  }

  public productTablePanel(int col){
    productTableModel modelo = new productTableModel(){
      @Override
      public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if(columnIndex == 0 && (Boolean)aValue){
          for(int i=0;i<getRowCount();i++){
            super.setValueAt(false,i,col);
          }
        }
        super.setValueAt(aValue, rowIndex, columnIndex);
      }
    };
    setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    productTable = new JTable(modelo);
    init();

    setViewportView(productTable);
  }

  private void init(){
    productTable.setAutoCreateRowSorter(false);
    productTable.getTableHeader().setReorderingAllowed(false);

    // 1. Asignar el renderer personalizado a la columna deseada
    TableColumn column = productTable.getColumnModel().getColumn(0);
    customHeaderRenderer headerRenderer = new customHeaderRenderer(productTable,0);
    column.setHeaderRenderer(headerRenderer);
    column.setHeaderValue(FlatTriStateCheckBox.State.UNSELECTED);


    TableColumnModel columnModel = productTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(30);
    columnModel.getColumn(1).setMaxWidth(50);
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

  private final JTable productTable;
  //private productTableModel model;
}
