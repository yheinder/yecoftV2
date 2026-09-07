package com.yheinder.yecoft.view.components.common;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.yheinder.yecoft.view.components.table.filters.TableFilters;

import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.time.LocalDate;

public class TxtFieldSearch extends JTextField {
  public TxtFieldSearch(JTable table) {
    this.table = table;
    setColumns(12);
    init();
  }

  private void init(){
    putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,"Buscar");

    ClassLoader cl = getClass().getClassLoader();

    putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, new FlatSVGIcon("icons/search.svg",0.25f,cl)
      .setColorFilter(new FlatSVGIcon.ColorFilter(_-> UIManager.getColor("Component.accentColor").brighter())));

    putClientProperty(FlatClientProperties.STYLE, "showClearButton: true");


  }

  public void setFiltro(int a, int b){
    this.getDocument().addDocumentListener(new DocumentListener() {
      @Override
      public void insertUpdate(DocumentEvent e) { agregarFiltro(); }
      @Override
      public void removeUpdate(DocumentEvent e) { agregarFiltro(); }
      @Override
      public void changedUpdate(DocumentEvent e) { agregarFiltro(); }
      private void agregarFiltro(){
        TableFilters.filterTwoColumns(table,getText(),a,b);
      }

    });
  }

  public void setFiltro2(LocalDate[] date, int col){
    this.getDocument().addDocumentListener(new DocumentListener() {
      @Override
      public void insertUpdate(DocumentEvent e) {
        agregarFiltroReporte();
      }

      @Override
      public void removeUpdate(DocumentEvent e) {
        agregarFiltroReporte();
      }

      @Override
      public void changedUpdate(DocumentEvent e) {
        agregarFiltroReporte();
      }

      private void agregarFiltroReporte() {
        TableFilters.filterStringTwoDate(table, getText(), col, date);
      }
    });
  }

  //------//
  private final JTable table;
}
