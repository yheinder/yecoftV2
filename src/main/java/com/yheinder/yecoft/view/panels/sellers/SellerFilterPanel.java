package com.yheinder.yecoft.view.panels.sellers;

import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.event.events.CreateSellerRequestEvent;
import com.yheinder.yecoft.view.components.common.TxtFieldSearch;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;

public class SellerFilterPanel extends JPanel {

  public SellerFilterPanel(JTable table) {
    this.table = table;
    setLayout(new MigLayout("fillx"));
    init();
    add(tfSearch);
    add(btnCreate, "right");
  }

  private void init() {
    tfSearch = new TxtFieldSearch(table);
    tfSearch.setFiltro(1,1);

    btnCreate = new JButton("Nuevo Vendedor");
    btnCreate.addActionListener(_ ->
      EventBus.publish(new CreateSellerRequestEvent())
    );
  }

  private TxtFieldSearch tfSearch;
  private JButton btnCreate;
  private final JTable table;
}
