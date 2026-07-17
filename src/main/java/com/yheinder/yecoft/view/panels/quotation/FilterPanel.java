package com.yheinder.yecoft.view.panels.quotation;

import net.miginfocom.swing.MigLayout;
import com.yheinder.yecoft.view.components.individuals.TxtFieldSearch;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;


/**
 * panel where the search fields will be located to filter by brand and product name
 */
public class FilterPanel extends JPanel {
  public FilterPanel(JTable table){
    setLayout(new MigLayout("fillx,insets n 0 n n"));
    this.table = table;
    init();
    add(tf_filterName);
    add(eraseFilter,"pushx, align right");
  }

  private void init(){
    tf_filterName = new TxtFieldSearch(table);
    eraseFilter = new JButton("Borrar Filtros");

  }

  //-------VARIABLES-------//
  private final JTable table;
  private TxtFieldSearch tf_filterName;
  private JButton eraseFilter;
}
