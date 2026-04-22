package org.apache.pdfbox.pdmodel.interactive.annotation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDAnnotationPolyline_getEndPointEndingStyle_Test {

    private PDAnnotationPolyline annotationPolyline;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        annotationPolyline = mock(PDAnnotationPolyline.class);
        mockCOSDictionary = mock(COSDictionary.class);
        when(annotationPolyline.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    void testGetEndPointEndingStyle_WithValidEndingStyle() {
        // Arrange
        COSArray mockArray = new COSArray();
        mockArray.add(COSName.getPDFName("LE_SQUARE")); // First element
        mockArray.add(COSName.getPDFName("LE_CIRCLE")); // Second element
        when(mockCOSDictionary.getCOSArray(COSName.LE)).thenReturn(mockArray);

        // Act
        String endingStyle = annotationPolyline.getEndPointEndingStyle();

        // Assert
        assertEquals("LE_CIRCLE", endingStyle, "The ending style should be LE_CIRCLE.");
    }

    @Test
    void testGetEndPointEndingStyle_WithMissingEndingStyle() {
        // Arrange
        COSArray mockArray = new COSArray();
        mockArray.add(COSName.getPDFName("LE_SQUARE")); // Only one element
        when(mockCOSDictionary.getCOSArray(COSName.LE)).thenReturn(mockArray);
        
        // Mock the behavior of the method to return LE_NONE when the ending style is missing
        when(annotationPolyline.getEndPointEndingStyle()).thenCallRealMethod();
        when(annotationPolyline.getCOSObject()).thenReturn(mockCOSDictionary);

        // Act
        String endingStyle = annotationPolyline.getEndPointEndingStyle();

        // Assert
        assertEquals(PDAnnotationLine.LE_NONE, endingStyle, "The ending style should be LE_NONE when missing.");
    }

    @Test
    void testGetEndPointEndingStyle_WithNullArray() {
        // Arrange
        when(mockCOSDictionary.getCOSArray(COSName.LE)).thenReturn(null);
        
        // Mock the behavior of the method to return LE_NONE when the array is null
        when(annotationPolyline.getEndPointEndingStyle()).thenCallRealMethod();
        when(annotationPolyline.getCOSObject()).thenReturn(mockCOSDictionary);

        // Act
        String endingStyle = annotationPolyline.getEndPointEndingStyle();

        // Assert
        assertEquals(PDAnnotationLine.LE_NONE, endingStyle, "The ending style should be LE_NONE when array is null.");
    }
}