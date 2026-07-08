package yheinder.filters;

import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import java.util.ArrayList;
import java.util.List;

public class tableFilters {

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

}
