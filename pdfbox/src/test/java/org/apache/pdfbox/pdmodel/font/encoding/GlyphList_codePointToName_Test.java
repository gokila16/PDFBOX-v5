package org.apache.pdfbox.pdmodel.font.encoding;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GlyphList_codePointToName_Test {

    @Test
    void returnsNotdefForUnknownCodePoint() throws Exception {
        // Setup:
        GlyphList instance = GlyphList.getAdobeGlyphList();
        int codePoint = 0xFFFF; // A high Unicode code point unlikely to be in the Adobe Glyph List

        // Method calls:
        String result = instance.codePointToName(codePoint);

        // Assertions:
        Assertions.assertEquals(".notdef", result);
    }

    @Test
    void returnsCorrectNameForKnownCodePoint() throws Exception {
        // Setup:
        GlyphList instance = GlyphList.getAdobeGlyphList();
        int codePoint = 0x0041; // Unicode code point for 'A'

        // Method calls:
        String result = instance.codePointToName(codePoint);

        // Assertions:
        Assertions.assertEquals("A", result);
    }
}