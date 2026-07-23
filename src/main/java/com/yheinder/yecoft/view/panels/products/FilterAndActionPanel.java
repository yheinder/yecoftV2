package com.yheinder.yecoft.view.panels.products;

import com.yheinder.yecoft.util.ModalManager;
import com.yheinder.yecoft.view.panels.modals.EditProduct;
import net.miginfocom.swing.MigLayout;
import com.yheinder.yecoft.view.components.individuals.TxtFieldSearch;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;


public class FilterAndActionPanel extends JPanel {
  public FilterAndActionPanel(JTable table) {
    this.table = table;
    init();
  }

  private void init(){
    setLayout(new MigLayout("fill"));

    tf_filter = new TxtFieldSearch(table);

    addProduct = new JButton("Nuevo");
    editProduct = new JButton("Editar");
    editProduct.addActionListener(_-> ModalManager.showModal(this, "Editar Producto",new EditProduct()));

    add(tf_filter);
    add(addProduct,"pushx, align right");
    add(editProduct);
  }


  //---------//
  private final JTable table;
  private TxtFieldSearch tf_filter;
  private JButton addProduct, editProduct;
}
