package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawLine_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to get a Graphics2D object
        BufferedImage mockImage1 = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        BufferedImage mockImage2 = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        
        mockGroupG2D = mockImage1.createGraphics();
        mockAlphaG2D = mockImage2.createGraphics();
        
        // Assuming GroupGraphics takes two Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawLine_CallsDrawLineOnBothGraphics() {
        // Arrange
        int startX = 10;
        int startY = 20;
        int endX = 30;
        int endY = 40;

        // Act
        groupGraphics.drawLine(startX, startY, endX, endY);

        // Assert
        verify(mockGroupG2D).drawLine(startX, startY, endX, endY);
        verify(mockAlphaG2D).drawLine(startX, startY, endX, endY);
    }
}