package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PDRectlinearMeasureDictionary_getAreas_Test {

    private PDRectlinearMeasureDictionary pdRectlinearMeasureDictionary;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        pdRectlinearMeasureDictionary = mock(PDRectlinearMeasureDictionary.class);
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Mock the behavior of getCOSObject() to return a mock COSDictionary
        when(pdRectlinearMeasureDictionary.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    void testGetAreas_ReturnsCorrectAreas_WhenAreasExist() {
        // Arrange
        COSArray mockArray = mock(COSArray.class);
        COSDictionary mockDict1 = mock(COSDictionary.class);
        COSDictionary mockDict2 = mock(COSDictionary.class);
        
        when(mockArray.size()).thenReturn(2);
        when(mockArray.get(0)).thenReturn(mockDict1);
        when(mockArray.get(1)).thenReturn(mockDict2);
        
        // Mock the behavior of getCOSArray() to return the mock array
        when(mockCOSDictionary.getCOSArray(COSName.A)).thenReturn(mockArray);
        
        // Act
        PDNumberFormatDictionary[] areas = pdRectlinearMeasureDictionary.getAreas();

        // Assert
        PDNumberFormatDictionary[] expectedAreas = {
            new PDNumberFormatDictionary(mockDict1),
            new PDNumberFormatDictionary(mockDict2)
        };
        assertArrayEquals(expectedAreas, areas);
    }

    @Test
    void testGetAreas_ReturnsNull_WhenNoAreasExist() {
        // Arrange
        when(mockCOSDictionary.getCOSArray(COSName.A)).thenReturn(null);
        
        // Act
        PDNumberFormatDictionary[] areas = pdRectlinearMeasureDictionary.getAreas();

        // Assert
        assertNull(areas);
    }
}