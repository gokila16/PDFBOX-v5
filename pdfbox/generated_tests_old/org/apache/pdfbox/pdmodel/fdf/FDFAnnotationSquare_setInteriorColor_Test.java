package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSName; // Importing COSName
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.awt.Color;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class FDFAnnotationSquare_setInteriorColor_Test {

    private FDFAnnotationSquare annotation;

    @BeforeEach
    public void setUp() {
        annotation = new FDFAnnotationSquare(); // Create a real instance instead of a mock
    }

    @Test
    public void testSetInteriorColor_WithValidColor_ShouldSetColorCorrectly() {
        // Arrange
        Color interiorColor = new Color(255, 0, 0); // Red color
        float[] expectedColorComponents = new float[]{1.0f, 0.0f, 0.0f}; // RGB normalized values

        // Act
        annotation.setInteriorColor(interiorColor);

        // Assert
        float[] actualColorComponents = (float[]) annotation.getItem(COSName.IC); // Assuming getItem method exists
        assertArrayEquals(expectedColorComponents, actualColorComponents, 0.01f); // Use a delta for floating point comparison
    }

    @Test
    public void testSetInteriorColor_WithNullColor_ShouldSetColorToNull() {
        // Act
        annotation.setInteriorColor(null);

        // Assert
        assertArrayEquals(null, annotation.getItem(COSName.IC)); // Assuming getItem method exists
    }
}