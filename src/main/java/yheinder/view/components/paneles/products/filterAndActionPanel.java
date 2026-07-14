package yheinder.view.components.paneles.products;

import net.miginfocom.swing.MigLayout;
import yheinder.view.components.individuals.txtFieldSearch;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;


public class filterAndActionPanel extends JPanel {
  public filterAndActionPanel(JTable table) {
    this.table = table;
    init();
  }

  private void init(){
    setLayout(new MigLayout("fill"));

    tf_filter = new txtFieldSearch(table);

    addProduct = new JButton("Nuevo");
    editProduct = new JButton("Editar");

    add(tf_filter);
    add(addProduct,"pushx, align right");
    add(editProduct);
  }


  //---------//
  private final JTable table;
  private txtFieldSearch tf_filter;
  private JButton addProduct, editProduct;
}
