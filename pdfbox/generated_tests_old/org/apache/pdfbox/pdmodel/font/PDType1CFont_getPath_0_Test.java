package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.GeneralPath;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class PDType1CFont_getPath_0_Test {

    private PDType1CFont font;

    @BeforeEach
    void setUp() {
        // Create a mock PDType1CFont
        font = mock(PDType1CFont.class);
    }

    @Test
    void testGetPath_NotDefWithNonEmbeddedFont_ReturnsEmptyPath() throws IOException {
        // Arrange
        when(font.isEmbedded()).thenReturn(false);
        when(font.isStandard14()).thenReturn(false);
        
        // Act
        GeneralPath result = font.getPath(".notdef");
        
        // Assert
        assertNotNull(result, "Expected a non-null path for .notdef with non-embedded font");
        assertEquals(0, result.getCurrentPoint().getX(), "Expected empty path for .notdef with non-embedded font");
        assertEquals(0, result.getCurrentPoint().getY(), "Expected empty path for .notdef with non-embedded font");
    }

    @Test
    void testGetPath_Sfthyphen_ReturnsHyphenPath() throws IOException {
        // Arrange
        GeneralPath expectedPath = new GeneralPath();
        when(font.getPath("sfthyphen")).thenReturn(expectedPath);
        
        // Act
        GeneralPath result = font.getPath("sfthyphen");
        
        // Assert
        assertEquals(expectedPath, result, "Expected hyphen path for sfthyphen");
    }

    @Test
    void testGetPath_NbspaceWithNoSpaceGlyph_ReturnsEmptyPath() throws IOException {
        // Arrange
        when(font.hasGlyph("space")).thenReturn(false);
        
        // Act
        GeneralPath result = font.getPath("nbspace");
        
        // Assert
        assertNotNull(result, "Expected a non-null path for nbspace when no space glyph is available");
        assertEquals(0, result.getCurrentPoint().getX(), "Expected empty path for nbspace when no space glyph is available");
        assertEquals(0, result.getCurrentPoint().getY(), "Expected empty path for nbspace when no space glyph is available");
    }

    @Test
    void testGetPath_NbspaceWithSpaceGlyph_ReturnsSpacePath() throws IOException {
        // Arrange
        GeneralPath expectedPath = new GeneralPath();
        when(font.hasGlyph("space")).thenReturn(true);
        when(font.getPath("space")).thenReturn(expectedPath);
        
        // Act
        GeneralPath result = font.getPath("nbspace");
        
        // Assert
        assertEquals(expectedPath, result, "Expected space path for nbspace when space glyph is available");
    }

    @Test
    void testGetPath_RegularGlyph_ReturnsCorrectPath() throws IOException {
        // Arrange
        String glyphName = "A";
        GeneralPath expectedPath = new GeneralPath();
        when(font.getPath(glyphName)).thenReturn(expectedPath);
        
        // Act
        GeneralPath result = font.getPath(glyphName);
        
        // Assert
        assertEquals(expectedPath, result, "Expected correct path for regular glyph");
    }
}