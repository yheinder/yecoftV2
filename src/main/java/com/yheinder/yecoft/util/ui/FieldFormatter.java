package com.yheinder.yecoft.util.ui;

import javax.swing.JFormattedTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.NumberFormatter;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;

public class FieldFormatter {
  public static JFormattedTextField naturalFormat() {
    // Formato para enteros sin separador de miles si no lo deseas
    NumberFormat integerFormat = NumberFormat.getIntegerInstance();
    integerFormat.setGroupingUsed(false); // Pon true si quieres separador de miles (ej. 1,000)

    NumberFormatter formatter = new NumberFormatter(integerFormat);
    formatter.setValueClass(Integer.class);
    formatter.setMinimum(0);              // Solo números >= 0 (Naturales)
    formatter.setMaximum(Integer.MAX_VALUE);
    formatter.setAllowsInvalid(false);    // Impide presionar letras o guiones negativos
    formatter.setCommitsOnValidEdit(true); // Actualiza el valor interno al escribir

    JFormattedTextField txtNatural = new JFormattedTextField(formatter);
    txtNatural.setValue(0); // Valor inicial

    return txtNatural;
  }

  public static JFormattedTextField decimalFormat() {
    // 1. Obtener el separador decimal real del sistema (punto o coma)
    NumberFormatter formatter = getNumberFormatter();

    formatter.setValueClass(Double.class);
    formatter.setMinimum(0.0);
    formatter.setAllowsInvalid(true);       // Permite estados temporales como "12."
    formatter.setCommitsOnValidEdit(false); // Espera al enter/focus lost para dar el formato final

    JFormattedTextField txtDecimal = new JFormattedTextField(formatter);
    txtDecimal.setValue(0.00);

    // 4. Asignar el DocumentFilter que BLOQUEA en tiempo real letras y múltiples puntos/comas
    AbstractDocument doc = (AbstractDocument) txtDecimal.getDocument();
    doc.setDocumentFilter(new DecimalDocumentFilter(2));

    return txtDecimal;
  }

  private static NumberFormatter getNumberFormatter() {
    DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.getDefault());
    char decimalChar = symbols.getDecimalSeparator();

    // 2. Configurar el formato numérico base
    DecimalFormat decimalFormat = new DecimalFormat("#0.00", symbols);
    decimalFormat.setGroupingUsed(true);

    // 3. Crear el formatter sin bloquear la edición en tiempo real
    return new NumberFormatter(decimalFormat) {
      @Override
      public Object stringToValue(String text) throws java.text.ParseException {
        if (text == null || text.trim().isEmpty()) {
          return 0.0;
        }
        // Reemplazar coma/punto al equivalente del Locale por si el usuario ingresa el alternativo
        String normalized = text.replace('.', decimalChar).replace(',', decimalChar);
        return super.stringToValue(normalized);
      }
    };
  }
}
