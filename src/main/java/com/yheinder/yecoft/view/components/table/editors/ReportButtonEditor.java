package com.yheinder.yecoft.view.components.table.editors;

import com.yheinder.yecoft.event.events.QuoteConvertedEvent;
import com.yheinder.yecoft.event.events.QuotePDFEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.QuoteReviewEvent;
import com.yheinder.yecoft.view.components.table.renders.ReportButtonRender;
import com.yheinder.yecoft.view.panels.modals.ConvertConfirmation;


import javax.swing.AbstractCellEditor;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;
import java.awt.Component;

public class ReportButtonEditor extends AbstractCellEditor implements TableCellEditor {
  private final JPanel ReportsButtonPanel;
  private int currentModelRow;
  private int quoteId;

  public ReportButtonEditor(){
    this.ReportsButtonPanel = new ReportButtonRender();

    ((ReportButtonRender) this.ReportsButtonPanel).getOpenPDF().addActionListener(_->{
      fireEditingStopped();

      openPDF(currentModelRow);
    });

    ((ReportButtonRender) this.ReportsButtonPanel).getReview().addActionListener(_->{
      fireEditingStopped();

      review(currentModelRow);
    });

    ((ReportButtonRender) this.ReportsButtonPanel).getConvert().addActionListener(_->{
      fireEditingStopped();

      convert(currentModelRow);
    });
  }

  public void openPDF(int currentRow){
    System.out.println("openPDF seleccionado en la fila " + currentRow + " con el id de quote: " + quoteId);
    EventBus.publish(new QuotePDFEvent(quoteId));
  }

  public void review(int currentRow){
    System.out.println("review seleccionado en la fila " + currentRow);
    EventBus.publish(new QuoteReviewEvent(quoteId));
  }

  public void convert(int currentRow){
    System.out.println("convert seleccionado en la fila " + currentRow);
    ConvertConfirmation cc = new ConvertConfirmation();

    int confirm = JOptionPane.showConfirmDialog(
      null,
      cc,
      "¿Desea convertir esta cotización en una venta?",
      JOptionPane.OK_CANCEL_OPTION,
      JOptionPane.PLAIN_MESSAGE
    );

    if (confirm != JOptionPane.OK_OPTION) {
      return;
    }

    // Validar datos ingresados en el panel
    if (!cc.isReferenceValid()) {
      JOptionPane.showMessageDialog(
        null,
        "Para pagos en Bolívares, la referencia debe ser un número con exactamente dos decimales (ej. 125.00 o 45.50).",
        "Referencia Inválida",
        JOptionPane.ERROR_MESSAGE
      );
      return;
    }

    EventBus.publish(new QuoteConvertedEvent(
      quoteId,
      cc.getPaymentMethod(),
      cc.getReference()
    ));
  }

  @Override
  public Object getCellEditorValue() {
    return null;
  }

  @Override
  public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
    this.currentModelRow = table.convertRowIndexToModel(row);
    this.quoteId = (int) table.getModel().getValueAt(this.currentModelRow, 0);

    if (table.isRowSelected(row)) {
      ReportsButtonPanel.setBackground(table.getSelectionBackground());
    } else {
      if (row % 2 == 0) {
        ReportsButtonPanel.setBackground(table.getBackground());
      } else {
        ReportsButtonPanel.setBackground(table.getBackground().brighter());
      }
    }

    return ReportsButtonPanel;
  }
}
