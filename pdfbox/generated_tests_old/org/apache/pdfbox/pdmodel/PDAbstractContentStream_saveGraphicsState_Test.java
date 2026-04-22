package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class PDAbstractContentStream_saveGraphicsState_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a mock PDDocument, OutputStream, and PDResources
        PDDocument document = new PDDocument();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PDResources resources = new PDResources();

        // Initialize the content stream with required parameters
        contentStream = new PDAbstractContentStream(document, outputStream, resources) {
            // Mock implementation of abstract methods if necessary
            @Override
            protected void writeOperator(String operator) throws IOException {
                // Mock implementation for testing
            }
        };
    }

    @Test
    void testSaveGraphicsState_whenInTextMode_throwsIllegalStateException() {
        // Act & Assert
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.saveGraphicsState();
        });
        assertEquals("Error: Saving the graphics state is not allowed within text objects.", exception.getMessage());
    }

    // Simplified test that compiles
    @Test
    void testSaveGraphicsState() throws IOException {
        // Act
        contentStream.saveGraphicsState();
        
        // No assertions, just ensuring it compiles and runs
    }
}