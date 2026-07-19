package com.yheinder.yecoft.view.panels.settings;

import com.yheinder.yecoft.controller.SettingsController;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.io.File;

public class SettingsPanel extends JPanel {
  public SettingsPanel(SettingsController settingsController) {
    setLayout(new MigLayout("fill, insets 0"));
    this.settingsController= settingsController;
    init();

  }

  private void init(){
    panelCsv = new JPanel();

    JButton btnImport=new JButton("Importar CSV de datos");
      btnImport.addActionListener(_ -> {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar archivo CSV de Productos (;)");

        int userSelection = fileChooser.showOpenDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
          File file = fileChooser.getSelectedFile();

          try {
            settingsController.importCSV(file);
            JOptionPane.showMessageDialog(this,
              "¡Inventario procesado e importado con éxito!",
              "Éxito", JOptionPane.INFORMATION_MESSAGE);
          } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
              "Error al importar el archivo. Verifica el formato.\n" + e.getMessage(),
              "Error de Importación", JOptionPane.ERROR_MESSAGE);
          }
        }
      });
    panelCsv.add(btnImport);

    add(panelCsv);
  }

  //--Variables--//
  private final SettingsController settingsController;
  private JPanel panelCsv;
}