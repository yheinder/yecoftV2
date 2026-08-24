package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.CreateProductRequestedEvent;
import com.yheinder.yecoft.event.events.EditProductRequestedEvent;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.events.ProductCreatedEvent;
import com.yheinder.yecoft.event.events.ProductUpdatedEvent;
import com.yheinder.yecoft.service.interfaces.IProductService;
import com.yheinder.yecoft.model.Brand;
import com.yheinder.yecoft.util.ui.ModalManager;
import com.yheinder.yecoft.view.panels.modals.AddProduct;
import com.yheinder.yecoft.view.panels.modals.EditProduct;
import com.yheinder.yecoft.view.panels.products.Products;
import raven.toast.Notifications;

import javax.swing.JPanel;
import java.util.List;

public class ProductController {

  public ProductController(IProductService productService){

    this.productService = productService;

    EventBus.subscribe(EditProductRequestedEvent.class, this::openEditProductModal);
    EventBus.subscribe(ProductUpdatedEvent.class, this::updateProduct);

    EventBus.subscribe(CreateProductRequestedEvent.class, this::openCreateProductModal);
    EventBus.subscribe(ProductCreatedEvent.class, this::createProduct);

  }

  public JPanel createProductsPanel(){
    productsPanel = new Products(this);
    updateData();
    return productsPanel;
  }

  public void updateData(){
    productsPanel.setDataTable(productService.getProducts());
  }

  private void openEditProductModal(EditProductRequestedEvent event) {
    EditProduct editProductModal = new EditProduct(event.product());
    ModalManager.showModal(productsPanel, "Editar Producto", editProductModal);
  }

  private void updateProduct(ProductUpdatedEvent product){
    productService.editProduct(product.updateProduct());
    EventBus.publish(new NotificationSentEvent("Producto actualizado exitosamente", Notifications.Type.SUCCESS));
  }

  private void openCreateProductModal(CreateProductRequestedEvent event) {
    List<Brand> brands = productService.getBrands();

    AddProduct addProductModal = new AddProduct(brands);
    ModalManager.showModal(productsPanel, "Nuevo Producto", addProductModal);
  }

  private void createProduct(ProductCreatedEvent event) {
    try {
      productService.createProduct(event.product());
      EventBus.publish(new NotificationSentEvent("Producto creado exitosamente", Notifications.Type.SUCCESS));
      updateData(); // Recarga la tabla de productos
    } catch (Exception ex) {
      EventBus.publish(new NotificationSentEvent("Error al crear producto: " + ex.getMessage(), Notifications.Type.ERROR));
    }
  }

  //--VARIABLES--//
  private final IProductService productService;
  private Products productsPanel;
}
