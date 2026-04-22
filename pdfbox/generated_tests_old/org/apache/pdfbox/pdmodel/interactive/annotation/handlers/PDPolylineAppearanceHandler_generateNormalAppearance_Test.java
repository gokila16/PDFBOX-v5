package org.apache.pdfbox.pdmodel.interactive.annotation.handlers;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationPolyline;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPolylineAppearanceHandler_generateNormalAppearance_Test {

    private PDPolylineAppearanceHandler polylineAppearanceHandler;
    private PDAnnotationPolyline annotationPolyline;

    @BeforeEach
    void setUp() {
        // Assuming PDDocument is required for the constructor
        PDDocument document = new PDDocument();
        annotationPolyline = new PDAnnotationPolyline();
        polylineAppearanceHandler = new PDPolylineAppearanceHandler(annotationPolyline, document);
    }

    @Test
    void testGenerateNormalAppearance_withValidPolyline() {
        // Setup a valid polyline with vertices
        float[] vertices = {10f, 10f, 20f, 20f, 30f, 10f};
        annotationPolyline.setVertices(vertices);

        PDRectangle initialRectangle = new PDRectangle(0, 0, 0, 0);
        annotationPolyline.setRectangle(initialRectangle);

        // Call the method under test
        polylineAppearanceHandler.generateNormalAppearance();

        // Assert that the rectangle has been updated correctly
        assertEquals(0f, initialRectangle.getLowerLeftX(), "Lower left X should be updated");
        assertEquals(0f, initialRectangle.getLowerLeftY(), "Lower left Y should be updated");
        assertEquals(30f, initialRectangle.getUpperRightX(), "Upper right X should be updated");
        assertEquals(20f, initialRectangle.getUpperRightY(), "Upper right Y should be updated");
    }

    @Test
    void testGenerateNormalAppearance_withNullRectangle() {
        // Setup a polyline with null rectangle
        float[] vertices = {10f, 10f, 20f, 20f};
        annotationPolyline.setVertices(vertices);
        annotationPolyline.setRectangle(null);

        // Call the method under test
        polylineAppearanceHandler.generateNormalAppearance();

        // Assert that the rectangle remains null
        assertEquals(null, annotationPolyline.getRectangle(), "Rectangle should remain null");
    }

    @Test
    void testGenerateNormalAppearance_withInsufficientVertices() {
        // Setup a polyline with insufficient vertices
        float[] vertices = {10f, 10f}; // Only two points
        annotationPolyline.setVertices(vertices);

        PDRectangle initialRectangle = new PDRectangle(0, 0, 0, 0);
        annotationPolyline.setRectangle(initialRectangle);

        // Call the method under test
        polylineAppearanceHandler.generateNormalAppearance();

        // Assert that the rectangle remains unchanged
        assertEquals(0f, initialRectangle.getLowerLeftX(), "Lower left X should remain unchanged");
        assertEquals(0f, initialRectangle.getLowerLeftY(), "Lower left Y should remain unchanged");
        assertEquals(0f, initialRectangle.getUpperRightX(), "Upper right X should remain unchanged");
        assertEquals(0f, initialRectangle.getUpperRightY(), "Upper right Y should remain unchanged");
    }
}