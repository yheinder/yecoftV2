package com.yheinder.yecoft.view.panels.sellers;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.yheinder.yecoft.view.components.table.filters.TableFilters;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class SellerFilterPanel extends JPanel {

  public SellerFilterPanel(JTable table) {
    this.table = table;
    setLayout(new MigLayout("fillx"));
    init();
    add(tfSearch);
    add(btnCreate, "right");
  }

  private void init() {
    tfSearch = new JTextField(20);
    tfSearch.putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, new FlatSVGIcon("icons/search.svg", 0.25f)
        .setColorFilter(new FlatSVGIcon.ColorFilter(_ -> UIManager.getColor("Component.accentColor").brighter())));
    tfSearch.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Buscar vendedor...");
    
    tfSearch.getDocument().addDocumentListener(new DocumentListener() {
        @Override public void insertUpdate(DocumentEvent e) { filter(); }
        @Override public void removeUpdate(DocumentEvent e) { filter(); }
        @Override public void changedUpdate(DocumentEvent e) { filter(); }
        private void filter() { TableFilters.filterTwoColumns(table, tfSearch.getText(), 1, 1); }
    });

    btnCreate = new JButton("Nuevo Vendedor");
    btnCreate.addActionListener(_ -> {
        // Aquí se dispararía el evento para crear el vendedor
    });
  }


  private JTextField tfSearch;
  private JButton btnCreate;
  private final JTable table;
}
