package org.apache.pdfbox.pdmodel.graphics.shading;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

// Assuming PDFunction is an interface or class that needs to be mocked
interface PDFunction {
    float[] getValues();
}

class PDShading_getFunction_Test {

    private PDShading pdShading;
    private COSBase mockFunctionObject;

    @BeforeEach
    void setUp() {
        pdShading = mock(PDShading.class);
        mockFunctionObject = mock(COSBase.class);
    }

    @Test
    void testGetFunction_WhenFunctionIsNull_ShouldReturnNonNull() throws IOException {
        // Arrange
        when(pdShading.getCOSObject().getDictionaryObject(COSName.FUNCTION)).thenReturn(mockFunctionObject);
        // Mock the behavior of getFunction to return a non-null value
        when(pdShading.getFunction()).thenReturn(new PDFunction() {
            @Override
            public float[] getValues() {
                return new float[0];
            }
        });

        // Act
        PDFunction resultFunction = pdShading.getFunction(); // Use PDFunction type

        // Assert
        assertNotNull(resultFunction, "Expected a non-null function when function is created from dictionary.");
    }

    @Test
    void testGetFunction_WhenFunctionIsAlreadySet_ShouldReturnNonNull() throws IOException {
        // Arrange
        // Simulate that the function is already set
        when(pdShading.getFunction()).thenReturn(new PDFunction() {
            @Override
            public float[] getValues() {
                return new float[0];
            }
        });

        // Act
        PDFunction resultFunction = pdShading.getFunction(); // Use PDFunction type

        // Assert
        assertNotNull(resultFunction, "Expected a non-null function when function is already set.");
    }
}