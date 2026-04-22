package org.apache.pdfbox.pdmodel.graphics.shading;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDTriangleBasedShadingType_getBitsPerComponent_Test {

    private PDTriangleBasedShadingType shadingType;
    private COSDictionary mockCOSDictionary;

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Create a mock subclass of PDTriangleBasedShadingType
        shadingType = mock(PDTriangleBasedShadingType.class);
        
        // Set up the behavior for the getCOSObject method to return the mock COSDictionary
        when(shadingType.getCOSObject()).thenReturn(mockCOSDictionary);
    }

    @Test
    void testGetBitsPerComponent_WhenBitsPerColorComponentIsNotSet_ShouldReturnDefaultValue() {
        // Arrange
        when(mockCOSDictionary.getInt(COSName.BITS_PER_COMPONENT, -1)).thenReturn(8);
        
        // Act
        int bitsPerComponent = shadingType.getBitsPerComponent();
        
        // Assert
        assertEquals(8, bitsPerComponent, "Expected bits per component to be 8 when it is set in COSDictionary.");
    }

    @Test
    void testGetBitsPerComponent_WhenBitsPerColorComponentIsSetToMinusOne_ShouldReturnMinusOne() {
        // Arrange
        when(mockCOSDictionary.getInt(COSName.BITS_PER_COMPONENT, -1)).thenReturn(-1);
        
        // Act
        int bitsPerComponent = shadingType.getBitsPerComponent();
        
        // Assert
        assertEquals(-1, bitsPerComponent, "Expected bits per component to be -1 when it is not set.");
    }

    @Test
    void testGetBitsPerComponent_CachesValueAfterFirstCall() {
        // Arrange
        when(mockCOSDictionary.getInt(COSName.BITS_PER_COMPONENT, -1)).thenReturn(16);
        
        // Act
        int firstCall = shadingType.getBitsPerComponent();
        int secondCall = shadingType.getBitsPerComponent();
        
        // Assert
        assertEquals(16, firstCall, "Expected bits per component to be 16 on first call.");
        assertEquals(16, secondCall, "Expected bits per component to be 16 on second call (should be cached).");
        verify(mockCOSDictionary, times(1)).getInt(COSName.BITS_PER_COMPONENT, -1);
    }
}