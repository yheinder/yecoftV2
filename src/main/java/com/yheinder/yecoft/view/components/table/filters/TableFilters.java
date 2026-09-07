package com.yheinder.yecoft.view.components.table.filters;

import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TableFilters {

  /**
   * Filter a JTable in base two columns.
   * @param table JTable to Filter.
   * @param text String to search
   * @param colA first column index
   * @param colB second column index
   */
  public static void filterTwoColumns(JTable table, String text, int colA, int colB ){
    TableModel model = table.getModel();
    TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
    table.setRowSorter(sorter);

    for (int i = 0; i < table.getColumnCount(); i++) {
      sorter.setSortable(i, i != 0 && i != 5);
    }

    if (text.trim().isEmpty()) {
      sorter.setRowFilter(null);
    } else {
      //"?i^" to ignore upper and lower case from the beginning of the text
      RowFilter<TableModel, Object> filtro1 = RowFilter.regexFilter("(?i)^" + text, colA);
      RowFilter<TableModel, Object> filtro2 = RowFilter.regexFilter("(?i)^" + text, colB);

      List<RowFilter<TableModel, Object>> filtros = new ArrayList<>();
      filtros.add(filtro1);
      filtros.add(filtro2);

      sorter.setRowFilter(RowFilter.orFilter(filtros));
    }
  }

  public static void filterStringTwoDate(JTable table, String text,int col, LocalDate[] dates){
    TableModel model = table.getModel();
    TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
    table.setRowSorter(sorter);
    List<RowFilter<TableModel,Object>> Filtros = new ArrayList<>();

    for (int i = 0; i < table.getColumnCount(); i++) {
      sorter.setSortable(i, i != 2 && i != 3 && i != 4 && i != 7);
    }

    if (text != null && !text.trim().isEmpty()){
      RowFilter<TableModel, Object> filtro1 = RowFilter.regexFilter("(?i)^" + text, col);
      Filtros.add(filtro1);
    }

    if(dates != null && dates.length >= 2 && dates[0] != null && dates[1]!= null){
      RowFilter <TableModel,Object> filterDates = new RowFilter<>() {
        @Override
        public boolean include(Entry<? extends TableModel, ?> entry) {
          Object value = entry.getValue(3);

          if (value == null) return false;

          LocalDate date;
          try {
            date = LocalDate.parse(value.toString());
          }catch (Exception e){
            return false;
          }

          return !date.isBefore(dates[0]) && !date.isAfter(dates[1]);
        }
      };

      Filtros.add(filterDates);
    }

    if (Filtros.isEmpty()){
      sorter.setRowFilter(null);
    }else{
      sorter.setRowFilter(RowFilter.andFilter(Filtros));
    }
  }
}
