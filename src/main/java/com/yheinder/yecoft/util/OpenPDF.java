package com.yheinder.yecoft.util;

import com.yheinder.yecoft.event.events.NotificationSentEvent;
import com.yheinder.yecoft.event.EventBus;
import raven.toast.Notifications;

import java.awt.Desktop;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class OpenPDF {

  public static boolean openPDF(String fileName){
    // Construcción moderna y limpia de la ruta usando java.nio.file.Path
    Path rutaArchivo = Path.of(
    System.getProperty("user.home"),
    "Documents",
    "Cotizaciones PDF",
    fileName + ".pdf"
    );

    // Validar si el archivo existe y es un archivo regular
    if (!Files.exists(rutaArchivo) || !Files.isRegularFile(rutaArchivo)) {
      EventBus.publish(new NotificationSentEvent("El archivo no pudo ser encontrado: " + rutaArchivo, Notifications.Type.ERROR));
      return false;
    }

    // Verificar soporte de Desktop
    if (!Desktop.isDesktopSupported()) {
      EventBus.publish(new NotificationSentEvent("La plataforma actual no soporta la API Desktop.", Notifications.Type.ERROR));
      return false;
    }

    Desktop desktop = Desktop.getDesktop();
    if (!desktop.isSupported(Desktop.Action.OPEN)) {
      EventBus.publish(new NotificationSentEvent("La acción de abrir archivos no está soportada en este sistema.", Notifications.Type.ERROR));
      return false;
    }

    try {
      desktop.open(rutaArchivo.toFile());
      return true; // Éxito total
    } catch (IOException e) {
      System.err.println("Error al intentar abrir el archivo PDF: " + e.getMessage());
      return false;
    }
  }
}
