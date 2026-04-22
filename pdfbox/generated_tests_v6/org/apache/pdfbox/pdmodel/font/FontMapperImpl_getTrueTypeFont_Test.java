package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FontMapperImpl_getTrueTypeFont_Test {

    @Test
    public void getTrueTypeFont_happyPath() throws IOException {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "test";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        TrueTypeFont ttf = instance.getTrueTypeFont(baseFont, fontDescriptor).getFont();
        Assertions.assertNotNull(ttf);
    }

    @Test
    public void getTrueTypeFont_fallbackToLastResortFont() throws IOException {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "nonexistentFont";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        TrueTypeFont ttf = instance.getTrueTypeFont(baseFont, fontDescriptor).getFont();
        Assertions.assertEquals(instance.lastResortFont, ttf);
    }

    @Test
    public void getTrueTypeFont_nullBaseFont() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = null;
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getTrueTypeFont(baseFont, fontDescriptor));
    }
}