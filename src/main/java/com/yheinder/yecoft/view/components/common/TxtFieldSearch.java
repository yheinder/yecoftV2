package com.yheinder.yecoft.view.components.common;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.yheinder.yecoft.view.components.table.filters.TableFilters;

import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TxtFieldSearch extends JTextField {
  public TxtFieldSearch(JTable table) {
    setColumns(12);

    init(table);
  }

  private void init(JTable table){
    putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,"Buscar");

    putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, new FlatSVGIcon("icons/search.svg",0.25f)
      .setColorFilter(new FlatSVGIcon.ColorFilter(_-> UIManager.getColor("Component.accentColor").brighter())));

    this.getDocument().addDocumentListener(new DocumentListener() {
      @Override
      public void insertUpdate(DocumentEvent e) { agregarFiltro(); }
      @Override
      public void removeUpdate(DocumentEvent e) { agregarFiltro(); }
      @Override
      public void changedUpdate(DocumentEvent e) { agregarFiltro(); }
      private void agregarFiltro(){
        TableFilters.filterTwoColumns(table,getText(),2,3);
      }

    });
  }
}
