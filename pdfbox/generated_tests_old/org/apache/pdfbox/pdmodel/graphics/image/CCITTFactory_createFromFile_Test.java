package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CCITTFactory_createFromFile_Test {

    @Test
    public void testCreateFromFile_ValidTIFFFile_ReturnsPDImageXObject() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        File validTiffFile = new File("path/to/your/valid/tiff/file.tiff"); // Replace with a valid TIFF file path
        int imageNumber = 0;

        // Act
        PDImageXObject imageXObject = CCITTFactory.createFromFile(document, validTiffFile, imageNumber);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid TIFF file.");
        
        // Clean up
        document.close();
    }

    @Test
    public void testCreateFromFile_InvalidFile_ThrowsIOException() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        File invalidFile = new File("path/to/your/invalid/file.txt"); // Replace with an invalid file path
        int imageNumber = 0;

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            CCITTFactory.createFromFile(document, invalidFile, imageNumber);
        }, "An IOException should be thrown for an invalid file.");

        // Clean up
        document.close();
    }

    @Test
    public void testCreateFromFile_NonTIFFFile_ThrowsIOException() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        File nonTiffFile = new File("path/to/your/non/tiff/file.jpg"); // Replace with a non-TIFF file path
        int imageNumber = 0;

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            CCITTFactory.createFromFile(document, nonTiffFile, imageNumber);
        }, "An IOException should be thrown for a non-TIFF file.");

        // Clean up
        document.close();
    }
}