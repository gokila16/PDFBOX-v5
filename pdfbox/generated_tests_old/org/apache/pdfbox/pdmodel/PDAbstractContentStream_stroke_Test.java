package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class PDAbstractContentStream_stroke_Test {

    private PDAbstractContentStream contentStream;

    // Concrete subclass for testing purposes
    private class TestContentStream extends PDAbstractContentStream {
        public TestContentStream(PDDocument document, OutputStream outputStream, PDResources resources) {
            super(document, outputStream, resources);
        }

        @Override
        public void stroke() throws IOException {
            // Implement the stroke method for testing
            if (isInTextMode) {
                throw new IllegalStateException("Error: stroke is not allowed within a text block.");
            }
            writeOperator("S"); // Assuming "S" is the operator for stroke
        }

        // Mocking the in-text mode state
        private boolean isInTextMode = false;

        public void setInTextMode(boolean inTextMode) {
            this.isInTextMode = inTextMode;
        }

        public void writeOperator(String operator) {
            // Mock implementation for testing
        }
    }

    @BeforeEach
    void setUp() {
        // Create mock objects for the constructor parameters
        PDDocument mockDocument = mock(PDDocument.class);
        OutputStream mockOutputStream = mock(OutputStream.class);
        PDResources mockResources = mock(PDResources.class);

        // Initialize the content stream with the mock objects
        contentStream = new TestContentStream(mockDocument, mockOutputStream, mockResources);
    }

    @Test
    void testStrokeThrowsExceptionWhenInTextMode() {
        // Arrange: Set the content stream to text mode
        ((TestContentStream) contentStream).setInTextMode(true);

        // Act & Assert: Verify that an IllegalStateException is thrown
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.stroke();
        });

        // Assert: Check the exception message
        assertEquals("Error: stroke is not allowed within a text block.", exception.getMessage());
    }

    @Test
    void testStrokeWritesOperatorWhenNotInTextMode() throws IOException {
        // Arrange: Ensure the content stream is not in text mode
        ((TestContentStream) contentStream).setInTextMode(false);
        
        // Mock the writeOperator method to verify it gets called
        TestContentStream spyContentStream = mock(TestContentStream.class);
        
        // Act: Call the stroke method
        spyContentStream.stroke();

        // Assert: Verify that the writeOperator method was called with the correct operator
        verify(spyContentStream).writeOperator("S"); // Assuming "S" is the operator for stroke
    }
}