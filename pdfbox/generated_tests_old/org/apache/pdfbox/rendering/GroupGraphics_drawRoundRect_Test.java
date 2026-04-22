package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawRoundRect_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to obtain a Graphics2D object
        BufferedImage mockImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mockImage.createGraphics();
        mockAlphaG2D = mockImage.createGraphics();
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawRoundRect_CallsGraphicsMethodsWithCorrectParameters() {
        // Given
        int x = 10;
        int y = 20;
        int width = 100;
        int height = 50;
        int arcWidth = 15;
        int arcHeight = 15;

        // When
        groupGraphics.drawRoundRect(x, y, width, height, arcWidth, arcHeight);

        // Then
        verify(mockGroupG2D).drawRoundRect(x, y, width, height, arcWidth, arcHeight);
        verify(mockAlphaG2D).drawRoundRect(x, y, width, height, arcWidth, arcHeight);
    }
}