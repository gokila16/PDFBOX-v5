package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDAnnotationLine_getEndPointEndingStyle_Test {

    private PDAnnotationLine annotationLine;
    private COSArray mockCOSArray;

    @BeforeEach
    void setUp() {
        annotationLine = mock(PDAnnotationLine.class);
        mockCOSArray = mock(COSArray.class);
    }

    @Test
    void testGetEndPointEndingStyle_WithValidEndingStyle() {
        // Arrange
        when(annotationLine.getCOSObject()).thenReturn(mockCOSArray);
        when(mockCOSArray.getCOSArray(COSName.LE)).thenReturn(mockCOSArray);
        when(mockCOSArray.size()).thenReturn(2);
        when(mockCOSArray.getName(1)).thenReturn("LE_SQUARE");

        // Act
        String result = annotationLine.getEndPointEndingStyle();

        // Assert
        assertEquals("LE_SQUARE", result, "The ending style should be LE_SQUARE.");
    }

    @Test
    void testGetEndPointEndingStyle_WithMissingEndingStyle() {
        // Arrange
        when(annotationLine.getCOSObject()).thenReturn(mockCOSArray);
        when(mockCOSArray.getCOSArray(COSName.LE)).thenReturn(mockCOSArray);
        when(mockCOSArray.size()).thenReturn(1); // Not enough elements

        // Act
        String result = annotationLine.getEndPointEndingStyle();

        // Assert
        assertEquals(PDAnnotationLine.LE_NONE, result, "The ending style should be LE_NONE when missing.");
    }

    @Test
    void testGetEndPointEndingStyle_WithNullArray() {
        // Arrange
        when(annotationLine.getCOSObject()).thenReturn(mockCOSArray);
        when(mockCOSArray.getCOSArray(COSName.LE)).thenReturn(null);

        // Act
        String result = annotationLine.getEndPointEndingStyle();

        // Assert
        assertEquals(PDAnnotationLine.LE_NONE, result, "The ending style should be LE_NONE when the array is null.");
    }
}