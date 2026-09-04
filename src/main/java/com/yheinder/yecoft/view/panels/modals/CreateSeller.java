package com.yheinder.yecoft.view.panels.modals;

import com.formdev.flatlaf.FlatClientProperties;
import com.yheinder.yecoft.dto.NewSellerDTO;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.events.SellerCreatedEvent;
import com.yheinder.yecoft.util.ui.ModalManager;
import net.miginfocom.swing.MigLayout;
import raven.toast.Notifications;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CreateSeller extends JPanel {
  public CreateSeller() {
    setLayout(new MigLayout("fill"));
    initUI();
    initBtPanel();
  }

  private void initUI() {
    dataPanel = new JPanel(new MigLayout("fill, insets 5 n 5 n"));
    lbSellerName = new JLabel("Nombre del vendedor");
    tfName = new JTextField(12);

    dataPanel.add(lbSellerName,"wrap 2");
    dataPanel.add(tfName);
    initStyle();

    add(dataPanel,"wrap");
  }

  private void initBtPanel(){
    buttonPanel = new JPanel(new MigLayout("fill, insets n 10 n n"));

    btSave = new JButton("Guardar");
    btSave.addActionListener(_-> saveClicked());
    btCancel = new JButton("Cancelar");
    btCancel.addActionListener(_-> ModalManager.hideModal(this));

    buttonPanel.add(btSave, "pushx, align right");
    buttonPanel.add(btCancel);

    add(buttonPanel, "growx");
  }

  private void saveClicked(){
    if (tfName.getText().trim().isBlank()){
      EventBus.publish(new NotificationSentEvent("Campo de nombre es obligatorio", Notifications.Type.ERROR));
      return;
    }
    String sellerName = tfName.getText().replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]", "");
    EventBus.publish(
      new SellerCreatedEvent(new NewSellerDTO(sellerName))
    );
    ModalManager.hideModal(this);
  }

  private void initStyle(){
    tfName.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Ingrese el nombre...");
  }

  private JTextField tfName;
  private JLabel lbSellerName;
  private JButton btSave, btCancel;
  private JPanel dataPanel,buttonPanel;
}
