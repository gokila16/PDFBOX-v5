package org.apache.pdfbox.pdmodel.graphics.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PDExtendedGraphicsState_getRenderingIntent_Test {

    private PDExtendedGraphicsState extendedGraphicsState;

    @BeforeEach
    public void setUp() {
        extendedGraphicsState = new PDExtendedGraphicsState();
    }

    @Test
    public void testGetRenderingIntent_ReturnsCorrectRenderingIntent() {
        // Arrange
        RenderingIntent expectedRenderingIntent = RenderingIntent.fromString("AbsoluteColorimetric");
        extendedGraphicsState.setRenderingIntent(expectedRenderingIntent);

        // Act
        RenderingIntent actualRenderingIntent = extendedGraphicsState.getRenderingIntent();

        // Assert
        assertEquals(expectedRenderingIntent, actualRenderingIntent);
    }

    @Test
    public void testGetRenderingIntent_ReturnsNullWhenNoRenderingIntent() {
        // Act
        RenderingIntent actualRenderingIntent = extendedGraphicsState.getRenderingIntent();

        // Assert
        assertNull(actualRenderingIntent);
    }
}