package com.yheinder.yecoft.view.components.table.panel;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import com.formdev.flatlaf.extras.components.FlatTriStateCheckBox;
import com.yheinder.yecoft.dto.LineProductDTO;
import com.yheinder.yecoft.dto.NotificationDTO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.util.ui.ModalManager;
import com.yheinder.yecoft.view.components.table.models.ProductTableModel;
import com.yheinder.yecoft.view.components.table.renders.CustomHeaderRenderer;
import com.yheinder.yecoft.view.panels.modals.SplPriceAndQuantity;
import raven.toast.Notifications;

import java.math.BigDecimal;
import java.util.List;


/**
 *
 */
public class ProductTablePanel extends JScrollPane {
  public ProductTablePanel(boolean sender){
    this.isSender = sender;
    model = new ProductTableModel();
    setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    productTable = new JTable();
    productTable.setModel(model);
    init();

    if (isSender) initTableEvents();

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

  private void initTableEvents(){
    productTable.getDefaultEditor(Boolean.class).addCellEditorListener(new CellEditorListener() {
      @Override
      public void editingStopped(ChangeEvent e) {
        int row = productTable.getSelectedRow();
        int column = productTable.getSelectedColumn();

        if (column == 0 && Boolean.TRUE.equals(model.getValueAt(row,0))){
          SplPriceAndQuantity spcl = new SplPriceAndQuantity((int)productTable.getValueAt(row,6), (int)productTable.getValueAt(row,7));
          Object[] sp = getSpecialAndQuantity(spcl);

          if (sp[0] != null && (((Number) sp[0]).intValue() != 0)){
            LineProductDTO line = getLine(row, sp);
            EventBus.publish(line);
            EventBus.publish(new NotificationDTO("Producto agregado a la cotización", Notifications.Type.INFO));
            model.setValueAt(false,row,0);
          }else{
            model.setValueAt(false,row,0);
          }

        }
      }

      @Override
      public void editingCanceled(ChangeEvent e) {

      }
    });
  }

  private LineProductDTO getLine(int row, Object[] s){
    BigDecimal inputPrice = BigDecimal.valueOf(((Number) s[1]).doubleValue());

    ProductDTO product=model.getRow(row);
    return new LineProductDTO(
      product.idProduct(),
      product.productName(),
      product.brandId(),
      product.brandName(),
      Integer.valueOf(String.valueOf(s[0])),
      (inputPrice.compareTo(BigDecimal.ZERO) == 0) ? product.price() : inputPrice
    );
  }

  private Object[] getSpecialAndQuantity(SplPriceAndQuantity s){
    ModalManager.showModal(this, "Cantidad y Precio Especial", s);
    return s.getFields();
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

  private final boolean isSender;
  private final JTable productTable;
  private final ProductTableModel model;
}
