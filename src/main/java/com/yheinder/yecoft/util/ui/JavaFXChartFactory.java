package com.yheinder.yecoft.util.ui;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class JavaFXChartFactory {

    static {
        // Inicializa el toolkit de JavaFX
        Platform.setImplicitExit(false);
    }

    /**
     * Crea un panel Swing que contiene un JFXPanel listo para alojar gráficos de JavaFX.
     * @return JPanel contenedor con JFXPanel.
     */
    public static JPanel createChartContainer() {
        JPanel container = new JPanel(new BorderLayout());
        JFXPanel fxPanel = new JFXPanel();
        container.add(fxPanel, BorderLayout.CENTER);
        return container;
    }

    /**
     * Helper para ejecutar código en el hilo de JavaFX de forma segura.
     */
    public static void runLater(Runnable runnable) {
        Platform.runLater(runnable);
    }
}
