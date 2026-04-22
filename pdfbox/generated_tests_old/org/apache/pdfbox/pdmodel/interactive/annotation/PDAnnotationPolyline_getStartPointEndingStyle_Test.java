package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDAnnotationPolyline_getStartPointEndingStyle_Test {

    private PDAnnotationPolyline annotationPolyline;
    private COSDictionary mockCOSDictionary;
    private COSArray mockCOSArray;

    @BeforeEach
    void setUp() {
        annotationPolyline = mock(PDAnnotationPolyline.class);
        mockCOSDictionary = mock(COSDictionary.class);
        mockCOSArray = mock(COSArray.class);
        
        // Mock the behavior of getCOSObject() to return a mock COSDictionary
        when(annotationPolyline.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    void testGetStartPointEndingStyle_WhenArrayIsNull_ReturnsLE_NONE() {
        // Arrange
        when(mockCOSDictionary.getCOSArray(COSName.LE)).thenReturn(null);

        // Act
        String result = annotationPolyline.getStartPointEndingStyle();

        // Assert
        assertEquals(PDAnnotationLine.LE_NONE, result, "Expected LE_NONE when the COSArray is null.");
    }

    @Test
    void testGetStartPointEndingStyle_WhenArrayHasLessThanTwoElements_ReturnsLE_NONE() {
        // Arrange
        when(mockCOSDictionary.getCOSArray(COSName.LE)).thenReturn(mockCOSArray);
        when(mockCOSArray.size()).thenReturn(1); // Less than 2 elements

        // Act
        String result = annotationPolyline.getStartPointEndingStyle();

        // Assert
        assertEquals(PDAnnotationLine.LE_NONE, result, "Expected LE_NONE when the COSArray has less than 2 elements.");
    }

    @Test
    void testGetStartPointEndingStyle_WhenArrayHasValidEndingStyle_ReturnsEndingStyle() {
        // Arrange
        when(mockCOSDictionary.getCOSArray(COSName.LE)).thenReturn(mockCOSArray);
        when(mockCOSArray.size()).thenReturn(2);
        when(mockCOSArray.getName(0, PDAnnotationLine.LE_NONE)).thenReturn(PDAnnotationLine.LE_SQUARE); // Mocking a valid ending style

        // Act
        String result = annotationPolyline.getStartPointEndingStyle();

        // Assert
        assertEquals(PDAnnotationLine.LE_SQUARE, result, "Expected 'LE_SQUARE' as the ending style.");
    }
}