package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.*;

class GroupGraphics_fillOval_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a BufferedImage to use with Graphics2D
        BufferedImage bufferedImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = bufferedImage.createGraphics();
        mockAlphaG2D = bufferedImage.createGraphics();
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testFillOval_CallsFillOvalOnBothGraphics() {
        // Arrange
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;

        // Act
        groupGraphics.fillOval(x, y, width, height);

        // Assert
        verify(mockGroupG2D, times(1)).fillOval(x, y, width, height);
        verify(mockAlphaG2D, times(1)).fillOval(x, y, width, height);
    }

    @Test
    void testFillOval_WithNegativeDimensions() {
        // Arrange
        int x = 10;
        int y = 20;
        int width = -30; // Negative width
        int height = -40; // Negative height

        // Act
        groupGraphics.fillOval(x, y, width, height);

        // Assert
        verify(mockGroupG2D, times(1)).fillOval(x, y, width, height);
        verify(mockAlphaG2D, times(1)).fillOval(x, y, width, height);
    }

    @Test
    void testFillOval_WithZeroDimensions() {
        // Arrange
        int x = 10;
        int y = 20;
        int width = 0; // Zero width
        int height = 0; // Zero height

        // Act
        groupGraphics.fillOval(x, y, width, height);

        // Assert
        verify(mockGroupG2D, times(1)).fillOval(x, y, width, height);
        verify(mockAlphaG2D, times(1)).fillOval(x, y, width, height);
    }
}