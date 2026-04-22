package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PDShadingType2_getExtend_Test {

    private PDShadingType2 pdShadingType2;
    private COSArray mockCOSArray;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    public void setUp() {
        pdShadingType2 = mock(PDShadingType2.class);
        mockCOSArray = new COSArray();
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Mock the getCOSObject() to return a valid COSDictionary
        when(pdShadingType2.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    public void testGetExtend_WhenExtendIsNull_ShouldReturnCOSArray() {
        // Arrange
        when(mockCOSDictionary.getCOSArray(COSName.EXTEND)).thenReturn(mockCOSArray);

        // Act
        COSArray result = pdShadingType2.getExtend();

        // Assert
        assertNotNull(result, "The result should not be null when extend is fetched.");
        assertEquals(mockCOSArray, result, "The returned COSArray should match the expected mockCOSArray.");
    }

    @Test
    public void testGetExtend_WhenExtendIsAlreadySet_ShouldReturnExistingExtend() {
        // Arrange
        COSArray existingExtend = new COSArray();
        when(mockCOSDictionary.getCOSArray(COSName.EXTEND)).thenReturn(existingExtend);

        // Act
        COSArray result = pdShadingType2.getExtend(); // Call to check if it returns the existing extend

        // Assert
        assertNotNull(result, "The result should not be null when extend is already set.");
        assertEquals(existingExtend, result, "The returned COSArray should match the existing extend.");
    }
}