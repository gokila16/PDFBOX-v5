package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FDFDocument_save_0_Test {

    private FDFDocument fdfDocument; // Assuming FDFDocument is the class containing the save method
    private File tempFile;

    @BeforeEach
    public void setUp() {
        fdfDocument = new FDFDocument(); // Initialize the FDFDocument instance
        tempFile = new File("testOutput.fdf"); // Temporary file for testing
    }

    @AfterEach
    public void tearDown() {
        if (tempFile.exists()) {
            tempFile.delete(); // Clean up the file after the test
        }
    }

    @Test
    public void testSave_createsFileSuccessfully() throws IOException {
        // Act
        fdfDocument.save(tempFile);

        // Assert
        assertTrue(tempFile.exists(), "The file should be created after saving the document.");
    }
}