package org.apache.pdfbox.pdmodel.font;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

public class PDFont_getSpaceWidth_Test {

    @Mock
    private PDFont mockFont;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetSpaceWidth_WhenFontWidthOfSpaceIsNegativeOne_ShouldReturnCalculatedWidth() throws IOException {
        // Arrange
        when(mockFont.getWidth(32)).thenReturn(250f); // Mocking the width of space character
        when(mockFont.getStringWidth(" ")).thenReturn(200f); // Mocking string width for space
        when(mockFont.getAverageFontWidth()).thenReturn(300f); // Mocking average font width
        when(mockFont.getWidthFromFont(32)).thenReturn(0f); // Simulating that width from font is not available

        // Act
        float spaceWidth = mockFont.getSpaceWidth();

        // Assert
        assertEquals(200f, spaceWidth, "The space width should be calculated from the string width.");
    }

    @Test
    public void testGetSpaceWidth_WhenSpaceMappingIsValid_ShouldReturnMappedWidth() throws IOException {
        // Arrange
        when(mockFont.getWidth(32)).thenReturn(0f); // Simulating that width from font is not available
        when(mockFont.getStringWidth(" ")).thenThrow(new IOException("Space not available")); // Simulating IOException
        when(mockFont.getWidthFromFont(32)).thenReturn(0f); // Simulating that width from font is not available
        when(mockFont.getAverageFontWidth()).thenReturn(300f); // Mocking average font width

        // Act
        float spaceWidth = mockFont.getSpaceWidth();

        // Assert
        assertEquals(300f, spaceWidth, "The space width should default to the average font width when all calculations fail.");
    }

    @Test
    public void testGetSpaceWidth_WhenAllFallbacksFail_ShouldReturnDefaultWidth() throws IOException {
        // Arrange
        when(mockFont.getWidth(32)).thenReturn(0f); // Simulating that width from font is not available
        when(mockFont.getStringWidth(" ")).thenThrow(new IOException("Space not available")); // Simulating IOException
        when(mockFont.getWidthFromFont(32)).thenReturn(0f); // Simulating that width from font is not available
        when(mockFont.getAverageFontWidth()).thenReturn(0f); // Mocking average font width

        // Act
        float spaceWidth = mockFont.getSpaceWidth();

        // Assert
        assertEquals(250f, spaceWidth, "The space width should default to 250 when all calculations fail.");
    }
}