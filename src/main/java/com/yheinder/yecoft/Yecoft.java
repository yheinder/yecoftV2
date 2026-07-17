package com.yheinder.yecoft;

import com.formdev.flatlaf.FlatDarculaLaf;
import com.formdev.flatlaf.FlatLaf;
import com.yheinder.yecoft.app.MainFrame;
import com.yheinder.yecoft.view.components.fonts.FontLoader;

import java.awt.ComponentOrientation;
import java.awt.Font;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;


public class Yecoft {
  public static void main(String[] args){
    FontLoader.loadMonserrat();
    UIManager.put("defaultFont", new Font("Monserrat",Font.PLAIN,13));
    FlatLaf.registerCustomDefaultsSource("themes");
    FlatDarculaLaf.setup();

    SwingUtilities.invokeLater(()->{
      MainFrame a = new MainFrame();
      a.applyComponentOrientation(ComponentOrientation.LEFT_TO_RIGHT);
      a.setVisible(true);
    });
  }
}