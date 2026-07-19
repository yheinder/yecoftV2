package com.yheinder.yecoft.service;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.yheinder.yecoft.model.Brand;
import com.yheinder.yecoft.model.Product;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.FileReader;
import java.math.BigDecimal;
import java.util.List;

public class InventoryImportService {

  public static void importProductsFromCSV(String filePath) throws Exception {
    // 1. Open and read the CSV file with semicolon(;) separator, because it is in UTF-8 and data has comma
    try (CSVReader reader = new CSVReaderBuilder(new FileReader(filePath))
      .withCSVParser(new CSVParserBuilder()
        .withSeparator(';')
        .build())
      .build()
      ) {
      List<String[]> lines = reader.readAll();

      if (lines.isEmpty()) return;

      Transaction transaction = null;
      try (Session session = HibernateConnection.getSessionFactory().openSession()) {
        transaction = session.beginTransaction();

        for (int i = 5; i < lines.size(); i++) {
          String[] row = lines.get(i);
          if (row.length < 6) continue; // Salta filas incompletas

          // Mapeo de columnas
          String productName = row[2].trim();
          String brandName = row[3].trim();
          String measurementUnit = row[4].trim();
          BigDecimal cost = new BigDecimal(row[5].trim().replace(',','.'));
          BigDecimal price = new BigDecimal(row[6].trim().replace(',','.'));
          int quantityFromCSV = Integer.parseInt(row[1].trim());

          // 2. Manage the brand
          Brand brand = session.createQuery(
              "from Brand where lower(brandName) = :name", Brand.class)
            .setParameter("name", brandName.toLowerCase())
            .uniqueResult();

          if (brand == null) {
            brand = new Brand();
            brand.setBrandName(brandName);

            Long count = session.createQuery("select count(b) from Brand b", Long.class).uniqueResult();
            brand.setIdBrand(count.intValue() + 1);

            session.persist(brand);
          }

          // 3. Check if the product already exists (based on its UNIQUE constraint)
          Product existingProduct = session.createQuery(
              "from Product where lower(productName) = :prodName " +
                "and brand = :brand " +
                "and lower(measurementUnit) = :unit", Product.class)
            .setParameter("prodName", productName.toLowerCase())
            .setParameter("brand", brand)
            .setParameter("unit", measurementUnit.toLowerCase())
            .uniqueResult();

          if (existingProduct != null) {
            // CASE A: The product already exists -> We update fields and accumulate stock.
            existingProduct.setCost(cost);
            existingProduct.setPrice(price);

            // We add the current quantity in the database to the quantity coming from the CSV.
            int currentQuantity = existingProduct.getQuantity();
            existingProduct.setQuantity(currentQuantity + quantityFromCSV);

            // Since the entity is in a "managed" state by Hibernate,
            // The changes will be saved automatically upon committing.
            session.merge(existingProduct);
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

            session.persist(newProduct);
          }
        }

        // We confirm all the changes.
        transaction.commit();

      } catch (Exception e) {
        if (transaction != null) transaction.rollback();
        throw e;
      }
    }
  }
}
