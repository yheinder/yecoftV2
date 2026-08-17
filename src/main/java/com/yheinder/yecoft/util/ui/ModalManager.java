package com.yheinder.yecoft.util.ui;

import com.yheinder.yecoft.app.MainFrame;
import com.yheinder.yecoft.view.components.common.CustomDialog;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ModalManager {
  public static void showModal(Component component, String title, JPanel contentPanel){
    Window parentFrame = SwingUtilities.getWindowAncestor(component);

    if (parentFrame instanceof MainFrame mainFrame) {

      // 1. turn on glass pane on mainframe
      mainFrame.showShadow();

      // 2. create and initiate the necessary JDialog
      CustomDialog dialog = new CustomDialog(mainFrame, title, contentPanel);

      // 3. When closing the modal, turn off the same shadow.
      dialog.addWindowListener(new WindowAdapter() {

        @Override
        public void windowClosed(WindowEvent e) {
          SwingUtilities.invokeLater(mainFrame::hideShadow);// Si llaman a dialog.dispose()
        }
      });
      dialog.setVisible(true);
    }
  }

  public static void hideModal(Component componente) {
    Window window = SwingUtilities.getWindowAncestor(componente);
    if (window instanceof CustomDialog dialog) {
      dialog.dispose();
    }
  }
}
