package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawPolyline_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to get a Graphics2D object
        BufferedImage mockImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mockImage.createGraphics();
        
        // Create another BufferedImage for the second Graphics2D object
        BufferedImage mockAlphaImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockAlphaG2D = mockAlphaImage.createGraphics();
        
        // Assuming GroupGraphics takes two Graphics2D objects in its constructor
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawPolyline_CallsDrawPolylineOnBothGraphics() {
        // Arrange
        int[] xPoints = {10, 20, 30};
        int[] yPoints = {40, 50, 60};
        int numberOfPoints = 3;

        // Act
        groupGraphics.drawPolyline(xPoints, yPoints, numberOfPoints);

        // Assert
        verify(mockGroupG2D).drawPolyline(xPoints, yPoints, numberOfPoints);
        verify(mockAlphaG2D).drawPolyline(xPoints, yPoints, numberOfPoints);
    }
}