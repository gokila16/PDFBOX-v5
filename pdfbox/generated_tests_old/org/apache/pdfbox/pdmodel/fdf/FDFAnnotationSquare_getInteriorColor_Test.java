package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Color;

class FDFAnnotationSquare_getInteriorColor_Test {

    private FDFAnnotationSquare annotation;

    @BeforeEach
    void setUp() {
        annotation = Mockito.mock(FDFAnnotationSquare.class);
    }

    @Test
    void testGetInteriorColor_WhenColorIsSet_ReturnsCorrectColor() {
        // Arrange
        float[] rgbValues = {0.5f, 0.25f, 0.75f};
        COSArray colorArray = new COSArray();
        for (float value : rgbValues) {
            colorArray.add(new COSFloat(value)); // Use COSFloat for floating-point values
        }
        Mockito.when(annotation.getCOSArray(COSName.IC)).thenReturn(colorArray);

        // Act
        Color interiorColor = annotation.getInteriorColor();

        // Assert
        assertEquals(new Color(0.5f, 0.25f, 0.75f), interiorColor, "The interior color should match the RGB values set.");
    }

    @Test
    void testGetInteriorColor_WhenColorIsNotSet_ReturnsNull() {
        // Arrange
        Mockito.when(annotation.getCOSArray(COSName.IC)).thenReturn(null);

        // Act
        Color interiorColor = annotation.getInteriorColor();

        // Assert
        assertNull(interiorColor, "The interior color should be null when no color is set.");
    }

    @Test
    void testGetInteriorColor_WhenColorArrayIsEmpty_ReturnsNull() {
        // Arrange
        COSArray emptyColorArray = new COSArray();
        Mockito.when(annotation.getCOSArray(COSName.IC)).thenReturn(emptyColorArray);

        // Act
        Color interiorColor = annotation.getInteriorColor();

        // Assert
        assertNull(interiorColor, "The interior color should be null when the color array is empty.");
    }

    @Test
    void testGetInteriorColor_WhenColorArrayHasLessThanThreeValues_ReturnsNull() {
        // Arrange
        COSArray colorArrayWithTwoValues = new COSArray();
        colorArrayWithTwoValues.add(new COSFloat(0.5f)); // Use COSFloat
        colorArrayWithTwoValues.add(new COSFloat(0.25f)); // Use COSFloat
        Mockito.when(annotation.getCOSArray(COSName.IC)).thenReturn(colorArrayWithTwoValues);

        // Act
        Color interiorColor = annotation.getInteriorColor();

        // Assert
        assertNull(interiorColor, "The interior color should be null when the color array has less than three values.");
    }
}