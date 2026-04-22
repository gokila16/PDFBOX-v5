package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_draw_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage bufferedImage;
    private Graphics2D groupGraphics2D;
    private Graphics2D alphaGraphics2D;
    private Shape testShape;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to use with GroupGraphics
        bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        groupGraphics2D = bufferedImage.createGraphics();
        alphaGraphics2D = Mockito.mock(Graphics2D.class);
        
        // Create an instance of GroupGraphics with a BufferedImage and mocked Graphics2D
        groupGraphics = new GroupGraphics(bufferedImage, alphaGraphics2D);
        
        // Create a test Shape
        testShape = Mockito.mock(Shape.class);
    }

    @Test
    void testDrawCallsDrawOnBothGraphics() {
        // Act
        groupGraphics.draw(testShape);

        // Assert
        verify(groupGraphics2D).draw(testShape);
        verify(alphaGraphics2D).draw(testShape);
    }
}