package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_copyArea_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to obtain a Graphics2D object
        BufferedImage mockImage1 = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        BufferedImage mockImage2 = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        
        mockGroupG2D = Mockito.mock(Graphics2D.class);
        mockAlphaG2D = Mockito.mock(Graphics2D.class);
        
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testCopyArea_CallsCopyAreaOnBothGraphics() {
        // Arrange
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;
        int dx = 5;
        int dy = 5;

        // Act
        groupGraphics.copyArea(x, y, width, height, dx, dy);

        // Assert
        verify(mockGroupG2D).copyArea(x, y, width, height, dx, dy);
        verify(mockAlphaG2D).copyArea(x, y, width, height, dx, dy);
    }
}