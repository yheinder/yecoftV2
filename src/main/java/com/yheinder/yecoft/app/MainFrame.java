package com.yheinder.yecoft.app;

import com.yheinder.yecoft.controller.MainController;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.*;

public class MainFrame extends JFrame{
  private final MainForm ventana;
  private JPanel glassPane;

  public MainFrame(){
    setTitle("Inicial");
    Toolkit toolkit= Toolkit.getDefaultToolkit();
    Dimension size= toolkit.getScreenSize();
    this.setSize((int)(size.getWidth()*0.9),(int)(size.getHeight()*0.65));
    this.setLocationRelativeTo(null);
    this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    MainController mainController = new MainController();

    ventana = mainController.getMainForm();

    setContentPane(ventana);

    initGlassPane();

    mainController.loadInitialForm();
    mainController.setNotifications(this);
  }

  public void initGlassPane(){
    glassPane = new JPanel(){
      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(0, 0, 0, 120)); // Fondo oscuro semitransparente
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
      }
    };
    glassPane.setOpaque(false);
    this.setGlassPane(glassPane);
  }

  public void showShadow(){
    glassPane.setVisible(true);
  }

  public void hideShadow(){
    glassPane.setVisible(false);
  }

}

