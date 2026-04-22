package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_fillRoundRect_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to obtain a Graphics2D object
        BufferedImage mockImage = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mockImage.createGraphics();
        
        // Create another BufferedImage for the alpha graphics
        BufferedImage mockAlphaImage = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        mockAlphaG2D = mockAlphaImage.createGraphics();
        
        // Initialize GroupGraphics with the mocked Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testFillRoundRect_CallsFillRoundRectOnGraphics() {
        // Given
        int x = 10;
        int y = 20;
        int width = 100;
        int height = 50;
        int arcWidth = 15;
        int arcHeight = 15;

        // When
        groupGraphics.fillRoundRect(x, y, width, height, arcWidth, arcHeight);

        // Then
        // Verify that fillRoundRect was called on both Graphics2D mocks
        verify(mockGroupG2D).fillRoundRect(x, y, width, height, arcWidth, arcHeight);
        verify(mockAlphaG2D).fillRoundRect(x, y, width, height, arcWidth, arcHeight);
    }
}