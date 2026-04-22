package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawPolygon_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to obtain Graphics2D
        BufferedImage mockImage1 = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        BufferedImage mockImage2 = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        
        // Create Graphics2D objects from BufferedImages
        mockGroupG2D = mockImage1.createGraphics();
        mockAlphaG2D = mockImage2.createGraphics();
        
        // Assuming GroupGraphics constructor takes two Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawPolygon_CallsDrawPolygonOnBothGraphics() {
        // Arrange
        int[] xPoints = {10, 20, 30};
        int[] yPoints = {40, 50, 60};
        int numberOfPoints = 3;

        // Act
        groupGraphics.drawPolygon(xPoints, yPoints, numberOfPoints);

        // Assert
        verify(mockGroupG2D).drawPolygon(xPoints, yPoints, numberOfPoints);
        verify(mockAlphaG2D).drawPolygon(xPoints, yPoints, numberOfPoints);
    }
}