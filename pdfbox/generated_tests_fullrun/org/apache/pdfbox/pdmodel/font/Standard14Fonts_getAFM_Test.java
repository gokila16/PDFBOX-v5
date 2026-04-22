package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.fontbox.afm.FontMetrics;
import java.lang.IllegalArgumentException;
import java.lang.String;

public class Standard14Fonts_getAFM_Test {

    @Test
    void getAFM_unknownFontName_returnsNull() throws Exception {
        // Setup:
        String fontName = "UnknownFont";
        // Method calls:
        FontMetrics result = Standard14Fonts.getAFM(fontName);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getAFM_knownFontName_firstCallLoadsMetrics() throws Exception {
        // Setup:
        String fontName = "Helvetica"; // Assuming "Helvetica" is a known font name not yet loaded.
        // Method calls:
        FontMetrics result = Standard14Fonts.getAFM(fontName);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof FontMetrics);
    }

    @Test
    void getAFM_knownFontName_subsequentCallReturnsCachedMetrics() throws Exception {
        // Setup:
        String fontName = "Helvetica"; // Assuming "Helvetica" is a known font name.
        FontMetrics firstCallResult = Standard14Fonts.getAFM(fontName); // Ensure metrics are loaded and cached.
        // Method calls:
        FontMetrics secondCallResult = Standard14Fonts.getAFM(fontName);
        // Assertions:
        Assertions.assertNotNull(secondCallResult);
        Assertions.assertSame(firstCallResult, secondCallResult); // Verify caching by checking object identity.
    }
}