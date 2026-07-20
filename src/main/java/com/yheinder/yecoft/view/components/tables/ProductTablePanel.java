package com.yheinder.yecoft.view.components.tables;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import com.formdev.flatlaf.extras.components.FlatTriStateCheckBox;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.view.components.models.ProductTableModel;
import com.yheinder.yecoft.view.components.renders.CustomHeaderRenderer;
import java.math.BigDecimal;
import java.util.List;


/**
 *
 */
public class ProductTablePanel extends JScrollPane {
  public ProductTablePanel(){
    setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    productTable = new JTable();
    productTable.setModel(new ProductTableModel());
    init();

    setViewportView(productTable);
  }

  public ProductTablePanel(int col){
    ProductTableModel modelo = new ProductTableModel(){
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
    CustomHeaderRenderer headerRenderer = new CustomHeaderRenderer(productTable,0);
    column.setHeaderRenderer(headerRenderer);
    column.setHeaderValue(FlatTriStateCheckBox.State.UNSELECTED);


    TableColumnModel columnModel = productTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(30);
    columnModel.getColumn(1).setMaxWidth(50);
    columnModel.getColumn(2).setMinWidth(120);
    columnModel.getColumn(5).setMaxWidth(70);
    columnModel.getColumn(6).setMaxWidth(60);
    columnModel.getColumn(7).setMaxWidth(60);


    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
    DefaultTableCellRenderer leadingRenderer =  new DefaultTableCellRenderer();
    leadingRenderer.setHorizontalAlignment(SwingConstants.LEADING);

    productTable.setDefaultRenderer(Integer.class, centerRenderer);
    productTable.setDefaultRenderer(String.class, leadingRenderer);
    productTable.setDefaultRenderer(BigDecimal.class, centerRenderer);
  }

  public ProductTableModel getModel(){
    return (ProductTableModel) productTable.getModel();
  }

  public void setData(List<ProductDTO> list){
    getModel().setDatos(list);
  }

  public JTable getProductTable(){
    return productTable;
  }

  private final JTable productTable;
  //private ProductTableModel model;
}
