package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;

import static org.mockito.Mockito.verify;

class GroupGraphics_clearRect_Test {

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
    void testClearRect_CallsClearRectOnBothGraphics() {
        // Arrange
        int x = 10;
        int y = 20;
        int width = 30;
        int height = 40;

        // Act
        groupGraphics.clearRect(x, y, width, height);

        // Assert
        verify(mockGroupG2D).clearRect(x, y, width, height);
        verify(mockAlphaG2D).clearRect(x, y, width, height);
    }
}