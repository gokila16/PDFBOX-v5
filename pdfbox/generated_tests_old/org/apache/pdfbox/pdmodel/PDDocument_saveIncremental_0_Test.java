package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PDDocument_saveIncremental_0_Test {

    private PDDocument pdDocument;

    @BeforeEach
    void setUp() {
        // Initialize the PDDocument object before each test
        pdDocument = new PDDocument();
    }

    @Test
    void testSaveIncrementalThrowsExceptionWhenDocumentNotLoaded() {
        // Arrange
        OutputStream outputStream = new ByteArrayOutputStream();

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> {
            pdDocument.saveIncremental(outputStream);
        }, "Expected saveIncremental to throw an IllegalStateException when document is not loaded from a file or stream");
    }

    @Test
    void testSaveIncrementalDoesNotThrowExceptionWhenDocumentIsLoaded() throws IOException {
        // Arrange
        // Simulate a loaded state by creating a new PDDocument and adding a page
        pdDocument.addPage(new PDPage()); // Adding a page to simulate a loaded document

        // Create a ByteArrayOutputStream to simulate the output stream
        OutputStream outputStream = new ByteArrayOutputStream();

        // Act & Assert
        assertDoesNotThrow(() -> {
            pdDocument.saveIncremental(outputStream);
        }, "Expected saveIncremental to execute without throwing an exception when document is loaded");
    }
}