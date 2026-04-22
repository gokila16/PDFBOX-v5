package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class GlyphList_codePointToName_Test {

    // Create a dummy InputStream and an integer for the constructor
    private final GlyphList glyphList;

    public GlyphList_codePointToName_Test() throws IOException {
        glyphList = new GlyphList(new ByteArrayInputStream(new byte[0]), 0);
    }

    @Test
    public void testCodePointToName_ValidCodePoint_ReturnsCorrectName() throws IOException {
        // Given a valid Unicode code point for the letter 'A'
        int codePointA = 65; // Unicode for 'A'
        
        // When calling codePointToName
        String result = glyphList.codePointToName(codePointA);
        
        // Then the result should be the expected PostScript glyph name
        assertEquals("A", result, "The name for code point 65 should be 'A'");
    }

    @Test
    public void testCodePointToName_InvalidCodePoint_ReturnsNotDef() throws IOException {
        // Given an invalid Unicode code point
        int invalidCodePoint = 99999; // An arbitrary invalid code point
        
        // When calling codePointToName
        String result = glyphList.codePointToName(invalidCodePoint);
        
        // Then the result should be ".notdef"
        assertEquals(".notdef", result, "The name for an invalid code point should be '.notdef'");
    }

    @Test
    public void testCodePointToName_AnotherValidCodePoint_ReturnsCorrectName() throws IOException {
        // Given a valid Unicode code point for the letter 'B'
        int codePointB = 66; // Unicode for 'B'
        
        // When calling codePointToName
        String result = glyphList.codePointToName(codePointB);
        
        // Then the result should be the expected PostScript glyph name
        assertEquals("B", result, "The name for code point 66 should be 'B'");
    }
}