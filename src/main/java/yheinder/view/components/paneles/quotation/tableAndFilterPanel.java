package yheinder.view.components.paneles.quotation;

import net.miginfocom.swing.MigLayout;
import yheinder.view.components.tables.productTablePanel;

import javax.swing.JPanel;

public class tableAndFilterPanel extends JPanel {
  public tableAndFilterPanel(){
    setLayout(new MigLayout("fill","","[][90%]"));
    scrollPanel = new productTablePanel();
    filterPanel = new filterPanel(scrollPanel.getProductTable());

    add(filterPanel,"grow, wrap");
    add(scrollPanel,"grow");


  }
  private final filterPanel filterPanel;
  private final productTablePanel scrollPanel;
}
