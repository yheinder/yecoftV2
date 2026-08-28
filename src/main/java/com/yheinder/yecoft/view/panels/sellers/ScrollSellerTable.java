package com.yheinder.yecoft.view.panels.sellers;

import com.yheinder.yecoft.dto.SellerReportDTO;
import com.yheinder.yecoft.view.components.table.models.SellerTableModel;
import lombok.Getter;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.math.BigDecimal;
import java.util.List;

@Getter
public class ScrollSellerTable extends JScrollPane {

  public ScrollSellerTable() {
    init();
  }

  private void init() {
    sellerTable = new JTable(new SellerTableModel());
    sellerTable.setRowHeight(35);

    TableColumnModel columnModel = sellerTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(50);

    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

    sellerTable.setDefaultRenderer(Integer.class, centerRenderer);
    sellerTable.setDefaultRenderer(Long.class, centerRenderer);
    sellerTable.setDefaultRenderer(BigDecimal.class, centerRenderer);
    sellerTable.setDefaultRenderer(String.class, centerRenderer);

    setViewportView(sellerTable);
  }

  public void setSellerData(List<SellerReportDTO> list) {
    var model = (SellerTableModel) sellerTable.getModel();
    model.setSellerData(list);
  }

  private JTable sellerTable;
}
