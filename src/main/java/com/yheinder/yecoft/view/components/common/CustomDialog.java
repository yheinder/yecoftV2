package com.yheinder.yecoft.view.components.common;

import com.formdev.flatlaf.FlatClientProperties;
import com.yheinder.yecoft.util.ui.ModalManager;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Point;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CustomDialog extends JDialog {
  private JLabel lbTitle;
  private JPanel bodyContainer;
  private Point mouseClickPoint;

  // Constructor flexible
  public CustomDialog(Window owner, String title, JPanel contentPanel) {
    super(owner, ModalityType.APPLICATION_MODAL);
    setUndecorated(true);
    setResizable(false);
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    setBackground(new Color(0, 0, 0, 0));

    initUI();
    setTitleText(title);
    setContent(contentPanel);
    initWindowMove();
  }

  private void initUI() {
    JPanel mainPanel = new JPanel(new MigLayout("fill,insets n 15 n 15", "[grow, fill]", "[]12[grow, fill]"));
    mainPanel.putClientProperty(FlatClientProperties.STYLE,
      "arc: 20;"
      + "border: 1,1,1,1, $Component.borderColor;"
      + "background: $Panel.background;"
    );
    mainPanel.setOpaque(false);

    // 1. Header (Título + Botón X)
    JPanel header = new JPanel(new MigLayout("fillx, insets 0", "[grow, fill][pref]", "[]"));
    header.setOpaque(false);

    lbTitle = new JLabel();
    lbTitle.putClientProperty(FlatClientProperties.STYLE, "font: bold +2;");

    JButton btnClose = new JButton("x");
    btnClose.setFocusable(false);
    btnClose.putClientProperty(FlatClientProperties.BUTTON_TYPE, FlatClientProperties.BUTTON_TYPE_TOOLBAR_BUTTON);
    btnClose.putClientProperty(FlatClientProperties.STYLE,
      "arc: 999;"
      + "margin: 2,8,2,8;"
      + "hoverBackground: #e53935;"
      + "hoverForeground: #ffffff;"
    );
    btnClose.addActionListener(_ -> ModalManager.hideModal(btnClose));

    header.add(lbTitle);
    header.add(btnClose);

    mainPanel.add(header, "wrap");

    // 2. Contenedor del Cuerpo (Donde se inyecta tu JPanel)
    bodyContainer = new JPanel(new BorderLayout());
    bodyContainer.setOpaque(false);
    mainPanel.add(bodyContainer, "grow");

    setContentPane(mainPanel);
  }

  // Metodo para set o reemplazar el panel interno dinámicamente
  public void setContent(JPanel contentPanel) {
    bodyContainer.removeAll();
    if (contentPanel != null) {
      bodyContainer.add(contentPanel, BorderLayout.CENTER);
    }
    bodyContainer.revalidate();
    bodyContainer.repaint();
    pack(); // Ajusta automáticamente el tamaño al contenido del nuevo JPanel
    setLocationRelativeTo(getOwner()); // Re-centra la ventana
  }

  public void setTitleText(String title) {
    lbTitle.setText(title);
  }

  private void initWindowMove() {
    MouseAdapter mouseAdapter = new MouseAdapter() {
      @Override
      public void mousePressed(MouseEvent e) {
        mouseClickPoint = e.getPoint();
      }

      @Override
      public void mouseDragged(MouseEvent e) {
        if (mouseClickPoint != null) {
          Point currentScreen = e.getLocationOnScreen();
          setLocation(currentScreen.x - mouseClickPoint.x, currentScreen.y - mouseClickPoint.y);
        }
      }
    };
    lbTitle.addMouseListener(mouseAdapter);
    lbTitle.addMouseMotionListener(mouseAdapter);
  }


}
