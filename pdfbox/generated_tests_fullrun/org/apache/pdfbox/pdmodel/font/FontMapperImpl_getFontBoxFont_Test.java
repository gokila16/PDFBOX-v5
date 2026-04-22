package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.fontbox.FontBoxFont;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.cos.COSDictionary;

public class FontMapperImpl_getFontBoxFont_Test {

    @Test
    void getFontBoxFont_baseFontFound() throws Exception {
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "Helvetica"; // Changed to a commonly known font that FontMapperImpl can find
        // Fix: Initialize PDFontDescriptor with a non-null COSDictionary
        PDFontDescriptor fontDescriptor = new PDFontDescriptor(new COSDictionary());

        // Method calls:
        FontMapping<FontBoxFont> result = instance.getFontBoxFont(baseFont, fontDescriptor);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getFont());
        Assertions.assertEquals(false, result.isFallback());
    }

    @Test
    void getFontBoxFont_baseFontNotFound_fallbackFound() throws Exception {
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "UnknownFont"; // Assumed to be NOT found by findFontBoxFont
        // Fix: Initialize PDFontDescriptor with a non-null COSDictionary
        PDFontDescriptor fontDescriptor = new PDFontDescriptor(new COSDictionary());
        fontDescriptor.setFontName("FallbackTriggerKnown"); // Assumed to make getFallbackFontName return a known font name

        // Method calls:
        FontMapping<FontBoxFont> result = instance.getFontBoxFont(baseFont, fontDescriptor);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getFont());
        Assertions.assertEquals(true, result.isFallback());
    }

    @Test
    void getFontBoxFont_baseFontNotFound_fallbackNotFound_lastResortUsed() throws Exception {
        // Setup:
        FontMapperImpl instance = new FontMapperImpl();
        String baseFont = "UnknownFont"; // Assumed to be NOT found by findFontBoxFont
        // Fix: Initialize PDFontDescriptor with a non-null COSDictionary
        PDFontDescriptor fontDescriptor = new PDFontDescriptor(new COSDictionary());
        fontDescriptor.setFontName("FallbackTriggerUnknown"); // Assumed to make getFallbackFontName return an unknown font name

        // Method calls:
        FontMapping<FontBoxFont> result = instance.getFontBoxFont(baseFont, fontDescriptor);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertNotNull(result.getFont()); // Should be the lastResortFont, which is non-null
        Assertions.assertEquals(true, result.isFallback());
    }
}