package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType2_encodeGlyphId_Test {

    @Test
    public void encodeGlyphId_happyPath() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        int glyphId = 256;
        Assertions.assertArrayEquals(new byte[] {1, 0}, instance.encodeGlyphId(glyphId));
    }

    @Test
    public void encodeGlyphId_edgeCase() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        int glyphId = 0;
        Assertions.assertArrayEquals(new byte[] {0, 0}, instance.encodeGlyphId(glyphId));
    }

    @Test
    public void encodeGlyphId_invalidInput() throws Exception {
        COSDictionary dict = new COSDictionary();
        PDCIDFontType2 instance = new PDCIDFontType2(dict, (PDType0Font) null);
        int glyphId = -1;
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.encodeGlyphId(glyphId));
    }
}