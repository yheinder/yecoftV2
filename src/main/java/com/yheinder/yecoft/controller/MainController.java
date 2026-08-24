package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.app.MainForm;
import com.yheinder.yecoft.event.events.InventoryChangeEvent;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.service.ProductService;
import com.yheinder.yecoft.service.QuoteService;
import com.yheinder.yecoft.service.ReportsService;
import com.yheinder.yecoft.service.SellerService;
import com.yheinder.yecoft.service.SettingsService;
import com.yheinder.yecoft.service.interfaces.IProductService;
import com.yheinder.yecoft.service.interfaces.IQuoteService;
import com.yheinder.yecoft.service.interfaces.IReportsService;
import com.yheinder.yecoft.service.interfaces.ISellerService;
import com.yheinder.yecoft.service.interfaces.ISettingsService;
import lombok.Getter;
import raven.toast.Notifications;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainController{
  public MainController() {
    this.mainForm = new MainForm(this);
    this.productController = new ProductController(productService);
    this.quoteController = new QuoteController(quoteService,sellerService,productService);
    this.reportsController = new ReportsController(reportsService);
    this.sellerController = new SellerController( sellerService);
    this.settingsController = new SettingsController(settingsService);

    EventBus.subscribe(NotificationSentEvent.class, this::onEvent);
    EventBus.subscribe(Integer.class,this::handleMenuNavigation);
    EventBus.subscribe(InventoryChangeEvent.class, this::onInventoryChange);
  }

  private void handleMenuNavigation(int index) {
    switch (index) {
      case 1 -> navigateToQuotation();
      case 2 -> navigateToReports();
      case 3 -> navigateToProducts();
      case 4 -> navigateToSeller();
      case 5 -> navigateToSettings();
      default -> System.out.println("Opción no implementada o cancelada");
    }
  }

  public void setNotifications(JFrame frame){
    Notifications.getInstance().setJFrame(frame);
  }

  public void onEvent(NotificationSentEvent notification){
    Notifications.getInstance().show(notification.type(), notification.Message());
  }

  public void loadInitialForm() {
    navigateToQuotation(); // Carga de forma segura el primer panel
  }

  private void navigateToQuotation() {
    JPanel quotePanel = quoteController.createQuotePanel();
    mainForm.showForm(quotePanel);
  }

  private void navigateToReports(){
    JPanel reportsPanel = reportsController.createReportPanel();
    mainForm.showForm(reportsPanel);
  }

  private void navigateToProducts() {
    JPanel productPanel = productController.createProductsPanel();
    mainForm.showForm(productPanel);
  }

  private void navigateToSeller(){
    JPanel sellersPanel = sellerController.createSellersPanel();
    mainForm.showForm(sellersPanel);
  }

  private void navigateToSettings() {
    JPanel settingsPanel = settingsController.createSettingsPanel();
    mainForm.showForm(settingsPanel);
  }

  public void onInventoryChange(InventoryChangeEvent ice){
    if(productController != null) productController.updateData();
    if (quoteController != null) quoteController.updateData();
    onEvent(new NotificationSentEvent("Actualización de inventario realizada exitosamente",Notifications.Type.SUCCESS));
  }

  //--VARIABLES--//
  private final IQuoteService quoteService = new QuoteService();
  private final ISellerService sellerService = new SellerService();
  private final IProductService productService = new ProductService();
  private final IReportsService reportsService = new ReportsService();
  private final ISettingsService settingsService = new SettingsService();
  private final SettingsController settingsController;
  private final ProductController productController;
  private final QuoteController quoteController;
  private final ReportsController reportsController;
  private final SellerController sellerController;
  @Getter
  private final MainForm mainForm;
}