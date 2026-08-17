package com.yheinder.yecoft.view.panels.modals;

import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.util.ui.FieldFormatter;
import com.yheinder.yecoft.util.ui.ModalManager;
import net.miginfocom.swing.MigLayout;
import raven.toast.Notifications;

import javax.swing.JButton;

import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class SplPriceAndQuantity extends JPanel {
  public SplPriceAndQuantity(int reserve, int stock) {
    this.reserve = reserve;
    this.stock= stock;
    setLayout(new MigLayout("fill", "[]","[95%]5[fill]"));

    dataPanel = new JPanel(new MigLayout("fillx, insets 5 10 n n","[]5[]"));
    buttonPanel = new JPanel(new MigLayout("fill"));

    initPanels();

    add(dataPanel,"wrap");
    add(buttonPanel);
  }

  private void initPanels(){
    lbSpecialPrice = new JLabel("Precio Especial");
    lbQuantity = new JLabel("Cantidad");
    ftfQuantity = FieldFormatter.naturalFormat();
    ftfQuantity.setColumns(10);
    ftfSpecialPrice = FieldFormatter.decimalFormat();
    ftfSpecialPrice.setColumns(10);

    dataPanel.add(lbQuantity, "trailing");
    dataPanel.add(ftfQuantity,"wrap");
    dataPanel.add(lbSpecialPrice,"trailing");
    dataPanel.add(ftfSpecialPrice);

    btnAdd = new JButton("Agregar Producto");
    btnAdd.addActionListener(_->{
      if (!checkFields()) {
        if (!invalidValues()) {
          fields[0] = ftfQuantity.getValue();
          fields[1] = ftfSpecialPrice.getValue();
          ModalManager.hideModal(this);
        }else{
          EventBus.publish(new NotificationSentEvent("Cantidad ingresada no valida, supera la cantidad de reserva y stock", Notifications.Type.ERROR));
        }
      }else{
        EventBus.publish(new NotificationSentEvent("Por favor ingrese cantidad de productos", Notifications.Type.ERROR));
      }
    });
    btnCancel = new JButton("Cancelar");
    btnCancel.addActionListener(_-> ModalManager.hideModal(this));
    buttonPanel.add(btnAdd,"pushx , right");
    buttonPanel.add(btnCancel);
  }

  public Object[] getFields() {
    return fields;
  }

  public boolean checkFields(){
    return ftfQuantity.getValue().equals(0);
  }

  public boolean invalidValues(){
    int availableRest = this.stock - this.reserve;
    return (int)ftfQuantity.getValue() > availableRest;
  }

  //------//
  private JLabel lbSpecialPrice, lbQuantity;
  private JFormattedTextField ftfSpecialPrice, ftfQuantity;
  private final JPanel dataPanel, buttonPanel;
  private JButton btnAdd, btnCancel;
  private final Object[] fields = new Object[2];
  private final int reserve,stock;
}
