package com.yheinder.yecoft.app;

import com.yheinder.yecoft.controller.MainController;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import java.awt.*;

public class MainFrame extends JFrame{
  private final MainForm ventana;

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

    mainController.loadInitialForm();
    mainController.setNotifications(this);
  }

}

