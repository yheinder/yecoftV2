package com.yheinder.yecoft;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatLaf;
import com.yheinder.yecoft.app.MainFrame;
import com.yheinder.yecoft.util.ui.FontLoader;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.Font;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.SwingUtilities;
import javax.swing.UIDefaults;
import javax.swing.UIManager;


public class Yecoft {
  public static void main(String[] args){
    FontLoader.loadMonserrat();
    UIManager.put("defaultFont", new Font("Monserrat",Font.PLAIN,13));

    UIDefaults.ActiveValue alternateRowColor = table -> {
      Color background = UIManager.getColor("Table.background");
      return background != null ? background.brighter() : null;
    };

    UIManager.put("Table.alternateRowColor", alternateRowColor);

    FlatLaf.registerCustomDefaultsSource("themes");
    FlatDarculaLaf.setup();

    Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);

    SwingUtilities.invokeLater(()->{
      MainFrame a = new MainFrame();
      a.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
      a.setVisible(true);
    });
  }
}