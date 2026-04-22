package org.apache.pdfbox.rendering;

import org.apache.pdfbox.pdmodel.font.PDFontLike; // Use the interface instead of PDVectorFont
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.geom.GeneralPath;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class GlyphCache_getPathForCharacterCode_Test {

    private GlyphCache glyphCache;
    private PDFontLike mockFont; // Use PDFontLike instead of PDVectorFont
    private GeneralPath expectedPath;

    @BeforeEach
    void setUp() {
        mockFont = Mockito.mock(PDFontLike.class); // Mock the PDFontLike
        glyphCache = new GlyphCache(mockFont); // Pass the mock to the GlyphCache constructor
        expectedPath = new GeneralPath();
    }

    @Test
    void testGetPathForCharacterCode_WhenGlyphExists_ReturnsCorrectPath() throws IOException {
        int characterCode = 65; // ASCII for 'A'
        
        // Mock behavior
        when(mockFont.hasGlyph(characterCode)).thenReturn(true);
        when(mockFont.getNormalizedPath(characterCode)).thenReturn(expectedPath);

        // Call the method
        GeneralPath actualPath = glyphCache.getPathForCharacterCode(characterCode);

        // Verify the result
        assertEquals(expectedPath, actualPath, "The returned path should match the expected path for the character code.");
    }

    @Test
    void testGetPathForCharacterCode_WhenGlyphDoesNotExist_ReturnsEmptyPath() throws IOException {
        int characterCode = 66; // ASCII for 'B'
        
        // Mock behavior
        when(mockFont.hasGlyph(characterCode)).thenReturn(false);
        when(mockFont.getNormalizedPath(characterCode)).thenThrow(new IOException("Glyph not found"));

        // Call the method
        GeneralPath actualPath = glyphCache.getPathForCharacterCode(characterCode);

        // Verify the result
        assertEquals(new GeneralPath(), actualPath, "The returned path should be empty when the glyph does not exist.");
    }

    @Test
    void testGetPathForCharacterCode_WhenIOExceptionOccurs_ReturnsEmptyPath() throws IOException {
        int characterCode = 67; // ASCII for 'C'
        
        // Mock behavior
        when(mockFont.hasGlyph(characterCode)).thenReturn(true);
        when(mockFont.getNormalizedPath(characterCode)).thenThrow(new IOException("Error during path normalization"));

        // Call the method
        GeneralPath actualPath = glyphCache.getPathForCharacterCode(characterCode);

        // Verify the result
        assertEquals(new GeneralPath(), actualPath, "The returned path should be empty when an IOException occurs.");
    }
}