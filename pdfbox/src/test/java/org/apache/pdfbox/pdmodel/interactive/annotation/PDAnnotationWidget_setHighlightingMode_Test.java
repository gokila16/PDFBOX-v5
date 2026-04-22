package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.cos.COSName;

import static org.junit.jupiter.api.Assertions.*;

public class PDAnnotationWidget_setHighlightingMode_Test {

    @Test
    void setHighlightingMode_null_doesNotThrow() throws Exception {
        // Setup: PDAnnotationWidget instance = new PDAnnotationWidget();
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Assertions: assertDoesNotThrow(() -> instance.setHighlightingMode((String) null));
        assertDoesNotThrow(() -> instance.setHighlightingMode((String) null));
    }

    @Test
    void setHighlightingMode_N_doesNotThrow() throws Exception {
        // Setup: PDAnnotationWidget instance = new PDAnnotationWidget();
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Assertions: assertDoesNotThrow(() -> instance.setHighlightingMode("N"));
        assertDoesNotThrow(() -> instance.setHighlightingMode("N"));
    }

    @Test
    void setHighlightingMode_I_doesNotThrow() throws Exception {
        // Setup: PDAnnotationWidget instance = new PDAnnotationWidget();
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Assertions: assertDoesNotThrow(() -> instance.setHighlightingMode("I"));
        assertDoesNotThrow(() -> instance.setHighlightingMode("I"));
    }

    @Test
    void setHighlightingMode_O_doesNotThrow() throws Exception {
        // Setup: PDAnnotationWidget instance = new PDAnnotationWidget();
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Assertions: assertDoesNotThrow(() -> instance.setHighlightingMode("O"));
        assertDoesNotThrow(() -> instance.setHighlightingMode("O"));
    }

    @Test
    void setHighlightingMode_P_doesNotThrow() throws Exception {
        // Setup: PDAnnotationWidget instance = new PDAnnotationWidget();
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Assertions: assertDoesNotThrow(() -> instance.setHighlightingMode("P"));
        assertDoesNotThrow(() -> instance.setHighlightingMode("P"));
    }

    @Test
    void setHighlightingMode_T_doesNotThrow() throws Exception {
        // Setup: PDAnnotationWidget instance = new PDAnnotationWidget();
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Assertions: assertDoesNotThrow(() -> instance.setHighlightingMode("T"));
        assertDoesNotThrow(() -> instance.setHighlightingMode("T"));
    }

    @Test
    void setHighlightingMode_invalid_throwsIllegalArgumentException() {
        // Setup: PDAnnotationWidget instance = new PDAnnotationWidget();
        PDAnnotationWidget instance = new PDAnnotationWidget();
        // Method calls: String highlightingMode = "test";
        String highlightingMode = "test";
        // Assertions: assertThrows(IllegalArgumentException.class, () -> instance.setHighlightingMode(highlightingMode));
        assertThrows(IllegalArgumentException.class, () -> instance.setHighlightingMode(highlightingMode));
    }
}