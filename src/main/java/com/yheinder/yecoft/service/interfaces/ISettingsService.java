package com.yheinder.yecoft.service.interfaces;

public interface ISettingsService {
  void importProductsFromCSV(String filePath, boolean overWrite) throws Exception;
}
