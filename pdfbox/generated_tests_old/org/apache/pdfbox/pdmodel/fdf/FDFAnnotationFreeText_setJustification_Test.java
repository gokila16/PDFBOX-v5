package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationFreeText;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FDFAnnotationFreeText_setJustification_Test {

    private FDFAnnotationFreeText annotation;

    @BeforeEach
    void setUp() {
        annotation = new FDFAnnotationFreeText();
    }

    @Test
    void testSetJustificationCentered() {
        // Act
        annotation.setJustification("centered");

        // Assert
        assertEquals(1, annotation.getJustification(), "Justification should be set to centered");
    }

    @Test
    void testSetJustificationRight() {
        // Act
        annotation.setJustification("right");

        // Assert
        assertEquals(2, annotation.getJustification(), "Justification should be set to right");
    }

    @Test
    void testSetJustificationDefault() {
        // Act
        // No need to set justification to check the default
        // Assert
        assertEquals(0, annotation.getJustification(), "Justification should be set to left as default");
    }
}