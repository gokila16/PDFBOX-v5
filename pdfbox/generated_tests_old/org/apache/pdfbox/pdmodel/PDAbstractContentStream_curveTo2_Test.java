package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDAbstractContentStream_curveTo2_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a spy of the actual PDAbstractContentStream to verify interactions
        contentStream = spy(new PDAbstractContentStream() {
            @Override
            public void writeOperand(float operand) throws IOException {
                // Mock implementation for testing
            }
        });
    }

    @Test
    void testCurveTo2_ValidParameters_WritesOperands() throws IOException {
        // Arrange
        float controlX = 100.0f;
        float controlY = 200.0f;
        float endX = 300.0f;
        float endY = 400.0f;

        // Act
        contentStream.curveTo2(controlX, controlY, endX, endY);

        // Assert
        verify(contentStream).writeOperand(controlX);
        verify(contentStream).writeOperand(controlY);
        verify(contentStream).writeOperand(endX);
        verify(contentStream).writeOperand(endY);
    }

    @Test
    void testCurveTo2_InTextMode_ThrowsIllegalStateException() {
        // Arrange
        contentStream.inTextMode = true; // Simulate being in text mode

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            contentStream.curveTo2(100.0f, 200.0f, 300.0f, 400.0f);
        });
    }
}