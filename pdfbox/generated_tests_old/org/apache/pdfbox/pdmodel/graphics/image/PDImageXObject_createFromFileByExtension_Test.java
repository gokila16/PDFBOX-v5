package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDImageXObject_createFromFileByExtension_Test {

    private static final String BASE_PATH = "src/test/resources/";

    @Test
    void testCreateFromFileByExtension_JPEG() {
        // Arrange
        File jpegFile = new File(BASE_PATH + "testImage.jpg");
        assertTrue(jpegFile.exists(), "JPEG file does not exist: " + jpegFile.getAbsolutePath());
        PDDocument document = new PDDocument();

        try {
            // Act
            PDImageXObject imageXObject = PDImageXObject.createFromFileByExtension(jpegFile, document);

            // Assert
            assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid JPEG file.");
        } catch (IOException e) {
            fail("IOException should not have been thrown for a valid JPEG file: " + e.getMessage());
        } finally {
            try {
                document.close();
            } catch (IOException e) {
                fail("Failed to close the document: " + e.getMessage());
            }
        }
    }

    @Test
    void testCreateFromFileByExtension_PNG() {
        // Arrange
        File pngFile = new File(BASE_PATH + "testImage.png");
        assertTrue(pngFile.exists(), "PNG file does not exist: " + pngFile.getAbsolutePath());
        PDDocument document = new PDDocument();

        try {
            // Act
            PDImageXObject imageXObject = PDImageXObject.createFromFileByExtension(pngFile, document);

            // Assert
            assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid PNG file.");
        } catch (IOException e) {
            fail("IOException should not have been thrown for a valid PNG file: " + e.getMessage());
        } finally {
            try {
                document.close();
            } catch (IOException e) {
                fail("Failed to close the document: " + e.getMessage());
            }
        }
    }

    @Test
    void testCreateFromFileByExtension_TIFF() {
        // Arrange
        File tiffFile = new File(BASE_PATH + "testImage.tiff");
        assertTrue(tiffFile.exists(), "TIFF file does not exist: " + tiffFile.getAbsolutePath());
        PDDocument document = new PDDocument();

        try {
            // Act
            PDImageXObject imageXObject = PDImageXObject.createFromFileByExtension(tiffFile, document);

            // Assert
            assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid TIFF file.");
        } catch (IOException e) {
            fail("IOException should not have been thrown for a valid TIFF file: " + e.getMessage());
        } finally {
            try {
                document.close();
            } catch (IOException e) {
                fail("Failed to close the document: " + e.getMessage());
            }
        }
    }

    @Test
    void testCreateFromFileByExtension_UnsupportedFormat() {
        // Arrange
        File unsupportedFile = new File(BASE_PATH + "testImage.txt");
        PDDocument document = new PDDocument();

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            PDImageXObject.createFromFileByExtension(unsupportedFile, document);
        });
        assertEquals("Image type not supported: testImage.txt", exception.getMessage());

        try {
            document.close();
        } catch (IOException e) {
            fail("Failed to close the document: " + e.getMessage());
        }
    }
}