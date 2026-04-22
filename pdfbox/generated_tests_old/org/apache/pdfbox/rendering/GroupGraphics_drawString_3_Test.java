package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;

import static org.mockito.Mockito.verify;

class GroupGraphics_drawString_3_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        mockGroupG2D = Mockito.mock(Graphics2D.class);
        mockAlphaG2D = Mockito.mock(Graphics2D.class);
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testDrawString_ShouldDrawStringAtSpecifiedCoordinates() {
        // Arrange
        String testString = "Hello, PDFBox!";
        float xCoordinate = 100.0f;
        float yCoordinate = 200.0f;

        // Act
        groupGraphics.drawString(testString, xCoordinate, yCoordinate);

        // Assert
        verify(mockGroupG2D).drawString(testString, xCoordinate, yCoordinate);
        verify(mockAlphaG2D).drawString(testString, xCoordinate, yCoordinate);
    }
}