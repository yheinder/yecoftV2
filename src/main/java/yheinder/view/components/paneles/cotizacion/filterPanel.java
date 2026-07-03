package yheinder.view.components.paneles.cotizacion;

import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * panel where the search fields will be located to filter by brand and product name
 */
public class filterPanel extends JPanel {
  public filterPanel(){
    setLayout(new MigLayout("fillx"));
    filterName = new JLabel("Filtrar Nombre");
    filterBrand = new JLabel("Filtrar Marca");
    tf_filterName = new JTextField(8);
    tf_filterBrand = new JTextField(8);
    eraseFilter = new JButton("Borrar Filtros");

    add(filterName);
    add(tf_filterName);
    add(filterBrand);
    add(tf_filterBrand);
    add(eraseFilter,"pushx, align right");
  }

  //-------VARIABLES-------//
  private final JLabel filterName;
  private final JLabel filterBrand;
  private final JTextField tf_filterName;
  private final JTextField tf_filterBrand;
  private final JButton eraseFilter;
}
