package com.yheinder.yecoft.view.panels.dashboard;

import com.yheinder.yecoft.controller.DashboardController;
import com.yheinder.yecoft.dto.DashboardDTO;
import com.yheinder.yecoft.util.ILifeCycle;
import com.yheinder.yecoft.util.ui.JavaFXChartFactory;
import com.yheinder.yecoft.view.panels.reports.Report;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import net.miginfocom.swing.MigLayout;

import javax.swing.*;

public class Dashboard extends JPanel implements ILifeCycle {
  private final DashboardController controller;
  private final JPanel pnlBarSales;
  private final JPanel pnlBarTopProducts;
  private final JPanel pnlPieLowStock;
  private final JFXPanel fxBarSales;
  private final JFXPanel fxBarTopProducts;
  private final JFXPanel fxPieLowStock;
  private Report reportsPanel;

  public Dashboard(DashboardController controller) {
    this.controller = controller;
    setLayout(new MigLayout("fill, insets 10", "[grow, fill][grow, fill][grow, fill]", "[5%][45%][grow, fill]"));

    JButton btnRefresh = new JButton("Actualizar");
    pnlBarSales = JavaFXChartFactory.createChartContainer();
    pnlBarTopProducts = JavaFXChartFactory.createChartContainer();
    pnlPieLowStock = JavaFXChartFactory.createChartContainer();

    fxBarSales = (JFXPanel) pnlBarSales.getComponent(0);
    fxBarTopProducts = (JFXPanel) pnlBarTopProducts.getComponent(0);
    fxPieLowStock = (JFXPanel) pnlPieLowStock.getComponent(0);

    btnRefresh.addActionListener(_ -> controller.refreshData());

    add(btnRefresh, "right, wrap");
    add(pnlBarSales, "grow");
    add(pnlBarTopProducts, "grow");
    add(pnlPieLowStock, "grow, wrap");
  }

  public void updateDashboard(DashboardDTO data) {
    Platform.runLater(() -> {
      // 1. Bar Chart: Ventas por Semana
      CategoryAxis xSales = new CategoryAxis();
      NumberAxis ySales = new NumberAxis();
      BarChart<String, Number> barSales = new BarChart<>(xSales, ySales);
      barSales.setTitle("Ventas y Cotizaciones por Semana");

      XYChart.Series<String, Number> seriesQuotes = new XYChart.Series<>();
      seriesQuotes.setName("Cotizaciones");
      XYChart.Series<String, Number> seriesSold = new XYChart.Series<>();
      seriesSold.setName("Vendidas");

      for (var metric : data.weeklySales()) {
        seriesQuotes.getData().add(new XYChart.Data<>(metric.week(), metric.totalQuotes()));
        seriesSold.getData().add(new XYChart.Data<>(metric.week(), metric.totalSold()));
      }
      barSales.getData().add(seriesQuotes);
      barSales.getData().add(seriesSold);
      fxBarSales.setScene(new Scene(barSales));

      // 2. Bar Chart: Top Productos
      CategoryAxis xTop = new CategoryAxis();
      NumberAxis yTop = new NumberAxis();
      BarChart<String, Number> barTop = new BarChart<>(xTop, yTop);
      barTop.setTitle("Top 10 Productos");
      XYChart.Series<String, Number> seriesProducts = new XYChart.Series<>();
      for (var prod : data.topProducts()) {
        seriesProducts.getData().add(new XYChart.Data<>(prod.productName(), prod.totalQty()));
      }
      barTop.getData().add(seriesProducts);
      fxBarTopProducts.setScene(new Scene(barTop));

      // 3. Pie Chart: Bajo Stock
      PieChart pieStock = new PieChart();
      pieStock.setTitle("Bajo Stock (<5)");
      for (var low : data.lowStockProducts()) {
        pieStock.getData().add(new PieChart.Data(low.productName(), low.quantity()));
      }
      fxPieLowStock.setScene(new Scene(pieStock));
    });

    reportsPanel.setReportsData(data.lastQuotations());
  }

  public void setReportsPanel(Report rp){
    this.reportsPanel = rp;
    add(reportsPanel,"growx,span 3");
  }

  @Override
  public void cleanup(){
    reportsPanel.cleanup();
  }
}
