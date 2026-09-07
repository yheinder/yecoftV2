package com.yheinder.yecoft.view.panels.reports;

import com.yheinder.yecoft.view.components.common.TxtFieldSearch;
import net.miginfocom.swing.MigLayout;
import raven.datetime.DatePicker;
import com.yheinder.yecoft.view.components.table.filters.TableFilters;

import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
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
    tfFilter = new TxtFieldSearch(table);


    lbFilterDate = new JLabel("Filtrar por Fecha");
    ftfDateFilter = new JFormattedTextField();
    ftfDateFilter.setColumns(20);
    date = new DatePicker();
    date.setCloseAfterSelected(true);
    date.setDateSelectionMode(DatePicker.DateSelectionMode.BETWEEN_DATE_SELECTED);
    date.setSeparator(" a ");
    date.setEditor(ftfDateFilter);

    tfFilter.setFiltro2(date.getSelectedDateRange(),1);
    ftfDateFilter.getDocument().addDocumentListener(rowFilter);
  }

  private final DocumentListener rowFilter = new DocumentListener() {
    @Override
    public void insertUpdate(DocumentEvent e) { agregarFiltroReporte(); }

    @Override
    public void removeUpdate(DocumentEvent e) { agregarFiltroReporte(); }

    @Override
    public void changedUpdate(DocumentEvent e) { agregarFiltroReporte(); }

    private void agregarFiltroReporte(){ TableFilters.filterStringTwoDate(table,tfFilter.getText(),1, date.getSelectedDateRange()); }
  };

  private final JTable table;
  private DatePicker date;
  private TxtFieldSearch tfFilter;
  private JLabel lbFilterDate;
  private JFormattedTextField ftfDateFilter;
}
