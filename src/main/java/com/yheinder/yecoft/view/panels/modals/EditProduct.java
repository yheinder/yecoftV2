package com.yheinder.yecoft.view.panels.modals;

import com.formdev.flatlaf.FlatClientProperties;
import com.yheinder.yecoft.dto.ProductDTO;
import com.yheinder.yecoft.dto.UpdateProductDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.events.ProductUpdatedEvent;
import com.yheinder.yecoft.util.ui.FieldFormatter;
import com.yheinder.yecoft.util.ui.ModalManager;
import lombok.Getter;
import net.miginfocom.swing.MigLayout;
import raven.toast.Notifications;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.math.BigDecimal;

@Getter
public class EditProduct extends JPanel {
  public EditProduct(ProductDTO product) {
    setLayout(new MigLayout("fill","[]","[95%][fill]"));
    this.product = product;

    initUI();
    initBtnPanel();
    populateData();
  }

  private void initUI(){
    lbIdProduct = new JLabel("ID Producto");
    lbProductName = new JLabel("Nombre Producto");
    lbBrandName = new JLabel("Marca Producto");
    lbProductMeasurement = new JLabel("Medida Producto");
    lbCost = new JLabel("Costo Producto");
    lbPrice = new JLabel("Precio Producto");
    lbReserve = new JLabel("Reserva Producto");
    lbStock = new JLabel("Stock Producto");

    tfIdProduct = new JTextField(12);
    tfProductName = new JTextField();
    tfBrandName = new JTextField();
    tfProductMeasurement = new JTextField();

    ftfCost = FieldFormatter.decimalFormat();
    ftfPrice = FieldFormatter.decimalFormat();
    ftfReserve = FieldFormatter.naturalFormat();
    ftfStock = FieldFormatter.naturalFormat();

    dataPanel = new JPanel(new MigLayout("fillx, insets 10 10 5 n", "[]10[grow]"));

    dataPanel.add(lbIdProduct,"trailing");
    dataPanel.add(tfIdProduct, "growx,wrap");
    dataPanel.add(lbProductName, "align trailing");
    dataPanel.add(tfProductName,"growx, pushx, wrap");
    dataPanel.add(lbBrandName,"trailing");
    dataPanel.add(tfBrandName,"growx, pushx, wrap");
    dataPanel.add(lbProductMeasurement, "trailing");
    dataPanel.add(tfProductMeasurement,"growx, pushx, wrap");
    dataPanel.add(lbCost,"trailing");
    dataPanel.add(ftfCost,"growx, pushx, wrap");
    dataPanel.add(lbPrice,"trailing");
    dataPanel.add(ftfPrice,"growx, pushx, wrap");
    dataPanel.add(lbReserve, "trailing");
    dataPanel.add(ftfReserve,"growx, pushx, wrap");
    dataPanel.add(lbStock,"trailing");
    dataPanel.add(ftfStock,"growx,pushx,wrap");

    applyTextFieldStyle(tfIdProduct, tfProductName, tfBrandName, tfProductMeasurement,ftfCost, ftfPrice, ftfReserve, ftfStock);
    enableFalse(tfIdProduct, tfProductName, tfBrandName, tfProductMeasurement);

    add(dataPanel,"growx, wrap");
  }

  private void initBtnPanel(){
    buttonPanel = new JPanel(new MigLayout("fillx,align right"));

    btSave = new JButton("Guardar");
    btSave.addActionListener(_-> saveClicked());
    btCancel = new JButton("Cancelar");
    btCancel.addActionListener(_-> ModalManager.hideModal(this));

    buttonPanel.add(btSave, "pushx, align right");
    buttonPanel.add(btCancel);

    add(buttonPanel, "growx");
  }

  private void enableFalse(JTextField... texts){
    for (JTextField tf : texts){
      tf.setEditable(false);
    }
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

  private void saveClicked(){
    if (ftfCost.getValue() == null || ftfPrice.getValue() == null ||
      ftfReserve.getValue() == null || ftfStock.getValue() == null) {
      EventBus.publish(new NotificationSentEvent(
        "Por favor complete todos los campos numéricos",
        Notifications.Type.WARNING
      ));
      return;
    }

    UpdateProductDTO updateDTO = new UpdateProductDTO(
      product.idProduct(),
      new BigDecimal(ftfCost.getValue().toString()),
      new BigDecimal(ftfPrice.getValue().toString()),
      ((Number) ftfReserve.getValue()).intValue(),
      ((Number) ftfStock.getValue()).intValue()
    );

    EventBus.publish(new ProductUpdatedEvent(updateDTO));
    ModalManager.hideModal(this);
  }

  private void populateData(){
    tfIdProduct.setText(product.idProduct().toString());
    tfProductName.setText(product.productName());
    tfBrandName.setText(product.brandName());
    tfProductMeasurement.setText(product.measurementUnit());
    ftfCost.setValue(product.cost());
    ftfPrice.setValue(product.price());
    ftfReserve.setValue(product.reservedQuantity());
    ftfStock.setValue(product.quantity());
  }

  //------//
  private JLabel lbIdProduct, lbProductName, lbBrandName, lbProductMeasurement, lbCost, lbPrice, lbReserve, lbStock;
  private JTextField tfIdProduct, tfProductName, tfBrandName, tfProductMeasurement;
  private JFormattedTextField ftfCost, ftfPrice, ftfReserve, ftfStock;
  private JButton btSave, btCancel;
  private JPanel dataPanel, buttonPanel;
  private final ProductDTO product;
}
