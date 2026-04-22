package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawArc_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage mockGroupImage;
    private BufferedImage mockAlphaImage;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to obtain a Graphics2D object
        mockGroupImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D mockGroupG2D = mockGroupImage.createGraphics();
        
        // Create another BufferedImage for the second Graphics2D
        mockAlphaImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D mockAlphaG2D = mockAlphaImage.createGraphics();
        
        // Initialize GroupGraphics with the BufferedImage objects
        groupGraphics = new GroupGraphics(mockGroupImage, mockAlphaImage);
    }

    @Test
    void testDrawArc_CallsDrawArcOnBothGraphics() {
        // Given
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;
        int startAngle = 50;
        int arcAngle = 60;

        // When
        groupGraphics.drawArc(x, y, width, height, startAngle, arcAngle);

        // Then
        verify(mockGroupImage.createGraphics()).drawArc(x, y, width, height, startAngle, arcAngle);
        verify(mockAlphaImage.createGraphics()).drawArc(x, y, width, height, startAngle, arcAngle);
    }
}