package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.*;

class GroupGraphics_fillArc_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage mockImage;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create an actual BufferedImage to get a Graphics2D object
        mockImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mock(Graphics2D.class);
        mockAlphaG2D = mock(Graphics2D.class);
        
        // Assuming GroupGraphics constructor takes Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testFillArc_CallsFillArcOnBothGraphics() {
        // Arrange
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;
        int startAngle = 50;
        int arcAngle = 60;

        // Act
        groupGraphics.fillArc(x, y, width, height, startAngle, arcAngle);

        // Assert
        verify(mockGroupG2D).fillArc(x, y, width, height, startAngle, arcAngle);
        verify(mockAlphaG2D).fillArc(x, y, width, height, startAngle, arcAngle);
    }
}