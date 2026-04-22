package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument; // Importing PDDocument
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject; // Importing PDImageXObject
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.mockito.Mockito;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class CCITTFactory_createFromImage_Test {

    @Test
    public void testCreateFromImage_ValidBlackAndWhiteImage() throws IOException {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        BufferedImage blackAndWhiteImage = new BufferedImage(2, 2, BufferedImage.TYPE_BYTE_BINARY);
        blackAndWhiteImage.setRGB(0, 0, 0xFFFFFFFF); // White pixel
        blackAndWhiteImage.setRGB(1, 0, 0xFF000000); // Black pixel
        blackAndWhiteImage.setRGB(0, 1, 0xFFFFFFFF); // White pixel
        blackAndWhiteImage.setRGB(1, 1, 0xFF000000); // Black pixel

        // Act
        PDImageXObject imageXObject = CCITTFactory.createFromImage(mockDocument, blackAndWhiteImage);

        // Assert
        Assertions.assertNotNull(imageXObject, "The image XObject should not be null.");
    }

    @Test
    public void testCreateFromImage_InvalidImageType() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        BufferedImage colorImage = new BufferedImage(2, 2, BufferedImage.TYPE_INT_RGB); // Not a b/w image

        // Act & Assert
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            CCITTFactory.createFromImage(mockDocument, colorImage);
        }, "Expected IllegalArgumentException for non-b/w image.");
    }

    @Test
    public void testCreateFromImage_EmptyImage() {
        // Arrange
        PDDocument mockDocument = Mockito.mock(PDDocument.class);
        BufferedImage emptyImage = new BufferedImage(1, 1, BufferedImage.TYPE_BYTE_BINARY); // Use a 1x1 image instead of 0x0

        // Act
        PDImageXObject imageXObject = null;
        try {
            imageXObject = CCITTFactory.createFromImage(mockDocument, emptyImage);
        } catch (IOException e) {
            Assertions.fail("IOException should not be thrown for a 1x1 empty image.");
        }

        // Assert
        Assertions.assertNotNull(imageXObject, "The image XObject should not be null for a 1x1 image.");
    }
}