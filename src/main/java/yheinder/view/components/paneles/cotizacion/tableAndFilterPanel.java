package yheinder.view.components.paneles.cotizacion;

import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;

public class tableAndFilterPanel extends JPanel {
  public tableAndFilterPanel(){
    setLayout(new MigLayout("fill","","[][90%]"));
    scrollPanel = new scrollTablePanel();
    filterPanel = new filterPanel(scrollPanel.getProductTable());

    add(filterPanel,"grow, wrap");
    add(scrollPanel,"grow");


  }
  private final filterPanel filterPanel;
  private final scrollTablePanel scrollPanel;
}
