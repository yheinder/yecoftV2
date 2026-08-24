package com.yheinder.yecoft.view.panels.modals;

import net.miginfocom.swing.MigLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ConvertConfirmation extends JPanel {

  private JComboBox<String> cbPaymentMethod;
  private JTextField txtReference;

  public ConvertConfirmation() {
    setLayout(new MigLayout("wrap 2, fillx, insets 10", "[][grow, fill]"));
    initComponents();
  }

  private void initComponents() {
    cbPaymentMethod = new JComboBox<>(new String[]{"DIVISAS", "BOLIVARES"});
    txtReference = new JTextField("N/A");
    txtReference.setEnabled(false); // Deshabilitado por defecto para DIVISAS

    // Manejo del cambio en el combo
    cbPaymentMethod.addActionListener(e -> {
      String selected = (String) cbPaymentMethod.getSelectedItem();
      if ("DIVISAS".equals(selected)) {
        txtReference.setText("N/A");
        txtReference.setEnabled(false);
      } else {
        txtReference.setText("");
        txtReference.setEnabled(true);
        txtReference.requestFocusInWindow();
      }
    });

    add(new JLabel("Método de Pago:"));
    add(cbPaymentMethod, "growx");
    add(new JLabel("Referencia:"));
    add(txtReference, "growx");
  }

  // --- Métodos de extracción y validación ---

  public String getPaymentMethod() {
    return (String) cbPaymentMethod.getSelectedItem();
  }

  public String getReference() {
    return txtReference.getText().trim();
  }

  /**
   * Valida la referencia únicamente si el metodo seleccionado es BOLIVARES.
   * Exige un formato numérico con dos decimales (ej. 100.00 o 45.50).
   */
  public boolean isReferenceValid() {
    if ("BOLIVARES".equals(getPaymentMethod())) {
      return getReference().matches("^\\d+\\.\\d{2}$");
    }
    return true;
  }
}
