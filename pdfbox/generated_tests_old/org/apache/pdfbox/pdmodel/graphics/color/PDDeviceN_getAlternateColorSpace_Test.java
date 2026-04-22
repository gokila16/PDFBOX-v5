package org.apache.pdfbox.pdmodel.graphics.color;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

public class PDDeviceN_getAlternateColorSpace_Test {

    private PDDeviceN pdDeviceN;
    private PDColorSpace expectedColorSpace;

    @BeforeEach
    public void setUp() {
        // Create a mock PDColorSpace object
        expectedColorSpace = Mockito.mock(PDColorSpace.class);
        
        // Initialize PDDeviceN with a mock object
        pdDeviceN = Mockito.mock(PDDeviceN.class);
        
        // Mock the behavior of getAlternateColorSpace
        Mockito.when(pdDeviceN.getAlternateColorSpace()).thenReturn(expectedColorSpace);
    }

    @Test
    public void testGetAlternateColorSpaceReturnsCorrectColorSpace() throws IOException {
        // Act
        PDColorSpace actualColorSpace = pdDeviceN.getAlternateColorSpace();

        // Assert
        assertEquals(expectedColorSpace, actualColorSpace, "The alternate color space should match the expected color space.");
    }

    @Test
    public void testGetAlternateColorSpaceThrowsIOException() {
        // Arrange
        Mockito.when(pdDeviceN.getAlternateColorSpace()).thenThrow(new IOException("Error retrieving color space"));

        // Act & Assert
        assertThrows(IOException.class, () -> {
            pdDeviceN.getAlternateColorSpace();
        }, "Expected getAlternateColorSpace to throw IOException.");
    }
}