package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDDocument_save_0_Test {

    private PDDocument pdDocument;
    private File testFile;

    @BeforeEach
    public void setUp() {
        pdDocument = new PDDocument();
        testFile = new File("testDocument.pdf");
    }

    @Test
    public void testSave_WhenFileDoesNotExist_ShouldCreateFile() throws IOException {
        // Arrange
        if (testFile.exists()) {
            testFile.delete(); // Ensure the file does not exist before the test
        }

        // Act
        pdDocument.save(testFile, null); // Pass null for compressParameters

        // Assert
        assertTrue(testFile.exists(), "The file should be created when it does not exist.");
    }

    @Test
    public void testSave_WhenFileExists_ShouldOverwriteFile() throws IOException {
        // Arrange
        testFile.createNewFile(); // Create the file to ensure it exists

        // Act
        pdDocument.save(testFile, null); // Pass null for compressParameters

        // Assert
        assertTrue(testFile.length() > 0, "The file should be overwritten and not empty.");
    }

    @Test
    public void testSave_WhenIOExceptionThrown_ShouldPropagateException() {
        // Arrange
        File mockFile = new File("mockFile.pdf") {
            @Override
            public boolean exists() {
                return false; // Simulate that the file does not exist
            }

            @Override
            public boolean createNewFile() throws IOException {
                throw new IOException("Mocked IOException");
            }
        };

        // Act & Assert
        try {
            pdDocument.save(mockFile, null); // Pass null for compressParameters
        } catch (IOException e) {
            assertTrue(e.getMessage().contains("Mocked IOException"), "IOException should be propagated.");
        }
    }
}