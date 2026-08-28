package com.yheinder.yecoft.view.panels.sellers;

import com.yheinder.yecoft.dto.SellerReportDTO;
import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;
import java.util.List;

public class Seller extends JPanel {
  public Seller() {
    setLayout(new MigLayout("fill, insets n 8 n n", "fill", "[][90%]"));
    init();

    add(filterPanel, "grow, wrap");
    add(scrollSellerTable, "grow");
  }

  private void init() {
    scrollSellerTable = new ScrollSellerTable();
    filterPanel = new SellerFilterPanel(scrollSellerTable.getSellerTable());
  }

  public void setSellerData(List<SellerReportDTO> list) {
    scrollSellerTable.setSellerData(list);
  }


  private SellerFilterPanel filterPanel;
  private ScrollSellerTable scrollSellerTable;
}
