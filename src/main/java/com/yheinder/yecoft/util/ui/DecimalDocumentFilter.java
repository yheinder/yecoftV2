package com.yheinder.yecoft.util.ui;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class DecimalDocumentFilter extends DocumentFilter {
  private final int maxFractionDigits;

  public DecimalDocumentFilter(int maxFractionDigits) {
    this.maxFractionDigits = maxFractionDigits;
  }

  @Override
  public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
    String newText = calculateNewText(fb, offset, 0, string);
    if (isValid(newText)) {
      super.insertString(fb, offset, string, attr);
    }
  }

  @Override
  public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
    String newText = calculateNewText(fb, offset, length, text);
    if (isValid(newText)) {
      super.replace(fb, offset, length, text, attrs);
    }
  }

  @Override
  public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
    String newText = calculateNewText(fb, offset, length, "");
    if (isValid(newText)) {
      super.remove(fb, offset, length);
    }
  }

  /**
   * Reconstructs the resulting string to test whether the change should be allowed.
   */
  private String calculateNewText(FilterBypass fb, int offset, int length, String textToInsert) throws BadLocationException {
    String currentText = fb.getDocument().getText(0, fb.getDocument().getLength());
    StringBuilder sb = new StringBuilder(currentText);
    sb.replace(offset, offset + length, textToInsert == null ? "" : textToInsert);
    return sb.toString();
  }

  /**
   * Validates that the accumulated text:
   * 1. Can be empty (to allow deletion).
   * 2. Contains only digits and a MAXIMUM OF ONE separator (either . or ,).
   * 3. Does not exceed the allowed number of decimal places.
   */
  private boolean isValid(String text) {
    if (text.isEmpty()) {
      return true;
    }

    // Permite números enteros o con 1 solo punto/coma y máximo N decimales
    String regex = "^\\d*([.,]?\\d{0," + maxFractionDigits + "})?$";
    return text.matches(regex);
  }
}
