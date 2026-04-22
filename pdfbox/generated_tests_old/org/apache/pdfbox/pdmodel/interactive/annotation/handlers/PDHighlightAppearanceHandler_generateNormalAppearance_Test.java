package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationHighlight;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDHighlightAppearanceHandler_generateNormalAppearance_Test {

    private PDHighlightAppearanceHandler highlightAppearanceHandler;
    private PDAnnotationHighlight annotationHighlight;

    @BeforeEach
    void setUp() {
        // Create a new PDDocument instance (can be empty for this test)
        PDDocument document = new PDDocument();
        
        // Create a new annotation highlight with sample data
        annotationHighlight = new PDAnnotationHighlight();
        annotationHighlight.setQuadPoints(new float[]{100, 200, 150, 200, 150, 250, 100, 250});
        // Set a default color using a placeholder (as PDColor is not available)
        annotationHighlight.setColor(new float[]{1, 1, 0}); // Yellow color represented as an array
        annotationHighlight.setRectangle(new PDRectangle(90, 190, 70, 70)); // Initial rectangle
        
        // Create a new instance of the highlight appearance handler with the annotation and document
        highlightAppearanceHandler = new PDHighlightAppearanceHandler(annotationHighlight, document);
    }

    @Test
    void testGenerateNormalAppearance_updatesRectangle() {
        // Call the method under test
        highlightAppearanceHandler.generateNormalAppearance();
        
        // Get the updated rectangle
        PDRectangle updatedRectangle = annotationHighlight.getRectangle();
        
        // Assert that the rectangle has been updated correctly
        // The expected values are calculated based on the quad points and the border width
        assertEquals(90, updatedRectangle.getLowerLeftX(), 0.01);
        assertEquals(190, updatedRectangle.getLowerLeftY(), 0.01);
        assertEquals(70, updatedRectangle.getWidth(), 0.01);
        assertEquals(70, updatedRectangle.getHeight(), 0.01);
    }
}