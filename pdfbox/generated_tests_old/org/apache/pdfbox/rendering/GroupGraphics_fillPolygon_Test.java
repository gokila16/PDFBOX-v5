package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_fillPolygon_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D groupG2D;
    private Graphics2D alphaG2D;
    private BufferedImage bufferedImage;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to pass to GroupGraphics
        bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        groupG2D = bufferedImage.createGraphics();
        alphaG2D = Mockito.mock(Graphics2D.class);
        groupGraphics = new GroupGraphics(groupG2D, alphaG2D);
    }

    @Test
    void testFillPolygon_CallsFillPolygonOnBothGraphics() {
        // Arrange
        int[] xPoints = {10, 20, 30};
        int[] yPoints = {10, 20, 10};
        int numberOfPoints = 3;

        // Act
        groupGraphics.fillPolygon(xPoints, yPoints, numberOfPoints);

        // Assert
        verify(groupG2D).fillPolygon(xPoints, yPoints, numberOfPoints);
        verify(alphaG2D).fillPolygon(xPoints, yPoints, numberOfPoints);
    }
}