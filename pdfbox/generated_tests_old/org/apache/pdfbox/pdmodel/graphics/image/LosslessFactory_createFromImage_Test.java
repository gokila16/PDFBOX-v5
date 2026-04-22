package org.apache.pdfbox.pdmodel.graphics.image;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LosslessFactory_createFromImage_Test {

    @Test
    public void testCreateFromImage_withGrayImage() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        BufferedImage grayImage = new BufferedImage(100, 100, BufferedImage.TYPE_BYTE_GRAY);

        // Act
        PDImageXObject imageXObject = LosslessFactory.createFromImage(document, grayImage);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for a gray image.");
        document.close();
    }

    @Test
    public void testCreateFromImage_withRGBImage() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        BufferedImage rgbImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);

        // Act
        PDImageXObject imageXObject = LosslessFactory.createFromImage(document, rgbImage);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for an RGB image.");
        document.close();
    }

    @Test
    public void testCreateFromImage_withSmallRGBImage() throws IOException {
        // Arrange
        PDDocument document = new PDDocument();
        BufferedImage smallRgbImage = new BufferedImage(50, 50, BufferedImage.TYPE_INT_RGB);

        // Act
        PDImageXObject imageXObject = LosslessFactory.createFromImage(document, smallRgbImage);

        // Assert
        assertNotNull(imageXObject, "The PDImageXObject should not be null for a small RGB image.");
        document.close();
    }
}