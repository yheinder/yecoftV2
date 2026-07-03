package yheinder.view.components.paneles.cotizacion;

import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;

public class mainPanel extends JPanel {
  public mainPanel(){
    setLayout(new MigLayout("fill","[75%][25%]"));

    tableAndFilter = new tableAndFilterPanel();
    dataPanel = new dataPanel();

    add(tableAndFilter,"grow");
    add(dataPanel,"grow");

  }

  private final tableAndFilterPanel tableAndFilter;
  private final dataPanel dataPanel;
}
