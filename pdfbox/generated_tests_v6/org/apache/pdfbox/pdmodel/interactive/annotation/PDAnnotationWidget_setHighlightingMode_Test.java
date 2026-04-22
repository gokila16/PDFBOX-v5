package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.pdmodel.interactive.action.PDAnnotationAdditionalActions;
import org.apache.pdfbox.pdmodel.interactive.action.PDAction;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationWidget_setHighlightingMode_Test {

    @Test
    public void testSetHighlightingModeValid() throws Exception {
        PDAnnotationWidget instance = new PDAnnotationWidget(); // This line needs to be corrected
        String highlightingMode = "N";
        Assertions.assertDoesNotThrow(() -> instance.setHighlightingMode(highlightingMode));
    }

    @Test
    public void testSetHighlightingModeInvalid() throws Exception {
        PDAnnotationWidget instance = new PDAnnotationWidget(); // This line needs to be corrected
        String highlightingMode = "X"; // Invalid mode
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setHighlightingMode(highlightingMode));
    }

    @Test
    public void testSetHighlightingModeNull() throws Exception {
        PDAnnotationWidget instance = new PDAnnotationWidget(); // This line needs to be corrected
        String highlightingMode = (String) null; // Null input
        Assertions.assertThrows(NullPointerException.class, () -> instance.setHighlightingMode(highlightingMode));
    }
}