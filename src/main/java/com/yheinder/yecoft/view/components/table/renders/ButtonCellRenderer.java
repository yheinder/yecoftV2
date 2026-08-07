package com.yheinder.yecoft.view.components.table.renders;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;
import java.awt.Color;
import java.awt.Component;
import java.awt.GridBagLayout;

public class ButtonCellRenderer extends JPanel implements TableCellRenderer {
  private final JButton boton;

  public ButtonCellRenderer() {
    setLayout(new GridBagLayout());
    setOpaque(true);

    boton = new JButton("Eliminar");

    // 1. Cargar el ícono desde la carpeta icons en resources
    // Nota: Asegúrate de cambiar "delete.png" (o .svg) por el nombre real de tu archivo
    try {
      boton.setIcon(new FlatSVGIcon("icons/trash.svg",0.02f)
           .setColorFilter(new FlatSVGIcon.ColorFilter(_ -> new Color(201, 42, 42).brighter())));
    } catch (Exception e) {
      System.err.println("No se pudo cargar el ícono: " + e.getMessage());
    }

    // 2. Aplicar estilos FlatLaf avanzados
    // Usamos colores predefinidos o hexadecimales. "buttonType: destructive" ya da un filtro rojo nativo,
    // pero definiendo los colores manualmente garantizamos que el ícono/texto resalten más claros.
    boton.putClientProperty(FlatClientProperties.STYLE,
      "background: #c92a2a;" +          // Rojo elegante base
        "foreground: #fff5f5;" +          // Texto blanco/claro muy suave
        "iconTextGap: 2;" +
        "arc: 12;" +                      // Bordes redondeados estilizados
        "borderWidth: 0;" +               // Quitar borde por defecto
        "focusWidth: 0;" +              // Quitar el anillo de enfoque azul

        // Estilos de Hover (Cuando el mouse pasa por encima)
        "hoverBackground: #e03131;" +     // Rojo un poco más claro/vivo
        "hoverForeground: #ffffff;" +     // Texto blanco puro al hacer hover

        // Estilos de Pressed (Al hacer clic)
        "pressedBackground: #b01e1e"
    );


    add(boton);
  }

  public JButton getBoton() {
    return boton;
  }

  @Override
  public Component getTableCellRendererComponent(JTable table, Object value,
                                                 boolean isSelected, boolean hasFocus, int row, int column) {
    // Mantener el diseño limpio e independiente de la selección de la fila
    // para que el botón no cambie a azul/gris si la fila está seleccionada.
    if (table.isRowSelected(row)) {
      setBackground(table.getSelectionBackground());
    } else {
      setBackground(table.getBackground());
    }
    return this;
  }
}

