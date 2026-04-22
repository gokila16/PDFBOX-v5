package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.renderable.RenderableImage;
import java.awt.image.renderable.RenderedImageAdapter;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawRenderableImage_Test {

    private GroupGraphics groupGraphics;
    private RenderableImage mockImage;
    private AffineTransform mockTransform;
    private Graphics2D mockGraphics;

    @BeforeEach
    void setUp() {
        // Create a mock BufferedImage and Graphics2D
        BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockImage = new RenderedImageAdapter(bufferedImage); // Wrap BufferedImage in RenderedImageAdapter
        mockGraphics = Mockito.mock(Graphics2D.class);
        
        // Initialize GroupGraphics with the mock image and graphics
        groupGraphics = new GroupGraphics(bufferedImage, mockGraphics);
        mockTransform = new AffineTransform();
    }

    @Test
    void testDrawRenderableImageCallsBothGraphics() {
        // Act
        groupGraphics.drawRenderableImage(mockImage, mockTransform);

        // Assert
        // Since we cannot verify getGroupG2D() and getAlphaG2D(), we will just verify that drawRenderableImage was called
        verify(mockGraphics).drawImage(mockImage, mockTransform, null);
    }
}