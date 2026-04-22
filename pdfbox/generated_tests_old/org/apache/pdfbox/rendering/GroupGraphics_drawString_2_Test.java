package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Graphics2D;
import java.awt.font.AttributedCharacterIterator;
import java.awt.font.AttributedString;

import static org.mockito.Mockito.*;

class GroupGraphics_drawString_2_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        mockGroupG2D = mock(Graphics2D.class);
        mockAlphaG2D = mock(Graphics2D.class);
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawString_drawsStringAtSpecifiedCoordinates() {
        // Arrange
        String testString = "Hello, World!";
        AttributedString attributedString = new AttributedString(testString);
        AttributedCharacterIterator iterator = attributedString.getIterator();
        float xCoordinate = 100.0f;
        float yCoordinate = 200.0f;

        // Act
        groupGraphics.drawString(iterator, xCoordinate, yCoordinate);

        // Assert
        verify(mockGroupG2D).drawString(iterator, xCoordinate, yCoordinate);
        verify(mockAlphaG2D).drawString(iterator, xCoordinate, yCoordinate);
    }
}