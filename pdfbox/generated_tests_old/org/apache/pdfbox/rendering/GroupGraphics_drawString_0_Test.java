package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;

import static org.mockito.Mockito.*;

class GroupGraphics_drawString_0_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private BufferedImage mockImage;

    @BeforeEach
    void setUp() {
        // Create a mock BufferedImage
        mockImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        mockGroupG2D = mockImage.createGraphics();
        groupGraphics = new GroupGraphics(mockGroupG2D, mockGroupG2D); // Assuming GroupGraphics takes two Graphics2D objects
    }

    @Test
    void testDrawString_CallsDrawStringOnBothGraphics() {
        // Arrange
        String text = "Hello, World!";
        AttributedString attributedString = new AttributedString(text);
        AttributedCharacterIterator iterator = attributedString.getIterator();
        int xPosition = 100;
        int yPosition = 200;

        // Act
        groupGraphics.drawString(iterator, xPosition, yPosition);

        // Assert
        verify(mockGroupG2D, times(1)).drawString(iterator, xPosition, yPosition);
    }
}