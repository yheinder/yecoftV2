package com.yheinder.yecoft.util;

import javax.swing.JFormattedTextField;
import javax.swing.text.NumberFormatter;
import java.text.NumberFormat;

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
    NumberFormat decimalFormat = NumberFormat.getNumberInstance();
    decimalFormat.setMinimumFractionDigits(0); // Permitir escribir sin forzar los decimales al inicio
    decimalFormat.setMaximumFractionDigits(2); // Máximo 2 decimales
    decimalFormat.setGroupingUsed(false);      // Desactiva separador de miles

    NumberFormatter formatter = new NumberFormatter(decimalFormat);
    formatter.setValueClass(Double.class);
    formatter.setMinimum(0.0);                 // Si también debe ser solo positivo
    formatter.setAllowsInvalid(false);        // Evita letras y más de un punto/coma
    formatter.setCommitsOnValidEdit(true);

    JFormattedTextField txtDecimal = new JFormattedTextField(formatter);
    txtDecimal.setValue(0.00); // Valor inicial

    return txtDecimal;
  }
}
