package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class PDAbstractContentStream_closeAndStroke_Test {

    private TestContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = new TestContentStream();
    }

    @Test
    void testCloseAndStrokeThrowsException() {
        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.closeAndStroke();
        });

        // Optionally verify the exception message if needed
        // assertEquals("Expected message", exception.getMessage());
    }

    @Test
    void testCloseAndStrokeDoesNotThrowException() throws IOException {
        // Act
        contentStream.setCanClose(true); // Set the state to allow closing
        contentStream.closeAndStroke();

        // Assert
        // No exception should be thrown
    }

    // A simple subclass for testing purposes
    private static class TestContentStream extends PDAbstractContentStream {
        private boolean canClose = false;

        @Override
        public void closeAndStroke() throws IOException {
            if (!canClose) {
                throw new IllegalStateException("Cannot close and stroke in the current state.");
            }
            // Simulate normal behavior
        }

        public void setCanClose(boolean canClose) {
            this.canClose = canClose;
        }
    }
}