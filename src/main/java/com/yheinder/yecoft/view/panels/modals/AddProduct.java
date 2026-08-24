package com.yheinder.yecoft.view.panels.modals;

import com.formdev.flatlaf.FlatClientProperties;
import com.yheinder.yecoft.dto.CreateProductDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.events.ProductCreatedEvent;
import com.yheinder.yecoft.model.Brand;
import com.yheinder.yecoft.util.ui.FieldFormatter;
import com.yheinder.yecoft.util.ui.ModalManager;
import lombok.Getter;
import net.miginfocom.swing.MigLayout;
import raven.toast.Notifications;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Component;
import java.math.BigDecimal;
import java.util.List;

@Getter
public class AddProduct extends JPanel {
  public AddProduct(List<Brand> brands) {
    setLayout(new MigLayout("fill", "[]", "[95%][fill]"));
    this.brands = brands;

    initUI();
    initBtnPanel();
  }

  private void initUI() {
    lbProductName = new JLabel("Nombre Producto");
    lbBrandSelect = new JLabel("Marca Existente");
    lbNewBrandName = new JLabel("Marca Nueva");
    lbProductMeasurement = new JLabel("Medida Producto");
    lbCost = new JLabel("Costo Producto");
    lbPrice = new JLabel("Precio Producto");
    lbReserve = new JLabel("Reserva Producto");
    lbStock = new JLabel("Stock Producto");

    tfProductName = new JTextField();

    cbBrand = new JComboBox<>(brands.toArray(new Brand[0]));
    cbBrand.setRenderer(new DefaultListCellRenderer() {
      @Override
      public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        if (value instanceof Brand b) {
          setText(b.getBrandName());
        }
        return this;
      }
    });

    chkNewBrand = new JCheckBox("¿Marca Nueva?");
    tfNewBrandName = new JTextField();
    tfNewBrandName.setEnabled(false);

    chkNewBrand.addActionListener(_ -> {
      boolean isNew = chkNewBrand.isSelected();
      cbBrand.setEnabled(!isNew);
      tfNewBrandName.setEnabled(isNew);
      if (isNew) {
        tfNewBrandName.requestFocusInWindow();
      }
    });

    tfProductMeasurement = new JTextField();

    ftfCost = FieldFormatter.decimalFormat();
    ftfPrice = FieldFormatter.decimalFormat();
    ftfReserve = FieldFormatter.naturalFormat();
    ftfStock = FieldFormatter.naturalFormat();

    // Valores por defecto
    ftfReserve.setValue(0);
    ftfStock.setValue(0);

    dataPanel = new JPanel(new MigLayout("fillx, insets 10 10 5 n", "[]10[grow]"));

    dataPanel.add(lbProductName, "align trailing");
    dataPanel.add(tfProductName, "growx, pushx, wrap");

    dataPanel.add(lbBrandSelect, "trailing");
    dataPanel.add(cbBrand, "growx, pushx, wrap");

    dataPanel.add(new JLabel(""), "trailing");
    dataPanel.add(chkNewBrand, "wrap");

    dataPanel.add(lbNewBrandName, "trailing");
    dataPanel.add(tfNewBrandName, "growx, pushx, wrap");

    dataPanel.add(lbProductMeasurement, "trailing");
    dataPanel.add(tfProductMeasurement, "growx, pushx, wrap");

    dataPanel.add(lbCost, "trailing");
    dataPanel.add(ftfCost, "growx, pushx, wrap");

    dataPanel.add(lbPrice, "trailing");
    dataPanel.add(ftfPrice, "growx, pushx, wrap");

    dataPanel.add(lbReserve, "trailing");
    dataPanel.add(ftfReserve, "growx, pushx, wrap");

    dataPanel.add(lbStock, "trailing");
    dataPanel.add(ftfStock, "growx, pushx, wrap");

    applyTextFieldStyle(tfProductName, tfNewBrandName, tfProductMeasurement, ftfCost, ftfPrice, ftfReserve, ftfStock);

    add(dataPanel, "growx, wrap");
  }

  private void initBtnPanel() {
    buttonPanel = new JPanel(new MigLayout("fillx,align right"));

    btSave = new JButton("Guardar");
    btSave.addActionListener(_ -> saveClicked());
    btCancel = new JButton("Cancelar");
    btCancel.addActionListener(_ -> ModalManager.hideModal(this));

    buttonPanel.add(btSave, "pushx, align right");
    buttonPanel.add(btCancel);

    add(buttonPanel, "growx");
  }

  private void applyTextFieldStyle(JTextField... textFields) {
    for (JTextField tf : textFields) {
      tf.putClientProperty(FlatClientProperties.STYLE,
        "margin: 3,7,3,7;"
          + "borderWidth: 0;"
          + "focusWidth: 0;"
          + "innerFocusWidth: 0;"
          + "font: -1;"
          + "inactiveBackground: lighten($Panel.background, 5%);"
      );
    }
  }

  private void saveClicked() {
    String name = tfProductName.getText().trim();
    String unit = tfProductMeasurement.getText().trim();

    if (name.isEmpty() || unit.isEmpty()) {
      EventBus.publish(new NotificationSentEvent("El nombre y la unidad de medida son obligatorios", Notifications.Type.WARNING));
      return;
    }

    if (ftfCost.getValue() == null || ftfPrice.getValue() == null ||
      ftfReserve.getValue() == null || ftfStock.getValue() == null) {
      EventBus.publish(new NotificationSentEvent("Por favor complete todos los campos numéricos", Notifications.Type.WARNING));
      return;
    }

    Integer selectedBrandId = null;
    String newBrandName = null;

    if (chkNewBrand.isSelected()) {
      newBrandName = tfNewBrandName.getText().trim();
      if (newBrandName.isEmpty()) {
        EventBus.publish(new NotificationSentEvent("Ingrese el nombre de la nueva marca", Notifications.Type.WARNING));
        return;
      }
    } else {
      Brand b = (Brand) cbBrand.getSelectedItem();
      if (b == null) {
        EventBus.publish(new NotificationSentEvent("Seleccione una marca válida", Notifications.Type.WARNING));
        return;
      }
      selectedBrandId = b.getIdBrand();
    }

    CreateProductDTO dto = new CreateProductDTO(
      name,
      selectedBrandId,
      newBrandName,
      unit,
      new BigDecimal(ftfCost.getValue().toString()),
      new BigDecimal(ftfPrice.getValue().toString()),
      ((Number) ftfStock.getValue()).intValue(),
      ((Number) ftfReserve.getValue()).intValue()
    );

    EventBus.publish(new ProductCreatedEvent(dto));
    ModalManager.hideModal(this);
  }

  // ------ VARIABLES ------ //
  private JLabel lbProductName, lbBrandSelect, lbNewBrandName, lbProductMeasurement, lbCost, lbPrice, lbReserve, lbStock;
  private JTextField tfProductName, tfNewBrandName, tfProductMeasurement;
  private JComboBox<Brand> cbBrand;
  private JCheckBox chkNewBrand;
  private JFormattedTextField ftfCost, ftfPrice, ftfReserve, ftfStock;
  private JButton btSave, btCancel;
  private JPanel dataPanel, buttonPanel;
  private final List<Brand> brands;
}
