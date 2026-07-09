package yheinder.view.components.paneles.reports;

import net.miginfocom.swing.MigLayout;

import javax.swing.JPanel;

public class report extends JPanel {
  public report(){
    setLayout(new MigLayout("fill, insets n 8 n n","fill","[][90%]"));
    init();

    add(filterPane,"grow,wrap");
    add(scrollReport,"grow");

  }

  private void init(){
    scrollReport = new scrollReportTable();
    filterPane = new filterPanel(scrollReport.getReportTable());
  }

  private filterPanel filterPane;
  private scrollReportTable scrollReport;

}
