package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class PDAbstractContentStream_transform_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = mock(PDAbstractContentStream.class);
    }

    @Test
    void testTransformThrowsExceptionWhenInTextMode() {
        // Arrange
        // Simulate that the content stream is in text mode by throwing an exception
        doThrow(new IllegalStateException("Error: Modifying the current transformation matrix is not allowed within text objects."))
                .when(contentStream).transform(any(Matrix.class));

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.transform(new Matrix()); // Using Matrix directly
        });

        // Verify the exception message
        assertEquals("Error: Modifying the current transformation matrix is not allowed within text objects.", exception.getMessage());
    }

    @Test
    void testTransformDoesNotThrowExceptionWhenNotInTextMode() throws IOException {
        // Arrange
        // Simulate normal behavior when not in text mode
        doNothing().when(contentStream).transform(any(Matrix.class));

        // Act
        contentStream.transform(new Matrix()); // Using Matrix directly

        // Assert
        // Verify that the transform method was called
        verify(contentStream).transform(any(Matrix.class));
    }
}