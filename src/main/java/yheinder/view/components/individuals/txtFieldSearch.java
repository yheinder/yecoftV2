package yheinder.view.components.individuals;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import yheinder.filters.tableFilters;

import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class txtFieldSearch extends JTextField {
  public txtFieldSearch(JTable table) {
    setColumns(12);

    init(table);
  }

  private void init(JTable table){
    putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,"Buscar");

    putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, new FlatSVGIcon("icons/search.svg",0.25f)
      .setColorFilter(new FlatSVGIcon.ColorFilter(_-> UIManager.getColor("Component.accentColor").brighter())));

    this.getDocument().addDocumentListener(new DocumentListener() {
      @Override
      public void insertUpdate(DocumentEvent e) { agregarFiltro(); }
      @Override
      public void removeUpdate(DocumentEvent e) { agregarFiltro(); }
      @Override
      public void changedUpdate(DocumentEvent e) { agregarFiltro(); }
      private void agregarFiltro(){
        tableFilters.filterTwoColumns(table,getText(),2,3);
      }

    });
  }
}
