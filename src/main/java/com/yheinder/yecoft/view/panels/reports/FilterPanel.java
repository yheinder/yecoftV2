package com.yheinder.yecoft.view.panels.reports;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import net.miginfocom.swing.MigLayout;
import raven.datetime.DatePicker;
import com.yheinder.yecoft.view.components.table.filters.TableFilters;

import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class FilterPanel extends JPanel {
  public FilterPanel(JTable table){
    this.table= table;
    setLayout(new MigLayout("fillx"));
    init();

    add(tfFilter);
    add(lbFilterDate,"pushx,right");
    add(ftfDateFilter);
  }

  private void init(){
    tfFilter= new JTextField(10);
    tfFilter.putClientProperty(FlatClientProperties.TEXT_FIELD_LEADING_ICON, new FlatSVGIcon("icons/search.svg", 0.25f)
      .setColorFilter(new FlatSVGIcon.ColorFilter(_-> UIManager.getColor("Component.accentColor").brighter())));
    tfFilter.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT,"Buscar...");

    lbFilterDate = new JLabel("Filtrar por Fecha");
    ftfDateFilter = new JFormattedTextField();
    ftfDateFilter.setColumns(20);
    date = new DatePicker();
    date.setCloseAfterSelected(true);
    date.setDateSelectionMode(DatePicker.DateSelectionMode.BETWEEN_DATE_SELECTED);
    date.setSeparator(" a ");
    date.setEditor(ftfDateFilter);

    tfFilter.getDocument().addDocumentListener(rowFilter);
    ftfDateFilter.getDocument().addDocumentListener(rowFilter);

  }

  private final DocumentListener rowFilter = new DocumentListener() {
    @Override
    public void insertUpdate(DocumentEvent e) { agregarFiltroReporte(); }

    @Override
    public void removeUpdate(DocumentEvent e) { agregarFiltroReporte(); }

    @Override
    public void changedUpdate(DocumentEvent e) { agregarFiltroReporte(); }

    private void agregarFiltroReporte(){ TableFilters.filterStringTwoDate(table,tfFilter.getText(), date.getSelectedDateRange()); }
  };

  private final JTable table;
  private DatePicker date;
  private JTextField tfFilter;
  private JLabel lbFilterDate;
  private JFormattedTextField ftfDateFilter;
}
