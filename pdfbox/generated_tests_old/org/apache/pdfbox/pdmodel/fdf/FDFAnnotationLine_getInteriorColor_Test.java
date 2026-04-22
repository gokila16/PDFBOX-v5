package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.awt.Color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Use COSFloat instead of COSNumber
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class FDFAnnotationLine_getInteriorColor_Test {

    private FDFAnnotationLine annotationLine;

    @BeforeEach
    void setUp() {
        annotationLine = Mockito.mock(FDFAnnotationLine.class);
    }

    @Test
    void testGetInteriorColor_WithValidRGBArray() {
        // Arrange
        float[] rgbValues = {0.5f, 0.75f, 0.25f}; // Example RGB values
        COSArray cosArray = new COSArray();
        cosArray.add(new COSFloat(rgbValues[0])); // Use COSFloat
        cosArray.add(new COSFloat(rgbValues[1]));
        cosArray.add(new COSFloat(rgbValues[2]));
        
        Mockito.when(annotationLine.getCOSArray(COSName.IC)).thenReturn(cosArray);

        // Act
        Color interiorColor = annotationLine.getInteriorColor();

        // Assert
        assertEquals(new Color(0.5f, 0.75f, 0.25f), interiorColor, "The interior color should match the RGB values provided.");
    }

    @Test
    void testGetInteriorColor_WithNullArray() {
        // Arrange
        Mockito.when(annotationLine.getCOSArray(COSName.IC)).thenReturn(null);

        // Act
        Color interiorColor = annotationLine.getInteriorColor();

        // Assert
        assertNull(interiorColor, "The interior color should be null when the COS array is null.");
    }

    @Test
    void testGetInteriorColor_WithInsufficientRGBValues() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSFloat(0.5f)); // Only one value provided
        Mockito.when(annotationLine.getCOSArray(COSName.IC)).thenReturn(cosArray);

        // Act
        Color interiorColor = annotationLine.getInteriorColor();

        // Assert
        assertNull(interiorColor, "The interior color should be null when there are insufficient RGB values.");
    }
}