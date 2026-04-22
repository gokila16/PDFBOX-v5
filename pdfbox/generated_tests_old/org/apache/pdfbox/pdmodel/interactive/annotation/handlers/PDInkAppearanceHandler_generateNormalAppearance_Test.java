package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationInk;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDInkAppearanceHandler_generateNormalAppearance_Test {

    private PDAnnotationInk inkAnnotation;
    private PDInkAppearanceHandler inkAppearanceHandler;

    @BeforeEach
    void setUp() {
        inkAnnotation = new PDAnnotationInk();
        inkAppearanceHandler = new PDInkAppearanceHandler(inkAnnotation);
    }

    @Test
    void testGenerateNormalAppearance_UpdatesRectangle() throws IOException {
        // Setup a simple rectangle
        PDRectangle initialRectangle = new PDRectangle(0, 0, 50, 50);
        inkAnnotation.setRectangle(initialRectangle);

        // Call the method under test
        inkAppearanceHandler.generateNormalAppearance();

        // Assert that the rectangle has been updated correctly
        PDRectangle updatedRectangle = inkAnnotation.getRectangle();
        assertEquals(0.0f, updatedRectangle.getLowerLeftX(), "Lower left X should remain unchanged");
        assertEquals(0.0f, updatedRectangle.getLowerLeftY(), "Lower left Y should remain unchanged");
        assertEquals(50.0f, updatedRectangle.getUpperRightX(), "Upper right X should remain unchanged");
        assertEquals(50.0f, updatedRectangle.getUpperRightY(), "Upper right Y should remain unchanged");
    }
}