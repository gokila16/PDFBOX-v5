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

class FDFAnnotationPolyline_getInteriorColor_Test {

    private FDFAnnotationPolyline annotationPolyline;

    @BeforeEach
    void setUp() {
        annotationPolyline = Mockito.mock(FDFAnnotationPolyline.class);
    }

    @Test
    void testGetInteriorColor_WithValidColorArray() {
        // Arrange
        float[] rgbValues = {0.5f, 0.25f, 0.75f};
        COSArray colorArray = new COSArray();
        colorArray.add(new COSFloat(rgbValues[0])); // Use COSFloat
        colorArray.add(new COSFloat(rgbValues[1]));
        colorArray.add(new COSFloat(rgbValues[2]));
        
        Mockito.when(annotationPolyline.getCOSArray(COSName.IC)).thenReturn(colorArray);

        // Act
        Color interiorColor = annotationPolyline.getInteriorColor();

        // Assert
        assertEquals(new Color(rgbValues[0], rgbValues[1], rgbValues[2]), interiorColor);
    }

    @Test
    void testGetInteriorColor_WithNullColorArray() {
        // Arrange
        Mockito.when(annotationPolyline.getCOSArray(COSName.IC)).thenReturn(null);

        // Act
        Color interiorColor = annotationPolyline.getInteriorColor();

        // Assert
        assertNull(interiorColor);
    }

    @Test
    void testGetInteriorColor_WithInsufficientColorArray() {
        // Arrange
        COSArray colorArray = new COSArray();
        colorArray.add(new COSFloat(0.5f)); // Only one value

        Mockito.when(annotationPolyline.getCOSArray(COSName.IC)).thenReturn(colorArray);

        // Act
        Color interiorColor = annotationPolyline.getInteriorColor();

        // Assert
        assertNull(interiorColor);
    }
}