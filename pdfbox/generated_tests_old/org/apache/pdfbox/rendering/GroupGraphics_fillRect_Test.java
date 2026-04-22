package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class GroupGraphics_fillRect_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to use with Graphics2D
        BufferedImage mockImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mock(Graphics2D.class);
        mockAlphaG2D = mock(Graphics2D.class);
        
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testFillRect_CallsFillRectOnBothGraphics() {
        // Arrange
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;

        // Act
        groupGraphics.fillRect(x, y, width, height);

        // Assert
        verify(mockGroupG2D).fillRect(x, y, width, height);
        verify(mockAlphaG2D).fillRect(x, y, width, height);
    }
}