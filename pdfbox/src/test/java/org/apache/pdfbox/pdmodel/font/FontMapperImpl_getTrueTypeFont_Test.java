package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.cos.COSDictionary; // Added import for COSDictionary

// Assuming FontMapperImpl, FontMapping, FontFormat, PDFontDescriptor, and COSDictionary
// are existing classes on the classpath within their respective packages,
// and that FontMapperImpl's findFont, getFallbackFontName methods and lastResortFont field
// are accessible (e.g., protected) for subclassing.
// Their definitions are not included here as per the hard rules.

public class FontMapperImpl_getTrueTypeFont_Test {

    /**
     * Scenario: Verifies that if a TrueType font is found directly using the baseFont,
     * it is returned with `isFallback` set to `false`.
     * Covers branches: Branch 1 (true)
     */
    @Test
    void directFontFound() throws Exception {
        // Setup
        TrueTypeFont expectedTtf = new TrueTypeFont();
        // Create an anonymous subclass of FontMapperImpl to control its dependencies' behavior.
        FontMapperImpl instance = new FontMapperImpl() {
            @Override
            protected TrueTypeFont findFont(FontFormat format, String fontName) {
                // Simulate finding the direct font
                if (FontFormat.TTF.equals(format) && "test".equals(fontName)) {
                    return expectedTtf;
                }
                return null; // For any other fontName or format
            }
            // getFallbackFontName and lastResortFont are not relevant for this specific branch.
        };
        String baseFont = "test";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);

        // Method calls
        FontMapping<TrueTypeFont> result = instance.getTrueTypeFont(baseFont, fontDescriptor);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedTtf, result.getFont());
        Assertions.assertFalse(result.isFallback());
    }

    /**
     * Scenario: Verifies that if the direct font is not found, but a fallback font is found,
     * it is returned with `isFallback` set to `true`.
     * Covers branches: Branch 1 (false), Branch 2 (false)
     */
    @Test
    void fallbackFontFound() throws Exception {
        // Setup
        TrueTypeFont fallbackTtf = new TrueTypeFont();
        // Create an anonymous subclass of FontMapperImpl to control its dependencies' behavior.
        FontMapperImpl instance = new FontMapperImpl() {
            @Override
            protected TrueTypeFont findFont(FontFormat format, String fontName) {
                // Simulate
 direct font not found
                if (FontFormat.TTF.equals(format) && "test".equals(fontName)) {
                    return null;
                }
                // Simulate fallback font found
                if (FontFormat.TTF.equals(format) && "fallbackTestFont".equals(fontName)) {
                    return fallbackTtf;
                }
                return null;
            }

            @Override
            protected String getFallbackFontName(PDFontDescriptor fontDescriptor) {
                // Simulate returning a fallback font name
                return "fallbackTestFont";
            }
            // lastResortFont is not relevant for this specific branch.
        };
        String baseFont = "test";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);

        // Method calls
        FontMapping<TrueTypeFont> result = instance.getTrueTypeFont(baseFont, fontDescriptor);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertSame(fallbackTtf, result.getFont());
        Assertions.assertTrue(result.isFallback());
    }

    /**
     * Scenario: Verifies that if neither the direct font nor a fallback font is found,
     * the `lastResortFont` is returned with `isFallback` set to `true`.
     * Covers branches: Branch 1 (false), Branch 2 (true)
     */
    @Test
    void lastResortFontUsed() throws Exception {
        // Setup
        TrueTypeFont lastResortTtf = new TrueTypeFont();
        // Create an anonymous subclass of FontMapperImpl to control its dependencies' behavior.
        FontMapperImpl instance = new FontMapperImpl() {
            {
                // Use an instance initializer to set the protected lastResortFont field.
                this.lastResortFont = lastResortTtf;
            }

            @Override
            protected TrueTypeFont findFont(FontFormat format, String fontName) {
                // Simulate direct font not found
                if (FontFormat.TTF.equals(format) && "test".equals(fontName)) {
                    return null;
                }
                // Simulate fallback font not found
                if (FontFormat.TTF.equals(format) && "fallbackTestFont".equals(fontName)) {
                    return null;
                }
                return null;
            }

            @Override
            protected String getFallbackFontName(PDFontDescriptor fontDescriptor) {
                // Simulate returning a fallback font name
                return "fallbackTestFont";
            }
        };
        String baseFont = "test";
        PDFontDescriptor fontDescriptor = new PDFontDescriptor((COSDictionary) null);

        // Method calls
        FontMapping<TrueTypeFont> result = instance.getTrueTypeFont(baseFont, fontDescriptor);

        // Assertions
        Assertions.assertNotNull(result);
        Assertions.assertSame(lastResortTtf, result.getFont());
        Assertions.assertTrue(result.isFallback());
    }
}