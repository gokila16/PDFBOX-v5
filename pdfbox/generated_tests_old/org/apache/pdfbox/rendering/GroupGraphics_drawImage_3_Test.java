package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.awt.Graphics2D;

class GroupGraphics_drawImage_3_Test {

    @Test
    void testDrawImageSuccessfullyDrawsImage() {
        // Arrange
        BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        GroupGraphics groupGraphics = new GroupGraphics(bufferedImage, graphics2D);
        Image testImage = new BufferedImage(50, 50, BufferedImage.TYPE_INT_ARGB);
        int xPosition = 10;
        int yPosition = 20;
        int imageWidth = 50;
        int imageHeight = 50;
        ImageObserver observer = null; // No observer needed for this test

        // Act
        boolean result = groupGraphics.drawImage(testImage, xPosition, yPosition, imageWidth, imageHeight, observer);

        // Assert
        assertTrue(result, "The drawImage method should return true when the image is drawn successfully.");
    }

    @Test
    void testDrawImageWithNullImage() {
        // Arrange
        BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = bufferedImage.createGraphics();
        GroupGraphics groupGraphics = new GroupGraphics(bufferedImage, graphics2D);
        Image nullImage = null;
        int xPosition = 10;
        int yPosition = 20;
        int imageWidth = 50;
        int imageHeight = 50;
        ImageObserver observer = null; // No observer needed for this test

        // Act
        boolean result = groupGraphics.drawImage(nullImage, xPosition, yPosition, imageWidth, imageHeight, observer);

        // Assert
        assertFalse(result, "The drawImage method should return false when the image is null.");
    }
}