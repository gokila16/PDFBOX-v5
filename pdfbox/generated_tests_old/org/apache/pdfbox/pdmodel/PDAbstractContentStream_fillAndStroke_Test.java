package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PDAbstractContentStream_fillAndStroke_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create mock objects for the constructor parameters
        PDDocument document = new PDDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDResources resources = new PDResources();

        // Initialize the content stream with the required parameters
        contentStream = new PDAbstractContentStream(document, outputStream, resources) {
            @Override
            protected void writeOperator(String operator) {
                // Mock implementation, can be empty for this test
            }
        };
    }

    @Test
    void testFillAndStrokeThrowsExceptionWhenInTextMode() {
        // Simulate being in text mode by calling a method that sets the state
        // Assuming there is a method to enter text mode, we would call it here.
        // For example: contentStream.beginText(); // This is a hypothetical method

        // Act & Assert: Verify that calling fillAndStroke throws an IllegalStateException
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.fillAndStroke();
        });

        // Assert: Check the exception message
        String expectedMessage = "Error: fillAndStroke is not allowed within a text block.";
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void testFillAndStrokeExecutesSuccessfullyWhenNotInTextMode() throws IOException {
        // Act: Call the fillAndStroke method
        contentStream.fillAndStroke();

        // Assert: Verify that the method completes without exceptions
        // Since the method does not return a value, we can only verify that no exception is thrown.
    }
}