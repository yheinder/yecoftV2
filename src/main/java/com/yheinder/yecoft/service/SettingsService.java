package com.yheinder.yecoft.service;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.yheinder.yecoft.dao.BrandDAO;
import com.yheinder.yecoft.dao.ProductDAO;
import com.yheinder.yecoft.model.Brand;
import com.yheinder.yecoft.model.Product;
import com.yheinder.yecoft.service.interfaces.ISettingsService;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.FileReader;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class SettingsService implements ISettingsService {
  private static final ProductDAO ProductDAO = new ProductDAO();
  private static final BrandDAO BrandDAO = new BrandDAO();

  @Override
  public void importProductsFromCSV(String filePath, boolean overWrite) throws Exception {
    // 1. Open and read the CSV file with semicolon(;) separator, because it is in UTF-8 and data has comma
    try (CSVReader reader = new CSVReaderBuilder(new FileReader(filePath))
      .withCSVParser(new CSVParserBuilder()
        .withSeparator(';')
        .build())
      .build()
      ) {
      List<String[]> lines = reader.readAll();

      if (lines.isEmpty()) return;

      Session session = null;
      Transaction transaction = null;

      try {
        session = HibernateConnection.getSessionFactory().openSession();
        transaction = session.beginTransaction();

        Map<String, Brand> brandCache = new java.util.TreeMap<>(String.CASE_INSENSITIVE_ORDER);

        for (int i = 5; i < lines.size(); i++) {
          String[] row = lines.get(i);
          if (row.length < 7) continue; // Salta filas incompletas

          // Mapeo de columnas
          String productName = row[2].replace('\u00A0',' ').replaceAll("\\s+"," ").trim();
          String brandName = row[3].replace('\u00A0',' ').replaceAll("\\s+"," ").trim();
          String measurementUnit = row[4].trim();
          BigDecimal cost = new BigDecimal(row[5].trim().replace(',','.'));
          BigDecimal price = new BigDecimal(row[6].trim().replace(',','.'));
          int quantityFromCSV = Integer.parseInt(row[1].trim());

          // 2. Manage the brand
          Brand brand = brandCache.get(brandName);

          if (brand == null) {
            brand = BrandDAO.findBrandByName(session, brandName);
            if (brand == null) {
              brand = new Brand();
              brand.setBrandName(brandName);
              BrandDAO.saveBrand(session,brand);
              session.flush();
            }
            brandCache.put(brandName, brand);
          }

          // 3. Check if the product already exists (based on its UNIQUE constraint)
          Product existingProduct = ProductDAO.findDuplicate(session, productName, brand, measurementUnit);

          if (existingProduct != null) {
            // CASE A: The product already exists -> We update fields and accumulate stock.
            existingProduct.setCost(cost);
            existingProduct.setPrice(price);
            int currentQuantity = existingProduct.getQuantity();

            if (overWrite){//The quantity value will reset or not
              existingProduct.setQuantity(quantityFromCSV);
            }else {
              existingProduct.setQuantity(currentQuantity + quantityFromCSV);
            }

            ProductDAO.UpdateProduct(session,existingProduct);
          } else {
            // CASE B: The product does NOT exist -> We create it from scratch.
            Product newProduct = new Product();
            newProduct.setProductName(productName);
            newProduct.setBrand(brand);
            newProduct.setMeasurementUnit(measurementUnit);
            newProduct.setCost(cost);
            newProduct.setPrice(price);
            newProduct.setQuantity(quantityFromCSV);
            newProduct.setReservedQuantity(0);

            ProductDAO.saveProduct(session,newProduct);
          }
        }
        // We confirm all the changes.
        transaction.commit();

      } catch (Exception e) {
        if (transaction != null && transaction.isActive()){
          try{
            transaction.rollback();
          } catch (Exception ex) {
            System.out.println("Fallo en la importación debido a " + ex.getMessage());
          }
        }
        throw e;
      }finally {
        if (session != null && session.isOpen()){
          session.close();
        }
      }
    }
  }
}
