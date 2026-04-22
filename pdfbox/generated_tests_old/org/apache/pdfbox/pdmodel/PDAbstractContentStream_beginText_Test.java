package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PDAbstractContentStream_beginText_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        contentStream = new PDAbstractContentStream(new PDDocument(), new OutputStream() {
            @Override
            public void write(int b) {
                // Mock implementation for testing
            }
        }, new PDResources()) {
            // Mock implementation of the abstract class
            @Override
            protected void writeOperator(String operator) {
                // Mock implementation for testing
            }
        };
    }

    @Test
    void testBeginTextSuccessfully() {
        // Act & Assert
        assertDoesNotThrow(() -> {
            contentStream.beginText();
        }, "beginText should not throw an exception when called for the first time.");
    }

    @Test
    void testBeginTextThrowsExceptionOnNestedCall() {
        // Arrange
        try {
            contentStream.beginText(); // First call should succeed
        } catch (IOException e) {
            // Handle the IOException if it occurs
            throw new RuntimeException(e);
        }

        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            try {
                contentStream.beginText(); // Second call should throw an exception
            } catch (IOException e) {
                // Handle the IOException if it occurs
                throw new RuntimeException(e);
            }
        }, "beginText should throw IllegalStateException when called again without ending the previous text operation.");

        // Verify the exception message
        assertEquals("Error: Nested beginText() calls are not allowed.", exception.getMessage());
    }
}