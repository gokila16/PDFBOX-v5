package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class GroupGraphics_dispose_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage mockImage;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a mock BufferedImage
        mockImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mockImage.createGraphics(); // Get Graphics2D from BufferedImage
        mockAlphaG2D = Mockito.mock(Graphics2D.class);
        
        // Initialize GroupGraphics with mocked Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDispose() {
        // Call the dispose method
        groupGraphics.dispose();

        // Verify that dispose was called on both Graphics2D objects
        verify(mockGroupG2D).dispose();
        verify(mockAlphaG2D).dispose();
    }
}