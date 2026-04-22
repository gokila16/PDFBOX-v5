package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationStrikeout;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDStrikeoutAppearanceHandler_generateNormalAppearance_Test {

    private PDStrikeoutAppearanceHandler strikeoutAppearanceHandler;
    private PDAnnotationStrikeout annotation;

    @BeforeEach
    void setUp() {
        // Initialize the annotation and the handler
        annotation = new PDAnnotationStrikeout();
        strikeoutAppearanceHandler = new PDStrikeoutAppearanceHandler(annotation);
    }

    @Test
    void testGenerateNormalAppearance_withValidInputs() {
        // Arrange
        PDRectangle initialRectangle = new PDRectangle(0, 0, 100, 100);
        annotation.setRectangle(initialRectangle);
        annotation.setQuadPoints(new float[]{10, 10, 20, 20, 30, 30, 40, 40});
        
        // Act
        strikeoutAppearanceHandler.generateNormalAppearance();

        // Assert
        PDRectangle updatedRectangle = annotation.getRectangle();
        assertNotNull(updatedRectangle, "The rectangle should not be null after generation.");
    }
}