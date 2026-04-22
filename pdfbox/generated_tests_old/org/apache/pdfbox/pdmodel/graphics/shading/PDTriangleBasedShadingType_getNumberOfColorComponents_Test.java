package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class PDTriangleBasedShadingType_getNumberOfColorComponents_Test {

    private PDTriangleBasedShadingType shadingType;

    @BeforeEach
    void setUp() {
        shadingType = Mockito.mock(PDTriangleBasedShadingType.class);
    }

    @Test
    void testGetNumberOfColorComponents_WithFunction() throws IOException {
        // Arrange
        when(shadingType.getFunction()).thenReturn(Mockito.mock(org.apache.pdfbox.pdmodel.common.function.PDFunction.class));
        // Mocking ColorSpace as a generic Object since the specific class is not found
        Object mockColorSpace = Mockito.mock(Object.class);
        when(shadingType.getColorSpace()).thenReturn(mockColorSpace);
        
        // Act
        int numberOfComponents = shadingType.getNumberOfColorComponents();
        
        // Assert
        assertEquals(1, numberOfComponents, "Expected number of color components to be 1 when function is present.");
    }

    @Test
    void testGetNumberOfColorComponents_WithColorSpace() throws IOException {
        // Arrange
        Object mockColorSpace = Mockito.mock(Object.class);
        when(mockColorSpace.getClass().getMethod("getNumberOfComponents").invoke(mockColorSpace)).thenReturn(3); // Mocking a color space with 3 components
        when(shadingType.getFunction()).thenReturn(null); // No function present
        when(shadingType.getColorSpace()).thenReturn(mockColorSpace);
        
        // Act
        int numberOfComponents = shadingType.getNumberOfColorComponents();
        
        // Assert
        assertEquals(3, numberOfComponents, "Expected number of color components to match the color space components.");
    }

    @Test
    void testGetNumberOfColorComponents_CachedValue() throws IOException {
        // Arrange
        when(shadingType.getFunction()).thenReturn(null);
        Object mockColorSpace = Mockito.mock(Object.class);
        when(mockColorSpace.getClass().getMethod("getNumberOfComponents").invoke(mockColorSpace)).thenReturn(4); // Mocking a color space with 4 components
        when(shadingType.getColorSpace()).thenReturn(mockColorSpace);
        
        // Act
        int firstCall = shadingType.getNumberOfColorComponents(); // First call to set the value
        int secondCall = shadingType.getNumberOfColorComponents(); // Second call to check caching
        
        // Assert
        assertEquals(4, firstCall, "Expected number of color components to be 4 on first call.");
        assertEquals(firstCall, secondCall, "Expected the second call to return the cached value.");
    }
}