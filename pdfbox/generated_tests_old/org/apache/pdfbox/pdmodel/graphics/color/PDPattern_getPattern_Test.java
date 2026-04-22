package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDPattern_getPattern_Test {

    private PDResources resources;
    private PDColor color;
    private PDPatternHandler patternHandler;

    @BeforeEach
    void setUp() {
        resources = Mockito.mock(PDResources.class);
        patternHandler = new PDPatternHandler(resources);
        // Assuming PDColor has a constructor that takes a COSName and a PDColorSpace
        color = new PDColor(new float[]{0.0f, 0.0f, 0.0f}, PDDeviceRGB.INSTANCE); // Example color
    }

    @Test
    void testGetPattern_Success() throws IOException {
        // Arrange
        PDAbstractPattern expectedPattern = Mockito.mock(PDAbstractPattern.class);
        Mockito.when(resources.getPattern(color.getPatternName())).thenReturn(expectedPattern);

        // Act
        PDAbstractPattern actualPattern = patternHandler.getPattern(color);

        // Assert
        assertEquals(expectedPattern, actualPattern, "The retrieved pattern should match the expected pattern.");
    }

    @Test
    void testGetPattern_PatternNotFound() {
        // Arrange
        Mockito.when(resources.getPattern(color.getPatternName())).thenReturn(null);

        // Act & Assert
        IOException exception = assertThrows(IOException.class, () -> {
            patternHandler.getPattern(color);
        });

        assertEquals("pattern " + color.getPatternName() + " was not found", exception.getMessage(), "The exception message should indicate the pattern was not found.");
    }
}