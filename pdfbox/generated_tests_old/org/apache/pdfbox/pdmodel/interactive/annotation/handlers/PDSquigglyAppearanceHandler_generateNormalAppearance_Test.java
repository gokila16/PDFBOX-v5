package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationSquiggly;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDSquigglyAppearanceHandler_generateNormalAppearance_Test {

    private PDSquigglyAppearanceHandler squigglyAppearanceHandler;
    private PDAnnotationSquiggly annotation;

    @BeforeEach
    void setUp() {
        // Initialize the handler and annotation before each test
        PDDocument document = new PDDocument(); // Create a dummy PDDocument
        annotation = new PDAnnotationSquiggly();
        squigglyAppearanceHandler = new PDSquigglyAppearanceHandler(annotation, document); // Use the correct constructor

        // Set up a rectangle for the annotation
        PDRectangle rectangle = new PDRectangle(0, 0, 100, 100);
        annotation.setRectangle(rectangle);
    }

    @Test
    void testGenerateNormalAppearance_updatesRectangleCorrectly() {
        // Arrange
        annotation.setQuadPoints(new float[]{10, 10, 20, 20, 30, 30, 40, 40}); // Example quad points

        // Act
        squigglyAppearanceHandler.generateNormalAppearance();

        // Assert
        PDRectangle updatedRectangle = annotation.getRectangle();
        // Check that the rectangle has been updated correctly
        assertEquals(-1.25f, updatedRectangle.getLowerLeftX(), 0.01f);
        assertEquals(-1.25f, updatedRectangle.getLowerLeftY(), 0.01f);
        assertEquals(41.25f, updatedRectangle.getUpperRightX(), 0.01f);
        assertEquals(41.25f, updatedRectangle.getUpperRightY(), 0.01f);
    }

    @Test
    void testGenerateNormalAppearance_noQuadPoints_doesNotUpdateRectangle() {
        // Arrange
        PDRectangle originalRectangle = annotation.getRectangle();

        // Act
        squigglyAppearanceHandler.generateNormalAppearance();

        // Assert
        assertEquals(originalRectangle.getLowerLeftX(), annotation.getRectangle().getLowerLeftX(), 0.01f);
        assertEquals(originalRectangle.getLowerLeftY(), annotation.getRectangle().getLowerLeftY(), 0.01f);
        assertEquals(originalRectangle.getUpperRightX(), annotation.getRectangle().getUpperRightX(), 0.01f);
        assertEquals(originalRectangle.getUpperRightY(), annotation.getRectangle().getUpperRightY(), 0.01f);
    }

    @Test
    void testGenerateNormalAppearance_noColor_doesNotUpdateRectangle() {
        // Arrange
        annotation.setColor(null); // Set color to null
        PDRectangle originalRectangle = annotation.getRectangle();

        // Act
        squigglyAppearanceHandler.generateNormalAppearance();

        // Assert
        assertEquals(originalRectangle.getLowerLeftX(), annotation.getRectangle().getLowerLeftX(), 0.01f);
        assertEquals(originalRectangle.getLowerLeftY(), annotation.getRectangle().getLowerLeftY(), 0.01f);
        assertEquals(originalRectangle.getUpperRightX(), annotation.getRectangle().getUpperRightX(), 0.01f);
        assertEquals(originalRectangle.getUpperRightY(), annotation.getRectangle().getUpperRightY(), 0.01f);
    }
}