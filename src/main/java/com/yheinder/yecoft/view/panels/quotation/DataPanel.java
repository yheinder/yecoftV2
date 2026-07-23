package com.yheinder.yecoft.view.panels.quotation;

import com.formdev.flatlaf.extras.components.FlatComboBox;
import net.miginfocom.swing.MigLayout;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;
import javax.swing.JTextField;

public class DataPanel extends JPanel {
  public DataPanel(){
    setLayout(new MigLayout("fillx","[]5[grow]","[]10[]"));
    initVariables();

    add(lbDate,"trailing");
    add(tfDate,"growx , wrap");

    add(lbName);
    add(tfName,"growx, wrap");

    add(lbClient);
    add(tfClient,"growx, wrap");

    add(lbGender);
    add(rbFemale,"split 2,growx");
    add(rbMale,"growx, wrap");

    add(lbSeller);
    add(cbSeller,"growx, wrap");

    add(lbSold);
    add(rbSold,"split 2, growx");
    add(rbNotSold,"growx, wrap");

    add(lbPayMethod);
    add(cbPayMethod,"growx,wrap");

    add(lbReference);
    add(tfReference,"growx, wrap");


    add(new JSeparator(),"span,pushy, growx,bottom,wrap");
    add(lbProductQuantity);
    add(tfProductQuantity,"growx, wrap");

    add(lbTotalPrice);
    add(tfTotalPrice,"growx");


  }

  private void initVariables(){
    lbDate = new JLabel("Fecha Cotización");
    lbName = new JLabel("Nombre");
    lbClient = new JLabel("Cliente");
    lbGender = new JLabel("Género");
    lbSold = new JLabel("Vendida");
    lbSeller = new JLabel("Vendedor");
    lbPayMethod = new JLabel("Forma de Pago");
    lbReference = new JLabel("Referencia");
    lbProductQuantity = new JLabel("Cantidad de Productos");
    lbTotalPrice = new JLabel("Precio total");

    tfDate = new JTextField();
    tfDate.setEnabled(false);
    tfDate.setEditable(false);

    tfName = new JTextField();
    tfName.setEditable(false);

    tfClient = new JTextField();

    tfReference = new JTextField("N/A");
    tfReference.setEditable(false);

    tfProductQuantity = new JTextField();
    tfProductQuantity.setEditable(false);

    tfTotalPrice = new JTextField();
    tfTotalPrice.setEditable(false);

    rbFemale = new JRadioButton("Femenino");
    rbFemale.setSelected(true);
    rbMale = new JRadioButton("Masculino");

    bgGender = new ButtonGroup();
    bgGender.add(rbFemale);
    bgGender.add(rbMale);

    rbNotSold = new JRadioButton("No");
    rbNotSold.setSelected(true);
    rbSold = new JRadioButton("Si");

    bgSold = new ButtonGroup();
    bgSold.add(rbNotSold);
    bgSold.add(rbSold);


    cbSeller = new FlatComboBox<>();
    //cbSeller.init()
    //cbSeller.setSelectedIndex(0);

    cbPayMethod = new FlatComboBox<>();
    //cbPayMethod
    //cbPayMethod.setSelectedIndex(0);

    rbMale.addActionListener(_ -> getGenderSelect());
    rbFemale.addActionListener(_-> getGenderSelect());
  }

  public String getTfDateText() {
    return tfDate.getText();
  }

  public String getTfNameText() {
    return tfName.getText();
  }

  public String getTfClientText() {
    return tfClient.getText();
  }

  public String getTfReferenceText() {
    return tfReference.getText();
  }

  public String getTfProductQuantityText() {
    return tfProductQuantity.getText();
  }

  public String getTfTotalPriceText() {
    return tfTotalPrice.getText();
  }

  public String getGenderSelect(){
    return rbFemale.isSelected() ? "Femenino" : "Masculino";
  }

  private JLabel lbDate, lbName, lbClient, lbGender, lbSold, lbSeller, lbPayMethod, lbReference, lbProductQuantity, lbTotalPrice;
  private JTextField tfDate,tfName,tfClient, tfReference, tfProductQuantity, tfTotalPrice;
  private JRadioButton rbFemale, rbMale;
  private ButtonGroup bgGender, bgSold;
  private JRadioButton rbSold, rbNotSold;
  private FlatComboBox<String> cbSeller, cbPayMethod;
}