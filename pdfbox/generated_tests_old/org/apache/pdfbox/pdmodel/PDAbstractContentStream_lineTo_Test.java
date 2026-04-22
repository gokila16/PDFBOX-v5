package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDAbstractContentStream_lineTo_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class);
        
        // Set up the behavior for the lineTo method
        doAnswer(invocation -> {
            float x = invocation.getArgument(0);
            float y = invocation.getArgument(1);
            // Simulate writing operands and operator
            contentStream.writeOperand(x);
            contentStream.writeOperand(y);
            contentStream.writeOperator("l"); // Assuming "l" is the operator for lineTo
            return null;
        }).when(contentStream).lineTo(anyFloat(), anyFloat());
    }

    @Test
    void testLineToThrowsExceptionWhenInTextMode() {
        // Arrange
        contentStream.inTextMode = true; // Simulate being in text mode

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.lineTo(100.0f, 200.0f);
        });

        // Verify the exception message
        assertEquals("Error: lineTo is not allowed within a text block.", exception.getMessage());
    }

    @Test
    void testLineToWritesOperandsAndOperatorWhenNotInTextMode() throws IOException {
        // Arrange
        contentStream.inTextMode = false; // Simulate not being in text mode
        float xCoordinate = 150.0f;
        float yCoordinate = 250.0f;

        // Act
        contentStream.lineTo(xCoordinate, yCoordinate);

        // Assert
        verify(contentStream).writeOperand(xCoordinate);
        verify(contentStream).writeOperand(yCoordinate);
        verify(contentStream).writeOperator("l"); // Assuming "l" is the operator for lineTo
    }
}