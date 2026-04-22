package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Assuming COSBase is a class in the same package or imported correctly
class COSBase {
    // Mock implementation for testing purposes
}

class PDAbstractContentStream_endText_Test {

    private PDAbstractContentStream contentStream;

    @BeforeEach
    void setUp() {
        // Create a mock implementation of PDAbstractContentStream
        contentStream = new PDAbstractContentStream(new PDDocument(), new OutputStream() {
            @Override
            public void write(int b) {
                // No-op for testing
            }
        }, new PDResources()) {
            @Override
            protected void processOperator(String operator, List<COSBase> operands) throws IOException {
                // No-op for testing
            }
        };
    }

    @Test
    void testEndTextWithoutBeginTextThrowsIllegalStateException() {
        // Act & Assert: Verify that calling endText throws an IllegalStateException
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            contentStream.endText();
        });

        // Assert: Check the exception message
        assertEquals("Error: You must call beginText() before calling endText.", exception.getMessage());
    }

    @Test
    void testEndTextAfterBeginTextDoesNotThrow() throws IOException {
        // Arrange: Call beginText to set inTextMode to true
        contentStream.beginText();

        // Act & Assert: Verify that calling endText does not throw an exception
        assertDoesNotThrow(() -> {
            contentStream.endText();
        });
    }

    @Test
    void testEndTextCalledTwiceThrowsIOException() throws IOException {
        // Arrange: Call beginText and then endText
        contentStream.beginText();
        contentStream.endText();

        // Act & Assert: Verify that calling endText again throws an IOException
        IOException exception = assertThrows(IOException.class, () -> {
            contentStream.endText();
        });

        // Assert: Check the exception message
        assertEquals("Error: You cannot nest endText calls.", exception.getMessage());
    }
}