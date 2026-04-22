package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class PDImageXObject_createFromByteArray_Test {

    @Test
    void testCreateFromByteArray_withValidJPEG() {
        // Arrange
        PDDocument document = new PDDocument();
        byte[] jpegImageBytes;
        String imageName = "sample.jpg";
        
        try {
            jpegImageBytes = createSampleJPEGImage(); // Method to create a sample JPEG byte array
        } catch (IOException e) {
            fail("Failed to create sample JPEG image: " + e.getMessage());
            return; // Exit the test if the image creation fails
        }

        // Act
        PDImageXObject imageXObject = PDImageXObject.createFromByteArray(document, jpegImageBytes, imageName);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid JPEG image.");
        assertTrue(imageXObject.getWidth() > 0, "The image width should be greater than 0.");
        assertTrue(imageXObject.getHeight() > 0, "The image height should be greater than 0.");
        
        // Clean up
        document.close();
    }

    @Test
    void testCreateFromByteArray_withValidPNG() {
        // Arrange
        PDDocument document = new PDDocument();
        byte[] pngImageBytes;
        String imageName = "sample.png";
        
        try {
            pngImageBytes = createSamplePNGImage(); // Method to create a sample PNG byte array
        } catch (IOException e) {
            fail("Failed to create sample PNG image: " + e.getMessage());
            return; // Exit the test if the image creation fails
        }

        // Act
        PDImageXObject imageXObject = PDImageXObject.createFromByteArray(document, pngImageBytes, imageName);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for a valid PNG image.");
        assertTrue(imageXObject.getWidth() > 0, "The image width should be greater than 0.");
        assertTrue(imageXObject.getHeight() > 0, "The image height should be greater than 0.");
        
        // Clean up
        document.close();
    }

    @Test
    void testCreateFromByteArray_withUnsupportedImageType() {
        // Arrange
        PDDocument document = new PDDocument();
        byte[] unsupportedImageBytes = new byte[]{0, 1, 2, 3}; // Invalid image data
        String imageName = "unsupported.img";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            PDImageXObject.createFromByteArray(document, unsupportedImageBytes, imageName);
        });
        assertEquals("Image type null not supported: unsupported.img", exception.getMessage());

        // Clean up
        document.close();
    }

    // Helper methods to create sample image byte arrays
    private byte[] createSampleJPEGImage() throws IOException {
        // Create a simple JPEG image and return its byte array
        BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        javax.imageio.ImageIO.write(bufferedImage, "jpg", baos);
        return baos.toByteArray();
    }

    private byte[] createSamplePNGImage() throws IOException {
        // Create a simple PNG image and return its byte array
        BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        javax.imageio.ImageIO.write(bufferedImage, "png", baos);
        return baos.toByteArray();
    }
}