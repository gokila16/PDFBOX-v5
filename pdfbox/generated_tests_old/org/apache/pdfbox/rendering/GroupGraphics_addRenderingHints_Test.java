package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;

import static org.mockito.Mockito.*;

class GroupGraphics_addRenderingHints_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage mockImage;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a mock BufferedImage
        mockImage = mock(BufferedImage.class);
        
        // Create a Graphics2D object from the mock BufferedImage
        mockGroupG2D = mock(Graphics2D.class);
        mockAlphaG2D = mock(Graphics2D.class);
        
        // Assuming GroupGraphics has a constructor that accepts BufferedImage
        groupGraphics = new GroupGraphics(mockImage, mockAlphaG2D);
        
        // Mock the Graphics2D obtained from the BufferedImage
        when(mockImage.createGraphics()).thenReturn(mockGroupG2D);
    }

    @Test
    void testAddRenderingHints_appliesHintsToBothGraphics() {
        // Arrange: Create a map of rendering hints
        Map<RenderingHints.Key, Object> renderingHints = new HashMap<>();
        renderingHints.put(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        renderingHints.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        // Act: Call the method under test
        groupGraphics.addRenderingHints(renderingHints);

        // Assert: Verify that the rendering hints were applied to both graphics objects
        verify(mockGroupG2D).addRenderingHints(renderingHints);
        verify(mockAlphaG2D).addRenderingHints(renderingHints);
    }
}