package org.apache.pdfbox.pdmodel.graphics.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class PDSoftMask_getTransferFunction_Test {

    private PDSoftMask pdSoftMask;
    private COSDictionary mockCOSDictionary;
    private COSBase mockCOSBase;

    @BeforeEach
    void setUp() {
        // Initialize the COSDictionary mock
        mockCOSDictionary = mock(COSDictionary.class);
        
        // Create the PDSoftMask instance with the mocked COSDictionary
        pdSoftMask = new PDSoftMask(mockCOSDictionary);
    }

    @Test
    void testGetTransferFunction_WhenNoTransferFunctionDefined_ShouldReturnNull() throws IOException {
        // Arrange
        when(mockCOSDictionary.getDictionaryObject(COSName.TR)).thenReturn(null);

        // Act
        Object resultFunction = pdSoftMask.getTransferFunction(); // Change PDFunction to Object

        // Assert
        assertEquals(null, resultFunction, "The transfer function should be null when no transfer function is defined.");
    }
}