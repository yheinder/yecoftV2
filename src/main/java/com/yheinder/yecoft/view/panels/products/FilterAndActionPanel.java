package com.yheinder.yecoft.view.panels.products;

import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.CreateProductRequestedEvent;
import com.yheinder.yecoft.event.events.EditProductRequestedEvent;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.view.components.table.models.ProductTableModel;
import net.miginfocom.swing.MigLayout;
import com.yheinder.yecoft.view.components.common.TxtFieldSearch;
import raven.toast.Notifications;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import java.util.List;


public class FilterAndActionPanel extends JPanel {
  public FilterAndActionPanel(JTable table) {
    this.table = table;
    init();
  }

  private void init(){
    setLayout(new MigLayout("fill"));

    tfFilter = new TxtFieldSearch(table);
    tfFilter.setFiltro(2,3);


    addProduct = new JButton("Nuevo");
    addProduct.addActionListener(_ -> EventBus.publish(new CreateProductRequestedEvent()));

    editProduct = new JButton("Editar");
    editProduct.addActionListener(_-> editClicked());

    add(tfFilter);
    add(addProduct,"pushx, align right");
    add(editProduct);
  }

  private void editClicked(){
    ProductTableModel model = (ProductTableModel) table.getModel();
    List<ProductDTO> datos = model.getDatos();
    List<Boolean> seleccionados = model.getSeleccionado();
    ProductDTO selectedProduct = null;

    for (int i = 0; i < seleccionados.size(); i++) {
      if (Boolean.TRUE.equals(seleccionados.get(i))) {
        selectedProduct = datos.get(i);
        break;
      }
    }

    if (selectedProduct != null){
      EventBus.publish(new EditProductRequestedEvent(selectedProduct));
    }else{
      EventBus.publish(new NotificationSentEvent(
        "Por favor, seleccione un producto marcando el casilla de la primera columna.",
        Notifications.Type.WARNING
      ));
    }

  }


  //---------//
  private final JTable table;
  private TxtFieldSearch tfFilter;
  private JButton addProduct, editProduct;
}
