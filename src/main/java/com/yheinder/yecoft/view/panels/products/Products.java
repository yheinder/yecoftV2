package com.yheinder.yecoft.view.panels.products;

import com.yheinder.yecoft.controller.ProductController;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.view.components.table.models.ProductCostTableModel;
import net.miginfocom.swing.MigLayout;
import com.yheinder.yecoft.view.components.table.panel.ProductTablePanel;

import javax.swing.JPanel;
import java.util.List;

public class Products extends JPanel {
  public Products(ProductController productController) {
    this.productController = productController;
    init();
  }

  private void init(){
    setLayout(new MigLayout("fill, insets 0","","[][95%]"));

    productsTable = new ProductTablePanel(false, new ProductCostTableModel());

    filterAndAction = new FilterAndActionPanel(productsTable.getProductTable());

    add(filterAndAction,"grow, wrap");
    add(productsTable,"grow");

  }

  public void setDataTable(List<ProductDTO> list){
    productsTable.getModel().setDatos(list);
  }


  //--------//
  private final ProductController productController;
  private FilterAndActionPanel filterAndAction;
  private ProductTablePanel productsTable;
}
