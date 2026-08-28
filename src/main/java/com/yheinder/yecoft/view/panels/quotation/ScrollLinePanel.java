package com.yheinder.yecoft.view.panels.quotation;

import com.yheinder.yecoft.event.EventListener;
import com.yheinder.yecoft.event.events.LineRowDeletedEvent;
import com.yheinder.yecoft.dto.LineProductDTO;
import com.yheinder.yecoft.event.events.RefreshEvent;
import com.yheinder.yecoft.event.EventBus;
import com.yheinder.yecoft.util.ILifeCycle;
import com.yheinder.yecoft.view.components.table.editors.DeleteButtonEditor;
import com.yheinder.yecoft.view.components.table.models.LineTableModel;
import com.yheinder.yecoft.view.components.table.renders.DeleteButtonRender;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;
import java.math.BigDecimal;
import java.util.List;

public class ScrollLinePanel extends JScrollPane implements ILifeCycle {
  public ScrollLinePanel(){
    setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    init();
    EventBus.subscribe(LineProductDTO.class, addRowListener);
    EventBus.subscribe(LineRowDeletedEvent.class, deleteRowListener);
    EventBus.subscribe(RefreshEvent.class, refreshTableListener);
    setViewportView(lineTable);
  }

  private void init(){
    model = new LineTableModel();
    lineTable = new JTable(model);
    lineTable.setAutoCreateRowSorter(false);
    lineTable.getTableHeader().setReorderingAllowed(false);
    lineTable.setRowHeight(35);

    TableColumnModel columnModel = lineTable.getColumnModel();
    columnModel.getColumn(0).setMaxWidth(30);
    columnModel.getColumn(1).setMinWidth(120);
    columnModel.getColumn(2).setMaxWidth(80);
    columnModel.getColumn(3).setMinWidth(100);
    columnModel.getColumn(3).setMaxWidth(110);
    columnModel.getColumn(4).setMaxWidth(120);
    columnModel.getColumn(5).setMinWidth(120);
    columnModel.getColumn(5).setMaxWidth(120);

    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

    lineTable.setDefaultRenderer(Integer.class, centerRenderer);
    lineTable.setDefaultRenderer(String.class,centerRenderer);
    lineTable.setDefaultRenderer(BigDecimal.class,centerRenderer);

    lineTable.getColumnModel().getColumn(5).setCellRenderer(new DeleteButtonRender());
    lineTable.getColumnModel().getColumn(5).setCellEditor(new DeleteButtonEditor());

  }

  public void addRow(LineProductDTO product){
    model.addRow(product);
  }

  public void deleteRow(LineRowDeletedEvent line){
    model.deleteRow(line);
  }

  public List<LineProductDTO> getSelectedProducts(){
    return model.getLines();
  }

  public void  refreshTable(RefreshEvent f){
    model.refreshData();
  }

  @Override
  public void cleanup(){
    EventBus.unsubscribe(LineProductDTO.class, addRowListener);
    EventBus.unsubscribe(LineRowDeletedEvent.class, deleteRowListener);
    EventBus.unsubscribe(RefreshEvent.class, refreshTableListener);
  }

  //------//
  private LineTableModel model;
  private JTable lineTable;

  private final EventListener<LineProductDTO> addRowListener = this::addRow;
  private final EventListener<LineRowDeletedEvent> deleteRowListener = this::deleteRow;
  private final EventListener<RefreshEvent> refreshTableListener = this::refreshTable;
}
