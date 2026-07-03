package yheinder.view.components.paneles.cotizacion;

import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JPanel;



public class cotizar extends JPanel {
  public cotizar(){
    setLayout(new MigLayout("fill","[fill]","[95%][fill]"));

    productPanel productPanel = new productPanel();

    JPanel panelBotones = new JPanel(new MigLayout("align right"));

    panelBotones.add(new JButton("Generar Cotización"));

    add(productPanel, "grow, wrap");
    add(panelBotones, "grow");

  }
}
