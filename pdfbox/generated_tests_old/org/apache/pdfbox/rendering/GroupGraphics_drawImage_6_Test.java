package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GroupGraphics_drawImage_6_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage testImage;
    private BufferedImageOp testOp;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage for the GroupGraphics constructor
        BufferedImage buffer = new BufferedImage(200, 200, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = buffer.createGraphics();
        
        // Initialize the GroupGraphics instance with the buffer and graphics
        groupGraphics = new GroupGraphics(buffer, g2d);
        
        // Initialize a test image
        testImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        Graphics2D imgG2D = testImage.createGraphics();
        imgG2D.setColor(Color.RED);
        imgG2D.fillRect(0, 0, 100, 100);
        imgG2D.dispose();

        // Create a simple BufferedImageOp (no-op for this test)
        testOp = null; // No operation for simplicity
    }

    @Test
    void testDrawImagePlacesImageAtCorrectCoordinates() {
        // Define the coordinates where the image will be drawn
        int xCoordinate = 50;
        int yCoordinate = 50;

        // Call the method under test
        groupGraphics.drawImage(testImage, testOp, xCoordinate, yCoordinate);

        // Check the pixel color at the expected coordinates
        Color pixelColor = new Color(((BufferedImage) groupGraphics.getBuffer()).getRGB(xCoordinate, yCoordinate));

        // Assert that the pixel color at the specified coordinates is the same as the test image color
        assertEquals(Color.RED.getRGB(), pixelColor.getRGB(), "The pixel color at the drawn coordinates should be red.");
    }
}