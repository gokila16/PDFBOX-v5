package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;

class PDAbstractContentStream_setLineJoinStyle_Test {

    @Test
    void testSetLineJoinStyle_ValidMiterJoinStyle() throws IOException {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use real instance
        int validMiterJoinStyle = 0; // Miter join style

        // Act
        contentStream.setLineJoinStyle(validMiterJoinStyle);

        // Assert
        verify(contentStream).writeOperand(validMiterJoinStyle);
    }

    @Test
    void testSetLineJoinStyle_ValidRoundJoinStyle() throws IOException {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use real instance
        int validRoundJoinStyle = 1; // Round join style

        // Act
        contentStream.setLineJoinStyle(validRoundJoinStyle);

        // Assert
        verify(contentStream).writeOperand(validRoundJoinStyle);
    }

    @Test
    void testSetLineJoinStyle_ValidBevelJoinStyle() throws IOException {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use real instance
        int validBevelJoinStyle = 2; // Bevel join style

        // Act
        contentStream.setLineJoinStyle(validBevelJoinStyle);

        // Assert
        verify(contentStream).writeOperand(validBevelJoinStyle);
    }

    @Test
    void testSetLineJoinStyle_InvalidJoinStyle_ThrowsIllegalArgumentException() {
        // Arrange
        PDAbstractContentStream contentStream = new PDAbstractContentStream(); // Use real instance
        int invalidJoinStyle = 3; // Invalid join style

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            contentStream.setLineJoinStyle(invalidJoinStyle);
        });
    }
}