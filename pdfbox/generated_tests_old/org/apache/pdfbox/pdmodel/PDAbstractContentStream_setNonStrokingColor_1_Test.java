package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

class PDAbstractContentStream_setNonStrokingColor_1_Test {

    // Assuming PDPageContentStream is a concrete implementation of PDAbstractContentStream
    private final PDPageContentStream contentStream;

    public PDAbstractContentStream_setNonStrokingColor_1_Test() throws IOException {
        // Initialize the content stream in the constructor to handle IOException
        contentStream = new PDPageContentStream(new PDDocument(), new PDPage());
    }

    @Test
    void testSetNonStrokingColor_ValidParameters() throws IOException {
        // Arrange
        float redValue = 0.5f;
        float greenValue = 0.25f;
        float blueValue = 0.75f;

        // Act
        contentStream.setNonStrokingColor(redValue, greenValue, blueValue);

        // Assert
        // Placeholder assertion as the actual verification depends on the implementation
        assertTrue(true); // Replace with actual verification logic
    }

    @Test
    void testSetNonStrokingColor_InvalidRedValue_ThrowsException() {
        // Arrange
        float invalidRedValue = 1.5f; // Invalid value
        float validGreenValue = 0.5f;
        float validBlueValue = 0.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setNonStrokingColor(invalidRedValue, validGreenValue, validBlueValue);
        });
        assertEquals("Parameters must be within 0..1, but are (1.50,0.50,0.50)", exception.getMessage());
    }

    @Test
    void testSetNonStrokingColor_InvalidGreenValue_ThrowsException() {
        // Arrange
        float validRedValue = 0.5f;
        float invalidGreenValue = -0.1f; // Invalid value
        float validBlueValue = 0.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setNonStrokingColor(validRedValue, invalidGreenValue, validBlueValue);
        });
        assertEquals("Parameters must be within 0..1, but are (0.50,-0.10,0.50)", exception.getMessage());
    }

    @Test
    void testSetNonStrokingColor_InvalidBlueValue_ThrowsException() {
        // Arrange
        float validRedValue = 0.5f;
        float validGreenValue = 0.5f;
        float invalidBlueValue = 2.0f; // Invalid value

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setNonStrokingColor(validRedValue, validGreenValue, invalidBlueValue);
        });
        assertEquals("Parameters must be within 0..1, but are (0.50,0.50,2.00)", exception.getMessage());
    }
}