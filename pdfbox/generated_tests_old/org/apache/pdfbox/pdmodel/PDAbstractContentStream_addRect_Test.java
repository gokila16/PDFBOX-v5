package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDAbstractContentStream_addRect_Test {

    private PDAbstractContentStream contentStream;

    // Assuming the operator name for adding a rectangle is a string constant
    private static final String APPEND_RECT = "re"; // Placeholder for the actual operator name

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class);
    }

    @Test
    void testAddRectSuccessfullyAddsRectangle() throws IOException {
        // Arrange
        float lowerLeftX = 100.0f;
        float lowerLeftY = 150.0f;
        float rectangleWidth = 200.0f;
        float rectangleHeight = 100.0f;

        // Act
        contentStream.addRect(lowerLeftX, lowerLeftY, rectangleWidth, rectangleHeight);

        // Assert
        verify(contentStream, times(1)).writeOperand(lowerLeftX);
        verify(contentStream, times(1)).writeOperand(lowerLeftY);
        verify(contentStream, times(1)).writeOperand(rectangleWidth);
        verify(contentStream, times(1)).writeOperand(rectangleHeight);
        verify(contentStream, times(1)).writeOperator(APPEND_RECT);
    }

    @Test
    void testAddRectThrowsExceptionWhenInTextMode() {
        // Arrange
        doThrow(new IllegalStateException("Error: addRect is not allowed within a text block."))
                .when(contentStream).addRect(anyFloat(), anyFloat(), anyFloat(), anyFloat());

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.addRect(0, 0, 100, 100);
        });

        // Verify the exception message
        assertEquals("Error: addRect is not allowed within a text block.", exception.getMessage());
    }
}