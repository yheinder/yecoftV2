package yheinder.main;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatLaf;
import java.awt.ComponentOrientation;




import javax.swing.SwingUtilities;


public class main {
  public static void main(String[] args){
    FlatLaf.registerCustomDefaultsSource("themes");
    FlatDarculaLaf.setup();

    SwingUtilities.invokeLater(()->{
      mainFrame a = new mainFrame();
      a.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
      a.setVisible(true);
    });
  }
}