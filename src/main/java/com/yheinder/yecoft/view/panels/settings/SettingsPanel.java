package com.yheinder.yecoft.view.panels.settings;

import com.yheinder.yecoft.controller.SettingsController;
import net.miginfocom.swing.MigLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.File;
import java.util.Optional;

public class SettingsPanel extends JPanel {
  public SettingsPanel(SettingsController settingsController) {
    setLayout(new MigLayout("fill, insets 0"));
    this.settingsController= settingsController;
    init();

  }

  private void init(){
    panelCsv = new JPanel();

    JButton btnImport=new JButton("Actualizar y Agregar Productos");
    btnImport.addActionListener(_ -> {
      selectCSVFile().ifPresent(file -> {
        try{
          settingsController.importCSV(file);
        }catch (Exception e){
          System.out.println(e.getMessage());
        }
      });
    });
    btnImport.setToolTipText("Modifica los costos,precios y agrega la cantidad de stock de los productos existentes.\n" +
      "Y agrega los productos nuevos");
    panelCsv.add(btnImport);

    JButton resetBtn = new JButton("Restablecer y Agregar Productos");
    resetBtn.addActionListener(_->{
      int confirm = JOptionPane.showConfirmDialog(this,"Esta operación eliminará todos los costos,precios " +
        "y stock de los productos existentes y los reemplazará.\n ¿Está seguro?",
        "ADVERTENCIA Sobreescribir los productos existentes",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE
      );

      if (confirm == JOptionPane.YES_OPTION){
        selectCSVFile().ifPresent(file -> {
          try{
            settingsController.resetProduct(file);
          }catch (Exception e){
            System.out.println(e.getMessage());
          }
        });
      }
    });
    resetBtn.setToolTipText("Modifica los costos, precios y stock con la cantidad del CSV de los productos existentes\n" +
      "Y agrega todos los productos nuevos");

    panelCsv.add(resetBtn);

    add(panelCsv);
  }

  private Optional<File> selectCSVFile() {
    JFileChooser fileChooser = new JFileChooser();
    FileFilter filter = new FileNameExtensionFilter("Archivos CSV", "csv");
    fileChooser.addChoosableFileFilter(filter);
    fileChooser.setFileFilter(filter); // Establece el filtro por defecto
    fileChooser.setDialogTitle("Seleccionar archivo CSV de Productos (;)");

    int userSelection = fileChooser.showOpenDialog(this);
    if (userSelection == JFileChooser.APPROVE_OPTION) {
      return Optional.of(fileChooser.getSelectedFile());
    }
    return Optional.empty();
  }

  //--Variables--//
  private final SettingsController settingsController;
  private JPanel panelCsv;
}