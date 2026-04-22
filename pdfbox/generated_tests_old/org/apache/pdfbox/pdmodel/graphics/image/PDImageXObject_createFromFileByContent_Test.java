package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDImageXObject_createFromFileByContent_Test {

    @Test
    void testCreateFromFileByContent_JPEG() throws IOException {
        // Arrange
        File jpegFile = new File("src/test/resources/test-image.jpg"); // Ensure this file exists for the test
        PDDocument document = new PDDocument();

        // Act
        PDImageXObject imageXObject = PDImageXObject.createFromFileByContent(jpegFile, document);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid JPEG file.");
        
        // Clean up
        document.close();
    }

    @Test
    void testCreateFromFileByContent_PNG() throws IOException {
        // Arrange
        File pngFile = new File("src/test/resources/test-image.png"); // Ensure this file exists for the test
        PDDocument document = new PDDocument();

        // Act
        PDImageXObject imageXObject = PDImageXObject.createFromFileByContent(pngFile, document);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid PNG file.");
        
        // Clean up
        document.close();
    }

    @Test
    void testCreateFromFileByContent_UnsupportedFileType() {
        // Arrange
        File unsupportedFile = new File("src/test/resources/test-image.txt"); // Ensure this file exists for the test
        PDDocument document = new PDDocument();

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            PDImageXObject.createFromFileByContent(unsupportedFile, document);
        });
        assertEquals("Image type not supported: test-image.txt", exception.getMessage());

        // Clean up
        document.close();
    }

    @Test
    void testCreateFromFileByContent_FileNotFound() {
        // Arrange
        File nonExistentFile = new File("src/test/resources/non-existent-image.jpg");
        PDDocument document = new PDDocument();

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            PDImageXObject.createFromFileByContent(nonExistentFile, document);
        });
        assertTrue(exception.getMessage().contains("Could not determine file type: non-existent-image.jpg"));

        // Clean up
        document.close();
    }
}