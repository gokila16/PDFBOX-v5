package org.apache.pdfbox.pdmodel.common.function;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class PDFunctionType0_getEncodeForParameter_Test {

    private PDFunctionType0 pdfFunctionType0;

    @BeforeEach
    public void setUp() {
        pdfFunctionType0 = Mockito.mock(PDFunctionType0.class);
    }

    @Test
    public void testGetEncodeForParameter_NullEncodeValues_ReturnsNull() {
        // Arrange
        int parameterNumber = 0;

        // Mocking the getEncodeValues method to return null
        Mockito.when(pdfFunctionType0.getEncodeValues()).thenReturn(null);

        // Act
        PDRange result = pdfFunctionType0.getEncodeForParameter(parameterNumber);

        // Assert
        assertNull(result);
    }
}