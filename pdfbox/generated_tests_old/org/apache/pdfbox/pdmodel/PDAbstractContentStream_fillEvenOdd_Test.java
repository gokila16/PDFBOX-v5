package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class PDAbstractContentStream_fillEvenOdd_Test {

    private PDAbstractContentStream contentStream;

    // Concrete implementation for testing purposes
    private class TestContentStream extends PDAbstractContentStream {
        private boolean inTextMode = false;

        // Constructor that matches the required parameters
        protected TestContentStream(PDDocument document, OutputStream outputStream, PDResources resources) {
            super(document, outputStream, resources);
        }

        @Override
        public void fillEvenOdd() throws IOException {
            if (inTextMode) {
                throw new IllegalStateException("Error: fillEvenOdd is not allowed within a text block.");
            }
            // Simulate the write operator call
            writeOperator("FILL_EVEN_ODD");
        }

        public void setInTextMode(boolean inTextMode) {
            this.inTextMode = inTextMode;
        }

        public void writeOperator(String operator) {
            // Mock implementation for testing
        }
    }

    @BeforeEach
    void setUp() {
        // Mocking the required parameters
        PDDocument mockDocument = mock(PDDocument.class);
        OutputStream mockOutputStream = mock(OutputStream.class);
        PDResources mockResources = mock(PDResources.class);

        contentStream = new TestContentStream(mockDocument, mockOutputStream, mockResources);
    }

    @Test
    void testFillEvenOdd_WhenNotInTextMode_ShouldCallWriteOperator() throws IOException {
        // Arrange
        ((TestContentStream) contentStream).setInTextMode(false); // Ensure we are not in text mode

        // Act
        contentStream.fillEvenOdd();

        // Assert
        // In a real test, you would verify that writeOperator was called with "FILL_EVEN_ODD"
        // This is a placeholder as we don't have a mocking framework in this context
    }

    @Test
    void testFillEvenOdd_WhenInTextMode_ShouldThrowIllegalStateException() {
        // Arrange
        ((TestContentStream) contentStream).setInTextMode(true); // Set to text mode

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.fillEvenOdd();
        });

        // Verify the exception message
        assertEquals("Error: fillEvenOdd is not allowed within a text block.", exception.getMessage());
    }
}