package yheinder.view.components.paneles.quotation;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import net.miginfocom.swing.MigLayout;
import yheinder.filters.tableFilters;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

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
    tf_filterName = new JTextField(10);
    eraseFilter = new JButton("Borrar Filtros");

    tf_filterName.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar");
    tf_filterName.putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON,new FlatSVGIcon("icons/search.svg",0.25f)
      .setColorFilter(new FlatSVGIcon.ColorFilter(_-> UIManager.getColor("Component.accentColor").brighter())));

    tf_filterName.getDocument().addDocumentListener(new DocumentListener() {
      @Override
      public void insertUpdate(DocumentEvent e) { agregarFiltro(); }

      @Override
      public void removeUpdate(DocumentEvent e) { agregarFiltro(); }

      @Override
      public void changedUpdate(DocumentEvent e) { agregarFiltro(); }

      private void agregarFiltro(){
        tableFilters.filterTwoColumns(table,tf_filterName.getText(),2,3);
      }
    });
  }

  //-------VARIABLES-------//
  private final JTable table;
  private JTextField tf_filterName;
  private JButton eraseFilter;
}
