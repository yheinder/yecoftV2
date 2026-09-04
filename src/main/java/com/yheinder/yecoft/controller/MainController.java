package com.yheinder.yecoft.controller;

import com.yheinder.yecoft.app.MainForm;
import com.yheinder.yecoft.event.events.InventoryChangeEvent;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.service.DashboardService;
import com.yheinder.yecoft.service.ProductService;
import com.yheinder.yecoft.service.QuoteService;
import com.yheinder.yecoft.service.ReportsService;
import com.yheinder.yecoft.service.SellerService;
import com.yheinder.yecoft.service.SettingsService;
import com.yheinder.yecoft.service.interfaces.IDashboardService;
import com.yheinder.yecoft.service.interfaces.IProductService;
import com.yheinder.yecoft.service.interfaces.IQuoteService;
import com.yheinder.yecoft.service.interfaces.IReportsService;
import com.yheinder.yecoft.service.interfaces.ISellerService;
import com.yheinder.yecoft.service.interfaces.ISettingsService;
import com.yheinder.yecoft.util.ILifeCycle;
import lombok.Getter;
import raven.toast.Notifications;

import javax.swing.JFrame;
import javax.swing.JPanel;

@Getter
public class MainController{
  public MainController() {
    this.mainForm = new MainForm(this);
    this.productController = new ProductController(productService);
    this.quoteController = new QuoteController(quoteService,sellerService,productService);
    this.reportsController = new ReportsController(reportsService);
    this.sellerController = new SellerController( sellerService);
    this.settingsController = new SettingsController(settingsService);
    this.dashboardController = new DashboardController(dashboardService);

    EventBus.subscribe(NotificationSentEvent.class, this::onEvent);
    EventBus.subscribe(Integer.class,this::handleMenuNavigation);
    EventBus.subscribe(InventoryChangeEvent.class, this::onInventoryChange);
  }

  private void handleMenuNavigation(int index) {
    switch (index) {
      case 0 -> navigateToDashboard();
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

  private void navigateToDashboard(){
    var Dash = dashboardController.createDashboardPanel();
    var report = reportsController.createReportPanel();
    Dash.setReportsPanel(report);
    dashboardController.refreshData();
    showPanel(Dash);
  }

  private void navigateToQuotation() {
    showPanel(quoteController.createQuotePanel());
  }

  private void navigateToReports(){
    var report = reportsController.createReportPanel();
    reportsController.updateData();
    showPanel(report);
  }

  private void navigateToProducts() {
    showPanel(productController.createProductsPanel());
  }

  private void navigateToSeller(){
    showPanel(sellerController.createSellersPanel());
  }

  private void navigateToSettings() {
    showPanel(settingsController.createSettingsPanel());
  }

  private void showPanel(JPanel panel) {
    if (currentPanel instanceof ILifeCycle) {
      ((ILifeCycle) currentPanel).cleanup();
    }
    currentPanel = panel;
    mainForm.showForm(currentPanel);
  }


  public void onInventoryChange(InventoryChangeEvent ice){
    if(productController != null) productController.updateData();
    if (quoteController != null) quoteController.updateData();
    onEvent(new NotificationSentEvent("Actualización de inventario realizada exitosamente",Notifications.Type.SUCCESS));
  }

  //--VARIABLES--//
  private final IDashboardService dashboardService = new DashboardService();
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
  private final DashboardController dashboardController;
  private final MainForm mainForm;
  private JPanel currentPanel;
}