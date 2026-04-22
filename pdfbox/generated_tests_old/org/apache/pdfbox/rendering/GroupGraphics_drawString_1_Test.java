package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawString_1_Test {

    private GroupGraphics groupGraphics;
    private BufferedImage mockImage;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Create a real BufferedImage to use with Graphics2D
        mockImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mockImage.createGraphics();
        mockAlphaG2D = mockImage.createGraphics();
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawString_CallsDrawStringOnBothGraphics() {
        // Arrange
        String testString = "Hello, World!";
        int xPosition = 100;
        int yPosition = 200;

        // Act
        groupGraphics.drawString(testString, xPosition, yPosition);

        // Assert
        verify(mockGroupG2D).drawString(testString, xPosition, yPosition);
        verify(mockAlphaG2D).drawString(testString, xPosition, yPosition);
    }
}