package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.geom.GeneralPath;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PDType1CFont_getNormalizedPath_Test {

    private PDType1CFont font;
    private Encoding encodingMock;

    @BeforeEach
    void setUp() {
        font = mock(PDType1CFont.class);
        encodingMock = mock(Encoding.class);
        when(font.getEncoding()).thenReturn(encodingMock);
    }

    @Test
    void testGetNormalizedPath_WithValidCode_ReturnsCorrectPath() throws IOException {
        int code = 100; // Example code for a character
        String expectedGlyphName = "exampleGlyph";
        GeneralPath expectedPath = new GeneralPath();
        
        // Mocking the behavior of the encoding and font methods
        when(encodingMock.getName(code)).thenReturn(expectedGlyphName);
        when(font.getPath(expectedGlyphName)).thenReturn(expectedPath);
        
        // Call the method under test
        GeneralPath actualPath = font.getNormalizedPath(code);
        
        // Verify the result
        assertNotNull(actualPath, "The returned path should not be null");
        assertEquals(expectedPath, actualPath, "The returned path should match the expected path");
    }

    @Test
    void testGetNormalizedPath_WithNbspaceCode_ReturnsSpacePath() throws IOException {
        int nbspaceCode = 160; // Example code for nbspace
        GeneralPath spacePath = new GeneralPath();
        
        // Mocking the behavior of the encoding and font methods
        when(encodingMock.getName(nbspaceCode)).thenReturn("nbspace");
        when(font.getPath("space")).thenReturn(spacePath);
        
        // Call the method under test
        GeneralPath actualPath = font.getNormalizedPath(nbspaceCode);
        
        // Verify the result
        assertNotNull(actualPath, "The returned path for nbspace should not be null");
        assertEquals(spacePath, actualPath, "The returned path should match the space path");
    }

    @Test
    void testGetNormalizedPath_WithSfthyphenCode_ReturnsHyphenPath() throws IOException {
        int sfthyphenCode = 150; // Example code for sfthyphen
        GeneralPath hyphenPath = new GeneralPath();
        
        // Mocking the behavior of the encoding and font methods
        when(encodingMock.getName(sfthyphenCode)).thenReturn("sfthyphen");
        when(font.getPath("hyphen")).thenReturn(hyphenPath);
        
        // Call the method under test
        GeneralPath actualPath = font.getNormalizedPath(sfthyphenCode);
        
        // Verify the result
        assertNotNull(actualPath, "The returned path for sfthyphen should not be null");
        assertEquals(hyphenPath, actualPath, "The returned path should match the hyphen path");
    }

    @Test
    void testGetNormalizedPath_WithUnknownGlyph_ReturnsNotDefPath() throws IOException {
        int unknownCode = 999; // Example code for an unknown glyph
        
        // Mocking the behavior of the encoding and font methods
        when(encodingMock.getName(unknownCode)).thenReturn("unknownGlyph");
        when(font.getPath("unknownGlyph")).thenReturn(null);
        GeneralPath notDefPath = new GeneralPath(); // Assuming this is the .notdef path
        when(font.getPath(".notdef")).thenReturn(notDefPath);
        
        // Call the method under test
        GeneralPath actualPath = font.getNormalizedPath(unknownCode);
        
        // Verify the result
        assertNotNull(actualPath, "The returned path for an unknown glyph should not be null");
        assertEquals(notDefPath, actualPath, "The returned path should match the .notdef path");
    }
}