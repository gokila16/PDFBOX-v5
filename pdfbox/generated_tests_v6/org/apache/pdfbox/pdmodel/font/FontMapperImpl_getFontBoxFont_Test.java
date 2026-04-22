package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.fontbox.FontBoxFont;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.pdmodel.font.FontMapperImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FontMapperImpl_getFontBoxFont_Test {

    @Test
    public void happyPathTest() throws IOException, URISyntaxException {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "test";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        FontBoxFont font = instance.getFontBoxFont(baseFont, fontDescriptor).getFont();
        Assertions.assertNotNull(font);
        Assertions.assertEquals(expectedFontBoxFont, font);
    }

    @Test
    public void fallbackFontTest() throws IOException, URISyntaxException {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "nonexistentFont";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        FontBoxFont font = instance.getFontBoxFont(baseFont, fontDescriptor).getFont();
        Assertions.assertNotNull(font);
        Assertions.assertEquals(expectedFallbackFontBoxFont, font);
    }

    @Test
    public void nullBaseFontTest() throws Exception {
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = null;
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getFontBoxFont(baseFont, fontDescriptor));
    }
}