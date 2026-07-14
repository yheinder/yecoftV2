package yheinder.view.components.paneles.quotation;

import net.miginfocom.swing.MigLayout;
import yheinder.view.components.individuals.txtFieldSearch;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;


/**
 * panel where the search fields will be located to filter by brand and product name
 */
public class filterPanel extends JPanel {
  public filterPanel(JTable table){
    setLayout(new MigLayout("fillx,insets n 0 n n"));
    this.table = table;
    init();
    add(tf_filterName);
    add(eraseFilter,"pushx, align right");
  }

  private void init(){
    tf_filterName = new txtFieldSearch(table);
    eraseFilter = new JButton("Borrar Filtros");

  }

  //-------VARIABLES-------//
  private final JTable table;
  private txtFieldSearch tf_filterName;
  private JButton eraseFilter;
}
