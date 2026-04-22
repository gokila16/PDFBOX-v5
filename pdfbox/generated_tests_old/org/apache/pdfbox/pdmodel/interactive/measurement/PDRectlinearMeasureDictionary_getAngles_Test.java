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

class PDRectlinearMeasureDictionary_getAngles_Test {

    private PDRectlinearMeasureDictionary pdRectlinearMeasureDictionary;
    private COSDictionary mockCOSDictionary1;
    private COSDictionary mockCOSDictionary2;
    private COSArray mockCOSArray;

    @BeforeEach
    void setUp() {
        pdRectlinearMeasureDictionary = mock(PDRectlinearMeasureDictionary.class);
        mockCOSArray = mock(COSArray.class);
        mockCOSDictionary1 = mock(COSDictionary.class);
        mockCOSDictionary2 = mock(COSDictionary.class);
    }

    @Test
    void testGetAngles_ReturnsCorrectAngles_WhenCOSArrayIsNotNull() {
        // Arrange
        when(mockCOSArray.size()).thenReturn(2);
        when(mockCOSArray.get(0)).thenReturn(mockCOSDictionary1);
        when(mockCOSArray.get(1)).thenReturn(mockCOSDictionary2);
        
        // Mock the getCOSObject method to return a mock COSArray
        when(pdRectlinearMeasureDictionary.getCOSObject().getCOSArray(COSName.T)).thenReturn(mockCOSArray);
        
        // Act
        PDNumberFormatDictionary[] result = pdRectlinearMeasureDictionary.getAngles();

        // Assert
        PDNumberFormatDictionary[] expected = {
            new PDNumberFormatDictionary(mockCOSDictionary1),
            new PDNumberFormatDictionary(mockCOSDictionary2)
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void testGetAngles_ReturnsNull_WhenCOSArrayIsNull() {
        // Arrange
        when(pdRectlinearMeasureDictionary.getCOSObject().getCOSArray(COSName.T)).thenReturn(null);
        
        // Act
        PDNumberFormatDictionary[] result = pdRectlinearMeasureDictionary.getAngles();

        // Assert
        assertNull(result);
    }
}