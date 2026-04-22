package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.geom.AffineTransform;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GroupGraphics_rotate_0_Test {

    private GroupGraphics groupGraphics;
    private double rotationAngle;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage and a Graphics2D object for the GroupGraphics constructor
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = image.createGraphics();

        // Initialize the GroupGraphics object with the BufferedImage and Graphics2D
        groupGraphics = new GroupGraphics(image, graphics2D);
        rotationAngle = Math.toRadians(45); // Rotate by 45 degrees
    }

    @Test
    void testRotate() {
        // Capture the initial transformation
        AffineTransform initialTransform = groupGraphics.getTransform();

        // Perform the rotation
        groupGraphics.rotate(rotationAngle);

        // Capture the new transformation after rotation
        AffineTransform newTransform = groupGraphics.getTransform();

        // Calculate the expected transformation after rotation
        AffineTransform expectedTransform = new AffineTransform();
        expectedTransform.rotate(rotationAngle);

        // Assert that the new transformation is equal to the expected transformation
        assertEquals(expectedTransform, newTransform, "The rotation transformation should match the expected transformation.");
    }
}