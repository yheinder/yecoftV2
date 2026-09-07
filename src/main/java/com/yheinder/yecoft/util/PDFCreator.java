package com.yheinder.yecoft.util;

import com.yheinder.yecoft.dto.QuoteDataAndLinesDTO;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class PDFCreator {

  public String makePDF(QuoteDataAndLinesDTO ql) throws Exception{
    var q = ql.data();
    var l = ql.lines();

    try(InputStream is = PDFCreator.class.getResourceAsStream("/PDF_template/quoteFormat.jasper");
        InputStream isLogo = PDFCreator.class.getResourceAsStream("/png/CompleteLogo.png")){

      if (is == null) {
        throw new RuntimeException("No se pudo encontrar la plantilla de JasperReports en los recursos.");
      }

      // Cargar el reporte compilado
      JasperReport jasperReport = (JasperReport) JRLoader.loadObject(is);

      // 2. Llenar los parámetros del reporte
      Map<String, Object> parametros = new HashMap<>();
      parametros.put("name", q.name());
      parametros.put("date", q.date());
      parametros.put("client", q.client());
      parametros.put("gender", q.gender() ? "MASCULINO" : "FEMENINO");
      parametros.put("seller", q.seller());

      // Si el logo es nulo, Jasper lo ignora o maneja de forma segura si está bien configurado en la plantilla
      if (isLogo != null) {
        parametros.put("logoYecoft", isLogo);
      }

      // 3. Establecer la fuente de datos para la tabla dinámica (Detalle)
      JRBeanCollectionDataSource productSource = new JRBeanCollectionDataSource(l);
      parametros.put("dsProductList", productSource);

      // 4. Llenar el reporte
      JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parametros, new JREmptyDataSource());

      // 5. Gestionar la ruta de salida usando Java NIO (Más limpio y seguro)
      Path documentsDir = Paths.get(System.getProperty("user.home"), "Documents", "Cotizaciones PDF");
      if (!Files.exists(documentsDir)) {
        Files.createDirectories(documentsDir);
      }

      // 6. Sanitizar el nombre del archivo (reemplazar caracteres ilegales para evitar fallos de IO)
      String safeFileName = q.name().replaceAll("[^a-zA-Z0-9-_]", "_") + ".pdf";
      Path outputPath = documentsDir.resolve(safeFileName);

      // 7. Exportar a PDF
      JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath.toString());

      return outputPath.toString();
    }
  }
}
