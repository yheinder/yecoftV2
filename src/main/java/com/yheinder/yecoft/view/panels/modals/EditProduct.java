package com.yheinder.yecoft.view.panels.modals;

import com.yheinder.yecoft.util.ui.FieldFormatter;
import com.yheinder.yecoft.util.ui.ModalManager;
import lombok.Getter;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.math.BigDecimal;

@Getter
public class EditProduct extends JPanel {
  public EditProduct() {
    setLayout(new MigLayout("fill","[]","[95%][fill]"));

    dataPanel = new JPanel(new MigLayout("fillx, insets 10 10 5 n", "[]10[grow]"));
    initData();
    buttonPanel = new JPanel(new MigLayout("fillx,align right"));
    initButton();

    add(dataPanel,"growx, wrap");
    add(buttonPanel, "growx");

  }

  private void initData(){
    lbIdProduct = new JLabel("ID Producto");
    lbProductName = new JLabel("Nombre Producto");
    lbBrandName = new JLabel("Marca Producto");
    lbProductMeasurement = new JLabel("Medida Producto");
    lbCost = new JLabel("Costo Producto");
    lbPrice = new JLabel("Precio Producto");
    lbReserve = new JLabel("Reserva Producto");
    lbStock = new JLabel("Stock Producto");

    tfIdProduct = new JTextField(12);
    tfIdProduct.setEnabled(false);
    tfProductName = new JTextField();
    tfBrandName = new JTextField();
    tfProductMeasurement = new JTextField();

    ftfCost = FieldFormatter.decimalFormat();
    //ftfCost.setColumns();
    ftfPrice = FieldFormatter.decimalFormat();
    //ftfPrice.setColumns(10);
    ftfReserve = FieldFormatter.naturalFormat();
    //ftfReserve.setColumns(10);
    ftfStock = FieldFormatter.naturalFormat();
    //ftfStock.setColumns(10);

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
  }

  private void initButton(){
    btSave = new JButton("Guardar");
    btSave.addActionListener(_-> System.out.println("producto actualizado exitosamente"));
    btCancel = new JButton("Cancelar");
    btCancel.addActionListener(e-> ModalManager.hideModal(this));

    buttonPanel.add(btSave, "pushx, align right");
    buttonPanel.add(btCancel);
  }

  public int getFtfStock() {
    return (Integer) ftfStock.getValue();
  }

  public int getFtfReserve() {
    return (Integer) ftfReserve.getValue();
  }

  public BigDecimal getFtfPrice() {
    return BigDecimal.valueOf(((Number)ftfPrice.getValue()).doubleValue());
  }

  public BigDecimal getFtfCost() {
    return BigDecimal.valueOf(((Number)ftfCost.getValue()).doubleValue());
  }

  public String getTfProductMeasurement() {
    return tfProductMeasurement.getText();
  }

  public String getTfBrandName() {
    return tfBrandName.getText();
  }

  public String getTfProductName() {
    return tfProductName.getText();
  }

  public Integer getTfIdProduct() {
    return Integer.valueOf(tfIdProduct.getText());
  }

  //------//
  private JLabel lbIdProduct, lbProductName, lbBrandName, lbProductMeasurement, lbCost, lbPrice, lbReserve, lbStock;
  private JTextField tfIdProduct, tfProductName, tfBrandName, tfProductMeasurement;
  private JFormattedTextField ftfCost, ftfPrice, ftfReserve, ftfStock;
  private JButton btSave, btCancel;
  private final JPanel dataPanel, buttonPanel;
}
