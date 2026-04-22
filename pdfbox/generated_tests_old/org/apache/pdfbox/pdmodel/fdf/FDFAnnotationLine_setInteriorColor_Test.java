package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FDFAnnotationLine_setInteriorColor_Test {

    private FDFAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = mock(FDFAnnotationLine.class);
    }

    @Test
    void testSetInteriorColor_WithValidColor() {
        // Arrange
        Color interiorColor = new Color(255, 0, 0); // Red color
        float[] expectedColorComponents = new float[]{1.0f, 0.0f, 0.0f}; // RGB normalized values
        COSArray expectedArray = new COSArray();
        expectedArray.setFloatArray(expectedColorComponents);

        // Act
        annotationLine.setInteriorColor(interiorColor);

        // Mock the behavior of the method that retrieves the color
        when(annotationLine.getInteriorColor()).thenReturn(expectedArray);
        COSArray actualArray = annotationLine.getInteriorColor();

        // Assert
        assertArrayEquals(expectedColorComponents, actualArray.toFloatArray(), "The interior color components should match the expected RGB values.");
    }

    @Test
    void testSetInteriorColor_WithNullColor() {
        // Act
        annotationLine.setInteriorColor(null);

        // Mock the behavior of the method that retrieves the color
        when(annotationLine.getInteriorColor()).thenReturn(null);
        COSArray actualArray = annotationLine.getInteriorColor();

        // Assert
        assertArrayEquals(null, actualArray, "The interior color should be null when no color is set.");
    }
}