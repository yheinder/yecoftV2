package com.yheinder.yecoft.view.panels.quotation;

import com.formdev.flatlaf.extras.components.FlatComboBox;
import com.yheinder.yecoft.dto.CounterDTO;
import com.yheinder.yecoft.dto.DeleteLineDTO;
import com.yheinder.yecoft.dto.LineProductDTO;
import com.yheinder.yecoft.dto.SellerDTO;
import com.yheinder.yecoft.event.EventBus;
import net.miginfocom.swing.MigLayout;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DataPanel extends JPanel {
  public DataPanel(){
    setLayout(new MigLayout("fillx,insets 20 10 n 10","[]5[grow]","[]10[]"));
    initVariables();

    add(lbDate);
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
    tfProductQuantity.setText("0");
    add(lbProductQuantity);
    add(tfProductQuantity,"growx, wrap");

    tfTotalPrice.setText("0");
    add(lbTotalPrice);
    add(tfTotalPrice,"growx");

    EventBus.subscribe(LineProductDTO.class, this::addProduct);
    EventBus.subscribe(DeleteLineDTO.class, this::deleteLine);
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

    tfDate = new JTextField(15);
    tfDate.setText(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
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

    rbFemale = new JRadioButton("F");
    rbFemale.setSelected(true);
    rbMale = new JRadioButton("M");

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

    cbPayMethod = new FlatComboBox<>();
    cbPayMethod.addItem("Bolivares");
    cbPayMethod.addItem("Divisa");
    cbPayMethod.setSelectedIndex(1);

    cbPayMethod.addActionListener(_->{
      if (cbPayMethod.getSelectedIndex() == 0){
        tfReference.setEditable(true);
        tfReference.setEnabled(true);
        tfReference.setText("");
      }else{
        tfReference.setEditable(false);
        tfReference.setEnabled(false);
        tfReference.setText("N/A");
      }
    });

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

  public void addProduct(LineProductDTO line){
    int newTotalItems = Integer.parseInt(getTfProductQuantityText()) + line.quantity();
    tfProductQuantity.setText(String.valueOf(newTotalItems));

    int quantity = line.quantity();
    BigDecimal price = line.price();
    BigDecimal priceToAdd = price.multiply(new BigDecimal(quantity));
    BigDecimal newTotalPrice = new BigDecimal(getTfTotalPriceText()).add(priceToAdd);
    newTotalPrice = newTotalPrice.setScale(2, RoundingMode.HALF_UP);
    tfTotalPrice.setText(newTotalPrice.toString());
  }

  public void deleteLine(DeleteLineDTO line){
    int newTotalItems = Integer.parseInt(getTfProductQuantityText()) - line.quantityToSubtract();
    tfProductQuantity.setText(String.valueOf(newTotalItems));

    BigDecimal newTotalPrice =  new BigDecimal(getTfTotalPriceText()).subtract(line.priceToSubtract());
    System.out.println("newTotalPrice: " + newTotalPrice);
    newTotalPrice = newTotalPrice.setScale(2,RoundingMode.HALF_UP);
    tfTotalPrice.setText(newTotalPrice.toString());
  }

  public void setPanelData(List<SellerDTO> list, CounterDTO counter){
    for (SellerDTO seller: list){
      cbSeller.addItem(seller.sellerName());
    }
    if (counter.count() < 1) {
      tfName.setText(counter.year() + "-"+ String.format("%03d",1));
    }else{
      tfName.setText(counter.year() + "-"+ String.format("%03d",counter.count()+1));
    }
  }

  private JLabel lbDate, lbName, lbClient, lbGender, lbSold, lbSeller, lbPayMethod, lbReference, lbProductQuantity, lbTotalPrice;
  private JTextField tfDate,tfName,tfClient, tfReference, tfProductQuantity, tfTotalPrice;
  private JRadioButton rbFemale, rbMale;
  private ButtonGroup bgGender, bgSold;
  private JRadioButton rbSold, rbNotSold;
  private FlatComboBox<String> cbSeller, cbPayMethod;
}