package org.apache.pdfbox;

import org.apache.pdfbox.io.RandomAccessFile;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for the Loader class.
 */
class LoaderTest {

    /**
     * Tests loading a valid PDF file.
     *
     * @throws IOException if an I/O error occurs
     */
    @Test
    void testLoadPDF_ValidFile_ReturnsPDDocument() throws IOException {
        // Arrange
        Path tempPdfFile = Files.createTempFile("test", ".pdf");
        Files.write(tempPdfFile, new byte[]{0x25, 0x50, 0x44, 0x46, 0x2D}); // Writing a simple PDF header
        File validPdfFile = tempPdfFile.toFile();
        String password = null; // No password for this test
        InputStream keyStore = null; // No keystore for this test
        String alias = null; // No alias for this test

        // Create a stream cache function
        Function<Void, Object> streamCacheCreateFunction = (Void) -> new Object(); // Dummy function

        // Act
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(validPdfFile, "r")) {
            PDDocument loadedDocument = Loader.loadPDF(randomAccessFile, password, keyStore, alias, streamCacheCreateFunction);

            // Assert
            assertNotNull(loadedDocument, "The loaded PDDocument should not be null.");

            // Clean up
            loadedDocument.close();
        }

        Files.delete(tempPdfFile);
    }

    /**
     * Tests loading an invalid PDF file.
     */
    @Test
    void testLoadPDF_InvalidFile_ThrowsIOException() {
        // Arrange
        File invalidPdfFile = new File("non_existent_file.pdf");
        String password = null;
        InputStream keyStore = null;
        String alias = null;

        // Create a stream cache function
        Function<Void, Object> streamCacheCreateFunction = (Void) -> new Object(); // Dummy function

        // Act & Assert
        assertThrows(IOException.class, () -> {
            try (RandomAccessFile randomAccessFile = new RandomAccessFile(invalidPdfFile, "r")) {
                Loader.loadPDF(randomAccessFile, password, keyStore, alias, streamCacheCreateFunction);
            }
        }, "Loading a non-existent file should throw an IOException.");
    }
}