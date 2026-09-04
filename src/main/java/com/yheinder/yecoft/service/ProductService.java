package com.yheinder.yecoft.service;

import com.yheinder.yecoft.dao.BrandDAO;
import com.yheinder.yecoft.dao.ProductDAO;
import com.yheinder.yecoft.dto.CreateProductDTO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.UpdateProductDTO;
import com.yheinder.yecoft.service.interfaces.IProductService;
import com.yheinder.yecoft.model.Brand;
import com.yheinder.yecoft.model.Product;
import com.yheinder.yecoft.util.HibernateConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.List;

public class ProductService implements IProductService {
  public List<ProductDTO> getProducts(){
    Session session = null;
    Transaction transaction = null;
    List<ProductDTO> productsList = new ArrayList<>();
    List<Product> products = new ArrayList<>();
    try{
      session= HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();
        products.addAll(productDAO.getAllProducts(session));
      transaction.commit();
    }catch (Exception ex){
      if (transaction != null && transaction.isActive()) transaction.rollback();
      throw ex;
    }finally {
      if (session != null && session.isOpen()) session.close();
    }

    for (Product product : products) {
      ProductDTO productDTO = new ProductDTO(
        product.getIdProduct(),
        product.getProductName(),
        product.getBrand().getIdBrand(),
        product.getBrand().getBrandName(),
        product.getMeasurementUnit(),
        product.getCost(),
        product.getPrice(),
        product.getReservedQuantity(),
        product.getQuantity()
      );
      productsList.add(productDTO);
    }

    return productsList;
  }

  public List<Brand> getBrands() {
    try (Session session = HibernateConnection.getSessionFactory().openSession()) {
      BrandDAO brandDAO = new BrandDAO();
      return brandDAO.getAllBrands(session);
    }
  }

  public Product getProduct(Session s, int id){
    return productDAO.getProduct(s,id);
  }

  public void updateStock(Session session, Product product, int quantity, boolean isSold) {
    if (isSold) {
      product.setQuantity(product.getQuantity() - quantity);
    } else {
      product.setReservedQuantity(product.getReservedQuantity() + quantity);
    }
    productDAO.UpdateProduct(session, product);
  }

  public void editProduct(UpdateProductDTO product){
    Session session = null;
    Transaction transaction = null;

    try{
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      ProductDAO pd = new ProductDAO();
      Product existingProduct = pd.getProduct(session, product.idProduct());

      existingProduct.setCost(product.cost());
      existingProduct.setPrice(product.price());
      existingProduct.setReservedQuantity(product.reservedQuantity());
      existingProduct.setQuantity(product.quantity());

      pd.UpdateProduct(session, existingProduct);

      transaction.commit();
    }catch (Exception e){
      if (transaction != null && transaction.isActive()) transaction.rollback();
      throw e;
    }finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }

  }

  public void createProduct(CreateProductDTO dto) {
    Session session = null;
    Transaction transaction = null;

    try {
      session = HibernateConnection.getSessionFactory().openSession();
      transaction = session.beginTransaction();

      BrandDAO brandDAO = new BrandDAO();
      ProductDAO productDAO = new ProductDAO();
      Brand brandToUse;

      // 1. Obtener o crear la marca
      if (dto.newBrandName() != null && !dto.newBrandName().isBlank()) {
        String cleanName = dto.newBrandName().trim();
        Brand existingBrand = brandDAO.findBrandByName(session, cleanName);

        if (existingBrand != null) {
          brandToUse = existingBrand;
        } else {
          brandToUse = new Brand();
          brandToUse.setBrandName(cleanName);
          brandDAO.saveBrand(session, brandToUse);
        }
      } else {
        brandToUse = session.get(Brand.class, dto.brandId());
        if (brandToUse == null) {
          throw new IllegalArgumentException("La marca seleccionada no existe.");
        }
      }

      // 2. Validar duplicados de producto (mismo nombre, marca y unidad de medida)
      Product duplicate = productDAO.findDuplicate(session, dto.productName(), brandToUse, dto.measurementUnit());
      if (duplicate != null) {
        throw new IllegalArgumentException("Ya existe un producto registrado con el mismo nombre, marca y unidad de medida.");
      }

      // 3. Crear y guardar el nuevo Producto
      Product product = new Product();
      product.setProductName(dto.productName());
      product.setBrand(brandToUse);
      product.setMeasurementUnit(dto.measurementUnit());
      product.setCost(dto.cost());
      product.setPrice(dto.price());
      product.setQuantity(dto.quantity());
      product.setReservedQuantity(dto.reservedQuantity());

      productDAO.saveProduct(session, product);

      transaction.commit();
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) transaction.rollback();
      throw e;
    } finally {
      if (session != null && session.isOpen()) {
        session.close();
      }
    }
  }

  //--VARIABLES--//
  private final ProductDAO productDAO = new ProductDAO();
}
