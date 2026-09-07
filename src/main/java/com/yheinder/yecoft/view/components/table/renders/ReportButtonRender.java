package com.yheinder.yecoft.view.components.table.renders;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import lombok.Getter;
import net.miginfocom.swing.MigLayout;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;
import java.awt.Color;
import java.awt.Component;

@Getter
public class ReportButtonRender extends JPanel implements TableCellRenderer {
  private final JButton openPDF,review, convert;

  public ReportButtonRender(){
    setLayout(new MigLayout("fill, insets 5 n 5 n"));

    openPDF = new JButton();
    review = new JButton();
    convert = new JButton();

    try {
      // Obtenemos el ClassLoader de tu propia clase
      ClassLoader cl = getClass().getClassLoader();

      openPDF.setIcon(new FlatSVGIcon("icons/pdf.svg", 0.02f, cl)
        .setColorFilter(new FlatSVGIcon.ColorFilter(_ -> new Color(223, 13, 13).brighter())));

      review.setIcon(new FlatSVGIcon("icons/review.svg", 0.02f, cl)
        .setColorFilter(new FlatSVGIcon.ColorFilter(_ -> new Color(1, 118, 223).brighter())));

      convert.setIcon(new FlatSVGIcon("icons/sale_tag.svg", 0.03f, cl)
        .setColorFilter(new FlatSVGIcon.ColorFilter(_ -> new Color(55, 197, 46).brighter())));

    } catch (Exception e) {
      throw new RuntimeException(e);
    }

    openPDF.putClientProperty(FlatClientProperties.STYLE,
        "foreground: #fff5f5;" +
        "arc: 99;" +
        "borderWidth: 0;" +
        "focusWidth: 0;"
    );

    review.putClientProperty(FlatClientProperties.STYLE,
      "foreground: #fff5f5;" +
        "arc: 99;" +
        "borderWidth: 0;" +
        "focusWidth: 0;"
    );

    convert.putClientProperty(FlatClientProperties.STYLE,
      "foreground: #fff5f5;" +
        "arc: 99;" +
        "borderWidth: 0;" +
        "focusWidth: 0;"
    );

    add(openPDF,"pushx");
    add(review,"pushx");
    add(convert,"pushx");
  }

  @Override
  public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
    if (table.isRowSelected(row)) {
      setBackground(table.getSelectionBackground());
    } else {
      if (row % 2 == 0) {
        setBackground(table.getBackground());
      } else {
        setBackground(table.getBackground().brighter());
      }
    }
    return this;
  }
}
