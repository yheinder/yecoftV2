package com.yheinder.yecoft.view.panels.modals;

import com.formdev.flatlaf.FlatClientProperties;
import com.yheinder.yecoft.dto.QuoteReportDTO;
import com.yheinder.yecoft.view.components.table.models.ReportProductTableModel;
import com.yheinder.yecoft.view.panels.quotation.ScrollLinePanel;
import net.miginfocom.swing.MigLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.TableColumnModel;
import java.awt.Dimension;

public class ReportModal extends JPanel {
  public ReportModal(QuoteReportDTO report){
    setLayout(new MigLayout("fillx",
      "[]10[grow]"));
    init();
    styleComponents();

    loadData(report);

    TableColumnModel columnModel = table.getColumnModel();
    columnModel.getColumn(0).setPreferredWidth(110); // Producto (más ancho)
    columnModel.getColumn(1).setMaxWidth(40);  // Cantidad
    columnModel.getColumn(2).setMaxWidth(50);  // P. Unitario
    columnModel.getColumn(3).setMaxWidth(70); // Sub Total
  }

  private void init(){
    lbIdQuote = new JLabel("ID Cotizacion");
    lbQuoteName = new JLabel("Nombre Cotización");
    lbClient = new JLabel("Cliente");
    lbGender = new JLabel("Genero");
    lbSeller = new JLabel("Vendedor");
    lbPrice = new JLabel("Precio Total");
    lbDate = new JLabel("Fecha Creación");
    lbSold = new JLabel("Vendida");
    lbSoldDate = new JLabel("Fecha Venta");
    lbPayMethod = new JLabel("Método Pago");
    lbReference = new JLabel("Referencia");
    lbTxtDate = new JLabel();

    tfIdQuote = new JTextField();
    tfQuoteName = new JTextField();
    tfClient = new JTextField();
    tfGender = new JTextField();
    tfSeller = new JTextField();
    tfPrice = new JTextField();
    tfSold = new JTextField();
    tfSoldDate = new JTextField();
    tfPayMethod = new JTextField();
    tfReference = new JTextField();

    table = new JTable();
    // 1. Configurar la altura de las filas (opcional, pero ayuda al cálculo exacto)
    table.setRowHeight(20);

// 2. Calcular la altura para 10 filas + la cabecera
    int visibleRows = 6;
    int headerHeight = table.getTableHeader().getPreferredSize().height;
    int preferredHeight = (table.getRowHeight() * visibleRows) + headerHeight;

// 3. Aplicar el tamaño preferido al viewport de la tabla
    table.setPreferredScrollableViewportSize(new Dimension(
      320,
      preferredHeight
    ));

// 4. Asegurar que el JScrollPane gestione el scroll vertical
    productTable = new ScrollLinePanel();
    productTable.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    productTable.setViewportView(table);


    add(lbDate,"split, span 3, pushx, right");
    add(lbTxtDate,"wrap 1");
    add(new JSeparator(), "span 3,growx, bottom, wrap");

    add(lbIdQuote,"pushx");
    add(lbQuoteName,"wrap 1");

    add(tfIdQuote, "pushx, growx");
    add(tfQuoteName,"pushx, growx, wrap 10");

    add(lbClient,"wrap 1");
    add(tfClient,"pushx, growx, span 3,wrap 10");

    add(lbGender,"pushx, wrap 1");
    add(tfGender,"growx, span 3, wrap 10");


    add(lbSeller,"pushx, wrap 1");
    add(tfSeller,"pushx, span 2, growx, wrap 10");

    add(lbSold);
    add(lbSoldDate, "wrap 1");

    add(tfSold,"growx");
    add(tfSoldDate,"growx, wrap 10");

    add(lbPayMethod);
    add(lbReference,"wrap 1");

    add(tfPayMethod,"growx");
    add(tfReference,"pushx, growx, wrap 10");

    add(new JSeparator(), "span 3, growx, pushy, bottom, wrap 10");

    add(productTable, "span 3, growx, wrap 10");

    add(lbPrice,"wrap 1");
    add(tfPrice,"pushx,growx,wrap");
  }

  private void styleComponents(){
    applyLabelStyle(lbIdQuote, lbQuoteName, lbClient, lbGender, lbSeller, lbPrice, lbDate, lbSold, lbSoldDate, lbPayMethod, lbReference);

    applyTextFieldStyle(tfIdQuote, tfQuoteName, tfClient, tfGender, tfSeller, tfPrice, tfSold, tfSoldDate, tfPayMethod, tfReference);
  }

  private void applyLabelStyle(JLabel... labels) {
    for (JLabel label : labels) {
      label.putClientProperty(FlatClientProperties.STYLE,
          "font: bold +1;"
      );
    }
  }

  private void applyTextFieldStyle(JTextField... textFields) {
    for (JTextField tf : textFields) {
      tf.setEditable(false);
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

  private void loadData(QuoteReportDTO data){
    lbTxtDate.setText(data.date());
    tfIdQuote.setText(data.idQuotation().toString());
    tfQuoteName.setText(data.quotationName());
    tfClient.setText(data.client());
    tfGender.setText(
      data.gender() ? "FEMENINO" : "MASCULINO"
    );
    tfSeller.setText(data.sellerName());

    if (data.sold()){
      tfSold.setText("SI");
      tfSoldDate.setText(data.soldDate());
      tfPayMethod.setText(data.payMethod());
      tfReference.setText(data.payMethod().equalsIgnoreCase("Divisa") ? "N/A" : data.reference() );
    }else{
      tfSold.setText("NO");
      tfSoldDate.setText("SIN VENDER");
      tfPayMethod.setText("N/A");
      tfReference.setText("N/A");
    }


    tfPrice.setText(data.totalPrice().toString());

    table.setModel(new ReportProductTableModel(data.products()));
  }

  //---VARIABLES---//
  private JLabel lbIdQuote, lbQuoteName, lbClient, lbGender, lbSeller, lbPrice, lbDate, lbSold, lbSoldDate, lbPayMethod, lbReference;
  private JTextField tfQuoteName, tfIdQuote, tfClient, tfGender, tfSeller, tfSold, tfSoldDate, tfPrice, tfPayMethod, tfReference;
  private JLabel lbTxtDate;
  private ScrollLinePanel productTable;
  private JTable table;
}
