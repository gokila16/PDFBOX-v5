package org.apache.pdfbox.pdmodel.graphics.shading;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.geom.AffineTransform;
import org.apache.pdfbox.util.Matrix;

class PDTriangleBasedShadingType_getBitsPerCoordinate_Test {

    private PDTriangleBasedShadingType shadingType;
    private COSDictionary mockCOSDictionary;

    // Concrete subclass for testing purposes
    private static class TestTriangleBasedShadingType extends PDTriangleBasedShadingType {
        public TestTriangleBasedShadingType(COSDictionary cosObject) {
            super(cosObject);
        }

        @Override
        public void collectTriangles(AffineTransform transform, Matrix matrix) {
            // No-op implementation for testing
        }
    }

    @BeforeEach
    void setUp() {
        // Create a mock COSDictionary
        mockCOSDictionary = mock(COSDictionary.class);
        shadingType = new TestTriangleBasedShadingType(mockCOSDictionary);
    }

    @Test
    void testGetBitsPerCoordinate_WhenBitsPerCoordinateIsNotSet_ShouldReturnDefault() {
        // Arrange
        when(mockCOSDictionary.getInt(COSName.BITS_PER_COORDINATE, -1)).thenReturn(-1);
        
        // Act
        int result = shadingType.getBitsPerCoordinate();
        
        // Assert
        assertEquals(-1, result, "Expected bits per coordinate to be -1 when not set.");
    }

    @Test
    void testGetBitsPerCoordinate_WhenBitsPerCoordinateIsSet_ShouldReturnCorrectValue() {
        // Arrange
        when(mockCOSDictionary.getInt(COSName.BITS_PER_COORDINATE, -1)).thenReturn(8);
        
        // Act
        int result = shadingType.getBitsPerCoordinate();
        
        // Assert
        assertEquals(8, result, "Expected bits per coordinate to be 8 when set.");
    }

    @Test
    void testGetBitsPerCoordinate_CachesValueAfterFirstCall() {
        // Arrange
        when(mockCOSDictionary.getInt(COSName.BITS_PER_COORDINATE, -1)).thenReturn(4);
        
        // Act
        int firstCallResult = shadingType.getBitsPerCoordinate();
        int secondCallResult = shadingType.getBitsPerCoordinate();
        
        // Assert
        assertEquals(4, firstCallResult, "Expected bits per coordinate to be 4 on first call.");
        assertEquals(4, secondCallResult, "Expected bits per coordinate to be 4 on second call.");
        verify(mockCOSDictionary, times(1)).getInt(COSName.BITS_PER_COORDINATE, -1);
    }
}