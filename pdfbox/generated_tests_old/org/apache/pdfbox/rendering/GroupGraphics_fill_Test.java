package org.apache.pdfbox.rendering;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.Graphics2D;
import java.awt.Shape;

import static org.mockito.Mockito.verify;

class GroupGraphics_fill_Test {

    private GroupGraphics groupGraphics;
    private Graphics2D mockGroupG2D;
    private Graphics2D mockAlphaG2D;

    @BeforeEach
    void setUp() {
        // Mocking Graphics2D objects
        mockGroupG2D = Mockito.mock(Graphics2D.class);
        mockAlphaG2D = Mockito.mock(Graphics2D.class);
        
        // Assuming GroupGraphics constructor takes two Graphics2D objects
        groupGraphics = new GroupGraphics(mockGroupG2D, mockAlphaG2D);
    }

    @Test
    void testFillCallsFillOnBothGraphics() {
        // Arrange
        Shape testShape = Mockito.mock(Shape.class);

        // Act
        groupGraphics.fill(testShape);

        // Assert
        verify(mockGroupG2D).fill(testShape);
        verify(mockAlphaG2D).fill(testShape);
    }
}