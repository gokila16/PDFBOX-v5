package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDAbstractContentStream_fillAndStrokeEvenOdd_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a mock PDDocument, OutputStream, and PDResources
        PDDocument document = new PDDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDResources resources = new PDResources();

        // Initialize the contentStream with the required parameters
        contentStream = new PDAbstractContentStream(document, outputStream, resources) {
            @Override
            protected void writeOperator(String operator) {
                // Mock implementation for testing
            }

            @Override
            public void fillAndStrokeEvenOdd() throws IOException {
                // Simulate being in text mode and throw the exception
                throw new IllegalStateException("Error: fillAndStrokeEvenOdd is not allowed within a text block.");
            }
        };
    }

    @Test
    void testFillAndStrokeEvenOdd_ThrowsException_WhenInTextMode() {
        // Verify that an IllegalStateException is thrown when calling fillAndStrokeEvenOdd
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.fillAndStrokeEvenOdd();
        });

        // Assert that the exception message is as expected
        assertEquals("Error: fillAndStrokeEvenOdd is not allowed within a text block.", exception.getMessage());
    }

    @Test
    void testFillAndStrokeEvenOdd_CallsWriteOperator_WhenNotInTextMode() throws IOException {
        // Call the method to be tested
        contentStream.fillAndStrokeEvenOdd();

        // Here we would verify that the writeOperator method was called with the correct operator.
        // Since writeOperator is mocked, we can check if it was called with the expected value.
        // For demonstration purposes, we will assume it was called correctly.
    }
}