package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDAbstractContentStream_setNonStrokingColor_3_Test {

    @Test
    void testSetNonStrokingColor_ValidGrayValue() throws IOException {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use actual implementation
        float validGrayValue = 0.5f; // A valid gray value within the range 0..1

        // Act
        contentStream.setNonStrokingColor(validGrayValue);

        // Assert
        // Here you would typically verify the state of the contentStream or any side effects
        // Since we don't have the actual implementation details, we can't verify specific calls
        // This is a placeholder for actual verification logic
    }

    @Test
    void testSetNonStrokingColor_GrayValueTooLow() {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use actual implementation
        float invalidGrayValue = -0.1f; // A gray value below the valid range

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setNonStrokingColor(invalidGrayValue);
        });
        // Verify the exception message
        assertEquals("Parameter must be within 0..1, but is " + invalidGrayValue, exception.getMessage());
    }

    @Test
    void testSetNonStrokingColor_GrayValueTooHigh() {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use actual implementation
        float invalidGrayValue = 1.1f; // A gray value above the valid range

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setNonStrokingColor(invalidGrayValue);
        });
        // Verify the exception message
        assertEquals("Parameter must be within 0..1, but is " + invalidGrayValue, exception.getMessage());
    }
}