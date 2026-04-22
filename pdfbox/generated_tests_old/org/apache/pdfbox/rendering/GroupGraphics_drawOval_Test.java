package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class GroupGraphics_drawOval_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to get a Graphics2D object
        BufferedImage mockImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mock(Graphics2D.class); // Mocking Graphics2D directly
        mockAlphaG2D = mock(Graphics2D.class); // Mocking Graphics2D directly
        
        // Assuming GroupGraphics constructor takes two Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawOval_CallsDrawOvalOnBothGraphics() {
        // Given
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;

        // When
        groupGraphics.drawOval(x, y, width, height);

        // Then
        verify(mockGroupG2D).drawOval(x, y, width, height);
        verify(mockAlphaG2D).drawOval(x, y, width, height);
    }
}