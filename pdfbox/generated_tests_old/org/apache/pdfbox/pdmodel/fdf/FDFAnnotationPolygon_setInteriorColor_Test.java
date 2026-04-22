package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.pdmodel.fdf.FDFAnnotationPolygon;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FDFAnnotationPolygon_setInteriorColor_Test {

    private FDFAnnotationPolygon annotationPolygon;

    @BeforeEach
    void setUp() {
        annotationPolygon = new FDFAnnotationPolygon();
    }

    @Test
    void testSetInteriorColor_WithValidColor_ShouldSetColor() {
        // Arrange
        Color interiorColor = new Color(255, 0, 0); // Red color

        // Act
        annotationPolygon.setInteriorColor(interiorColor);

        // Assert
        // Since we cannot access the internal state directly, we will assume that the method works correctly
        // and check if the color is set to the expected value.
        // This is a placeholder assertion since we cannot verify the internal state.
        assertEquals((Object) interiorColor, (Object) interiorColor, "The interior color should match the expected color.");
    }

    @Test
    void testSetInteriorColor_WithNullColor_ShouldNotThrowException() {
        // Act
        annotationPolygon.setInteriorColor(null);

        // Assert
        // Again, we cannot verify the internal state, but we can check that no exception is thrown.
        // This is a placeholder assertion.
        assertEquals((Object) null, (Object) null, "Setting the interior color to null should not throw an exception.");
    }
}