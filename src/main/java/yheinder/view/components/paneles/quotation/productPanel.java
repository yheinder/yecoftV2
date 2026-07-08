package yheinder.view.components.paneles.quotation;

import javax.swing.JTabbedPane;

public class productPanel extends JTabbedPane {
  public productPanel(){
    setTabPlacement(JTabbedPane.TOP);
    setTabLayoutPolicy(JTabbedPane.WRAP_TAB_LAYOUT);

    mainPanel = new mainPanel();
    productLinePanel = new scrollLinePanel();

    add("Cotización",mainPanel);
    add("Productos", productLinePanel);

    setSelectedIndex(0);
  }
  private final mainPanel mainPanel;
  private final scrollLinePanel productLinePanel;
}
