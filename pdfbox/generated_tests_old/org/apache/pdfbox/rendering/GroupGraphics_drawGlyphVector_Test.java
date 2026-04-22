package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.font.GlyphVector;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

class GroupGraphics_drawGlyphVector_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage mockImage;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;
    private GlyphVector mockGlyphVector;

    @BeforeEach
    void setUp() {
        // Create a real BufferedImage to pass to GroupGraphics
        mockImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mockImage.createGraphics(); // Create Graphics2D from BufferedImage
        mockAlphaG2D = Mockito.mock(Graphics2D.class);
        mockGlyphVector = Mockito.mock(GlyphVector.class);
        
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawGlyphVector_CallsDrawMethodsWithCorrectParameters() {
        float xPosition = 100.0f;
        float yPosition = 200.0f;

        // Act
        groupGraphics.drawGlyphVector(mockGlyphVector, xPosition, yPosition);

        // Assert
        verify(mockGroupG2D, times(1)).drawGlyphVector(mockGlyphVector, xPosition, yPosition);
        verify(mockAlphaG2D, times(1)).drawGlyphVector(mockGlyphVector, xPosition, yPosition);
    }
}