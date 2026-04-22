package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.String;

public class GlyphList_codePointToName_Test {

    @Test
    public void shouldReturnNotdefForUnmappedCodePoint() throws Exception {
        // Setup:
        GlyphList instance = GlyphList.getAdobeGlyphList();
        int codePoint = 0; // U+0000 NULL, typically not mapped to a glyph name in AGL, or mapped to ".notdef"
        // Method calls:
        String actualName = instance.codePointToName(codePoint);
        // Assertions:
        Assertions.assertEquals(".notdef", actualName);
    }

    @Test
    public void shouldReturnCorrectNameForMappedCodePoint() throws Exception {
        // Setup:
        GlyphList instance = GlyphList.getAdobeGlyphList();
        int codePoint = 0x0041; // U+0041 LATIN CAPITAL LETTER A, typically mapped to "A" in AGL
        // Method calls:
        String actualName = instance.codePointToName(codePoint);
        // Assertions:
        Assertions.assertEquals("A", actualName);
    }
}