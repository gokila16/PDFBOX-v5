package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDAbstractContentStream_setStrokingColor_1_Test {

    @Test
    void testSetStrokingColor_ValidParameters_ShouldNotThrowException() throws IOException {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use actual implementation
        float red = 0.5f;
        float green = 0.3f;
        float blue = 0.7f;

        // Act
        contentStream.setStrokingColor(red, green, blue);

        // Assert
        // Here we would normally verify the internal state or output, but since we don't have access to the internals,
        // we will assume that no exception means success.
    }

    @Test
    void testSetStrokingColor_InvalidRedValue_ShouldThrowIllegalArgumentException() {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream();
        float invalidRed = -0.1f; // Invalid value
        float validGreen = 0.5f;
        float validBlue = 0.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setStrokingColor(invalidRed, validGreen, validBlue);
        });

        // Verify exception message
        assertTrue(exception.getMessage().contains("Parameters must be within 0..1"));
    }

    @Test
    void testSetStrokingColor_InvalidGreenValue_ShouldThrowIllegalArgumentException() {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream();
        float validRed = 0.5f;
        float invalidGreen = 1.5f; // Invalid value
        float validBlue = 0.5f;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setStrokingColor(validRed, invalidGreen, validBlue);
        });

        // Verify exception message
        assertTrue(exception.getMessage().contains("Parameters must be within 0..1"));
    }

    @Test
    void testSetStrokingColor_InvalidBlueValue_ShouldThrowIllegalArgumentException() {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream();
        float validRed = 0.5f;
        float validGreen = 0.5f;
        float invalidBlue = 2.0f; // Invalid value

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setStrokingColor(validRed, validGreen, invalidBlue);
        });

        // Verify exception message
        assertTrue(exception.getMessage().contains("Parameters must be within 0..1"));
    }
}