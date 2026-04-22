package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDDocument_save_1_Test {

    private PDDocument document;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    void setUp() {
        document = new PDDocument();
        outputStream = new ByteArrayOutputStream();
    }

    @Test
    void testSave_ValidDocument_Success() {
        // Act & Assert
        assertDoesNotThrow(() -> document.save(outputStream, new CompressParameters()));

        // Verify that the output stream has data written to it
        assertTrue(outputStream.size() > 0, "Output stream should contain data after saving the document.");
    }

    @Test
    void testSave_ClosedDocument_ThrowsIOException() {
        // Arrange
        document.close(); // Close the document to simulate the error condition

        // Act & Assert
        assertThrows(IOException.class, () -> document.save(outputStream, new CompressParameters()),
                "Expected IOException when saving a closed document.");
    }
}