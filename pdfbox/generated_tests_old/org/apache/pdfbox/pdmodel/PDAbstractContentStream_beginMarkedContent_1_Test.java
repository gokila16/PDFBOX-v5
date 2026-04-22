package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDAbstractContentStream_beginMarkedContent_1_Test {

    private TestContentStream contentStream;

    // A concrete subclass for testing purposes
    private static class TestContentStream extends PDAbstractContentStream {
        // Constructor that matches the required parameters
        protected TestContentStream(PDDocument document, OutputStream outputStream, PDResources resources) {
            super(document, outputStream, resources);
        }

        @Override
        public void beginMarkedContent(COSName tag, int mcid) throws IOException {
            // Implementation can be empty for this test
        }
        
        // Other abstract methods must be implemented or can be left empty
    }

    @BeforeEach
    void setUp() {
        // Create a dummy PDDocument, OutputStream, and PDResources for testing
        PDDocument document = new PDDocument();
        OutputStream outputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                // No-op for testing
            }
        };
        PDResources resources = new PDResources();
        
        contentStream = new TestContentStream(document, outputStream, resources);
    }

    @Test
    void testBeginMarkedContent_NegativeMCID_ThrowsIllegalArgumentException() {
        // Arrange
        COSName tag = COSName.getPDFName("ExampleTag");
        int mcid = -1;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            contentStream.beginMarkedContent(tag, mcid);
        });

        // Verify the exception message
        assertEquals("mcid should not be negative", exception.getMessage());
    }
}