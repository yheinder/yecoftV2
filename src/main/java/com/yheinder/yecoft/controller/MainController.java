package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.app.MainForm;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.EventBus;
import raven.toast.Notifications;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainController{
  public MainController() {
    this.mainForm = new MainForm(this);
    EventBus.subscribe(NotificationSentEvent.class, this::onEvent);
    EventBus.subscribe(Integer.class,this::handleMenuNavigation);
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

  public MainForm getMainForm(){
    return mainForm;
  }

  private void navigateToQuotation() {
    if (quoteController == null) this.quoteController = new QuoteController(this);
    JPanel quotePanel = quoteController.createQuotePanel();
    mainForm.showForm(quotePanel);
  }

  private void navigateToReports(){
    if (this.reportsController == null) this.reportsController = new ReportsController(this);
    JPanel reportsPanel = reportsController.createReportPanel();
    mainForm.showForm(reportsPanel);
  }

  private void navigateToProducts() {
    if (productController == null) this.productController = new ProductController(this);
    JPanel productPanel = productController.createProductsPanel();
    mainForm.showForm(productPanel);
  }

  private void navigateToSeller(){
    if (this.sellerController == null) this.sellerController = new SellerController(this);
    JPanel sellersPanel = sellerController.createSellersPanel();
    mainForm.showForm(sellersPanel);
  }

  private void navigateToSettings() {
    if(this.settingsController == null) this.settingsController = new SettingsController(this);
    JPanel settingsPanel = settingsController.createSettingsPanel();
    mainForm.showForm(settingsPanel);
  }

  public void onInventoryChange(){
    if(productController != null) productController.updateData();
    if (quoteController != null) quoteController.updateData();
    onEvent(new NotificationSentEvent("Actualización de inventario realizada exitosamente",Notifications.Type.SUCCESS));
  }

  //--VARIABLES--//
  private SettingsController settingsController;
  private ProductController productController;
  private QuoteController quoteController;
  private ReportsController reportsController;
  private SellerController sellerController;
  private final MainForm mainForm;
}