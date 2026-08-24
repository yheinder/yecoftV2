package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.InventoryChangeEvent;
import com.yheinder.yecoft.service.interfaces.ISettingsService;
import com.yheinder.yecoft.view.panels.settings.SettingsPanel;

import javax.swing.JPanel;
import java.io.File;

public class SettingsController {

  public SettingsController(ISettingsService settingsService) {
    this.settingsService = settingsService;
  }

  public void importCSV(File file) throws Exception{
    settingsService.importProductsFromCSV(file.getAbsolutePath(),false);
    EventBus.publish(new InventoryChangeEvent());
  }

  public void resetProduct(File file) throws Exception{
    settingsService.importProductsFromCSV(file.getAbsolutePath(),true);
    EventBus.publish(new InventoryChangeEvent());
  }

  public JPanel createSettingsPanel(){
    if (settingsPanel == null) {
      settingsPanel = new SettingsPanel(this);
      return settingsPanel;
    }
    return settingsPanel;
  }

  //--VARIABLES--//
  private final ISettingsService settingsService;
  private SettingsPanel settingsPanel;
}
