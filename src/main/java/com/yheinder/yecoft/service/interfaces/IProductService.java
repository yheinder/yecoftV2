package com.yheinder.yecoft.service.interfaces;

import com.yheinder.yecoft.dto.CreateProductDTO;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.UpdateProductDTO;
import com.yheinder.yecoft.model.Brand;
import com.yheinder.yecoft.model.Product;
import org.hibernate.Session;

import java.util.List;

public interface IProductService {
  List<ProductDTO> getProducts();
  Product getProduct(Session s, int id);
  List<Brand> getBrands();
  void editProduct(UpdateProductDTO product);
  void createProduct(CreateProductDTO dto);
  void updateStock(Session session, Product product, int quantity, boolean isSold);
}
