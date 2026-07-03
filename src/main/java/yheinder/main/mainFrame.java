package yheinder.main;

import yheinder.view.components.raven.MainForm;
import yheinder.view.components.raven.menu.FormTarget;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import java.awt.*;

public class mainFrame extends JFrame implements FormTarget {
  private final MainForm ventana;

  public mainFrame(){
    setTitle("Inicial");
    Toolkit toolkit= Toolkit.getDefaultToolkit();
    Dimension size= toolkit.getScreenSize();
    this.setSize((int)(size.getWidth()*0.9),(int)(size.getHeight()*0.65));
    this.setLocationRelativeTo(null);
    this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    ventana = new MainForm(this);

    setContentPane(ventana);
  }


  @Override
  public void changeForm(Component com) {
    com.applyComponentOrientation(this.getComponentOrientation());
    this.ventana.showForm(com);
  }
}

