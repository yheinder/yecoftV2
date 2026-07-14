package yheinder.view.components.paneles.products;

import net.miginfocom.swing.MigLayout;
import yheinder.view.components.tables.productTablePanel;

import javax.swing.JPanel;

public class products extends JPanel {
  public products() {
    init();
  }

  private void init(){
    setLayout(new MigLayout("fill, insets 0","","[][95%]"));

    productsTable = new productTablePanel(0);

    filterAndAction = new filterAndActionPanel(productsTable.getProductTable());

    add(filterAndAction,"grow, wrap");
    add(productsTable,"grow");

  }


  //--------//
  private filterAndActionPanel filterAndAction;
  private productTablePanel productsTable;
}
