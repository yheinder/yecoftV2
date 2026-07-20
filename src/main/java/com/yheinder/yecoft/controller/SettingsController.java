package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.InventoryImportService;
import com.yheinder.yecoft.view.panels.settings.SettingsPanel;
import raven.toast.Notifications;

import javax.swing.JPanel;
import java.io.File;

public class SettingsController {

  public SettingsController(MainController mainController) {
    this.mainController = mainController;
  }

  public void importCSV(File file) throws Exception{
    InventoryImportService.importProductsFromCSV(file.getAbsolutePath());
    mainController.onInventoryChange();
    mainController.showNotification(Notifications.Type.SUCCESS, "Importación de datos realizada exitosamente");
  }

  public JPanel createSettingsPanel(){
    if (settingsPanel == null) {
      settingsPanel = new SettingsPanel(this);
      return settingsPanel;
    }
    return settingsPanel;
  }

  //--VARIABLES--//
  private final MainController mainController;
  private SettingsPanel settingsPanel;
}
