package com.yheinder.yecoft.view.components.fonts;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;

public class FontLoader {
  public static void loadMonserrat(){
    try {
      // Reemplaza con la ruta exacta a tu archivo de fuente en los recursos
      InputStream is = FontLoader.class.getResourceAsStream("/fonts/Montserrat-Regular.ttf");
      assert is != null;
      Font montserrat = Font.createFont(Font.TRUETYPE_FONT, is);

      // Registrar en el sistema de Java
      GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
      ge.registerFont(montserrat);
    } catch (Exception e) {
      e.printStackTrace();
      System.err.println("No se pudo cargar la fuente Montserrat, se usará la por defecto.");
    }
  }
}
