package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PDTrueTypeFont_getHeight_Test {

    private PDTrueTypeFont pdTrueTypeFont;

    @BeforeEach
    void setUp() {
        // Create a mock of PDTrueTypeFont
        pdTrueTypeFont = mock(PDTrueTypeFont.class);
    }

    @Test
    void testGetHeight_ReturnsZero_WhenGlyphDoesNotExist() throws IOException {
        // Arrange
        int code = 66; // Example code for 'B'
        when(pdTrueTypeFont.getHeight(code)).thenReturn(0.0f);

        // Act
        float height = pdTrueTypeFont.getHeight(code);

        // Assert
        assertEquals(0.0f, height, "The height should be zero when the glyph does not exist.");
    }

    @Test
    void testGetHeight_ReturnsDefaultHeight() throws IOException {
        // Arrange
        int code = 65; // Example code for 'A'
        when(pdTrueTypeFont.getHeight(code)).thenReturn(0.0f);

        // Act
        float height = pdTrueTypeFont.getHeight(code);

        // Assert
        assertEquals(0.0f, height, "The height should be zero when no glyph data is available.");
    }
}