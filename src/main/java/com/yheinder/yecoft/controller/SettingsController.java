package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.service.SettingsService;
import com.yheinder.yecoft.view.panels.settings.SettingsPanel;

import javax.swing.JPanel;
import java.io.File;

public class SettingsController {

  public SettingsController(MainController mainController) {
    this.mainController = mainController;
  }

  public void importCSV(File file) throws Exception{
    SettingsService.importProductsFromCSV(file.getAbsolutePath(),false);
    mainController.onInventoryChange();
  }

  public void resetProduct(File file) throws Exception{
    SettingsService.importProductsFromCSV(file.getAbsolutePath(),true);
    mainController.onInventoryChange();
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
