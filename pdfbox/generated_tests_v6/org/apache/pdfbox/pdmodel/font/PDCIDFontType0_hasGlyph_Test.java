package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;

public class PDCIDFontType0_hasGlyph_Test {

    @Test
    public void testHasGlyphReturnsTrueForValidCode() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType0 instance = new PDCIDFontType0(dict, (PDType0Font) null);
        int code = 65; // Assuming 65 corresponds to a valid glyph
        Assertions.assertTrue(instance.hasGlyph(code));
    }

    @Test
    public void testHasGlyphReturnsFalseForInvalidCode() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType0 instance = new PDCIDFontType0(dict, (PDType0Font) null);
        int code = 9999; // Assuming 9999 does not correspond to any glyph
        Assertions.assertFalse(instance.hasGlyph(code));
    }

    @Test
    public void testHasGlyphThrowsIOExceptionForInvalidInput() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDCIDFontType0 instance = new PDCIDFontType0(dict, (PDType0Font) null);
        int code = -1; // Assuming -1 is an invalid code
        Assertions.assertThrows(IOException.class, () -> instance.hasGlyph(code));
    }
}