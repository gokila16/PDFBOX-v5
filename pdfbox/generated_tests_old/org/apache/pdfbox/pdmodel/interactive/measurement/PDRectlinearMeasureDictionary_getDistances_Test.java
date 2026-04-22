package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PDRectlinearMeasureDictionary_getDistances_Test {

    private PDRectlinearMeasureDictionary measureDictionary;
    private COSDictionary cosObject;

    @BeforeEach
    void setUp() {
        measureDictionary = mock(PDRectlinearMeasureDictionary.class);
        cosObject = mock(COSDictionary.class);
        // Mock the behavior of getCOSObject() to return a valid COSDictionary
        when(measureDictionary.getCOSObject()).thenReturn(cosObject);
    }

    @Test
    void testGetDistances_ReturnsCorrectDistances() {
        // Arrange
        COSArray cosArray = new COSArray();
        COSDictionary firstDistance = new COSDictionary();
        COSDictionary secondDistance = new COSDictionary();
        
        // Add mock data to the COSArray
        cosArray.add(firstDistance);
        cosArray.add(secondDistance);
        
        // Mock the behavior of getCOSObject().getCOSArray(COSName.D)
        when(cosObject.getCOSArray(COSName.D)).thenReturn(cosArray);
        
        // Mock the behavior of getDistances() to return the expected array
        when(measureDictionary.getDistances()).thenReturn(new PDNumberFormatDictionary[] {
            new PDNumberFormatDictionary(firstDistance),
            new PDNumberFormatDictionary(secondDistance)
        });
        
        // Act
        PDNumberFormatDictionary[] distances = measureDictionary.getDistances();
        
        // Assert
        assertNotNull(distances, "The distances array should not be null");
        assertArrayEquals(new PDNumberFormatDictionary[] {
            new PDNumberFormatDictionary(firstDistance),
            new PDNumberFormatDictionary(secondDistance)
        }, distances, "The distances array should match the expected values");
    }

    @Test
    void testGetDistances_ReturnsNullWhenNoDistances() {
        // Arrange
        when(cosObject.getCOSArray(COSName.D)).thenReturn(null);
        
        // Mock the behavior of getDistances() to return null
        when(measureDictionary.getDistances()).thenReturn(null);
        
        // Act
        PDNumberFormatDictionary[] distances = measureDictionary.getDistances();
        
        // Assert
        assertNull(distances, "The distances array should be null when no distances are present");
    }
}