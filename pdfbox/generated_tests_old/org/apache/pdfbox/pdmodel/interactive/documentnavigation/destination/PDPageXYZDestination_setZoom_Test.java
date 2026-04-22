package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSFloat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDPageXYZDestination_setZoom_Test {

    private PDPageXYZDestination destination;

    @BeforeEach
    void setUp() {
        destination = new PDPageXYZDestination();
    }

    @Test
    void testSetZoom_WithPositiveZoomValue_SetsCorrectZoom() {
        // Arrange
        float expectedZoom = 1.5f;

        // Act
        destination.setZoom(expectedZoom);

        // Assert
        COSFloat actualZoom = (COSFloat) destination.array.get(4);
        assertEquals(expectedZoom, actualZoom.floatValue(), "The zoom value should be set correctly.");
    }

    @Test
    void testSetZoom_WithNegativeOneZoomValue_SetsZoomToNull() {
        // Arrange
        float zoomValue = -1;

        // Act
        destination.setZoom(zoomValue);

        // Assert
        COSFloat actualZoom = (COSFloat) destination.array.get(4);
        assertEquals(null, actualZoom, "The zoom value should be set to null when zoom is -1.");
    }

    @Test
    void testSetZoom_WithZeroZoomValue_SetsCorrectZoom() {
        // Arrange
        float expectedZoom = 0.0f;

        // Act
        destination.setZoom(expectedZoom);

        // Assert
        COSFloat actualZoom = (COSFloat) destination.array.get(4);
        assertEquals(expectedZoom, actualZoom.floatValue(), "The zoom value should be set correctly for zero.");
    }
}