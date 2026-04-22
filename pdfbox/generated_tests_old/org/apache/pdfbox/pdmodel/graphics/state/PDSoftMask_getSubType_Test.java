package org.apache.pdfbox.pdmodel.graphics.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDSoftMask_getSubType_Test {

    private PDSoftMask pdSoftMask;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary to pass to the PDSoftMask constructor
        mockCOSDictionary = mock(COSDictionary.class);
        pdSoftMask = new PDSoftMask(mockCOSDictionary); // Use the constructor that takes a COSDictionary
    }

    @Test
    void testGetSubType_WhenSubTypeIsNull_ShouldReturnCOSNameS() {
        // Arrange
        COSName expectedSubType = COSName.getPDFName("Alpha");
        when(mockCOSDictionary.getCOSName(COSName.S)).thenReturn(expectedSubType);

        // Act
        COSName actualSubType = pdSoftMask.getSubType();

        // Assert
        assertEquals(expectedSubType, actualSubType, "The subtype should be 'Alpha' when it is retrieved for the first time.");
    }

    @Test
    void testGetSubType_WhenSubTypeIsAlreadySet_ShouldReturnCachedValue() {
        // Arrange
        COSName expectedSubType = COSName.getPDFName("Luminosity");
        when(mockCOSDictionary.getCOSName(COSName.S)).thenReturn(expectedSubType);

        // Act
        COSName actualSubType = pdSoftMask.getSubType();

        // Assert
        assertEquals(expectedSubType, actualSubType, "The subtype should return the cached value 'Luminosity'.");
    }
}