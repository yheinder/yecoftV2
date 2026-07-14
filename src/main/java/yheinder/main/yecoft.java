package yheinder.main;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatLaf;
import yheinder.fonts.fontLoader;

import java.awt.ComponentOrientation;
import java.awt.Font;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public class yecoft {
  public static void main(String[] args){
    fontLoader.loadMonserrat();
    UIManager.put("defaultFont", new Font("Monserrat",Font.PLAIN,13));
    FlatLaf.registerCustomDefaultsSource("themes");
    FlatDarculaLaf.setup();

    SwingUtilities.invokeLater(()->{
      mainFrame a = new mainFrame();
      a.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
      a.setVisible(true);
    });
  }
}