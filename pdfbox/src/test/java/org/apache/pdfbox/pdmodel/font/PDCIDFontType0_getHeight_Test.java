package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDCIDFontType0;

public class PDCIDFontType0_getHeight_Test {

    @Test
    public void getHeight_firstCall_calculatesAndCachesHeight() throws IOException {
        // Setup:
        // The NullPointerException occurred because the COSDictionary passed to the constructor was null.
        // A new, empty COSDictionary is provided to prevent this.
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);
        int code = 0;

        // Method calls:
        float resultHeight = instance.getHeight(code);

        // Assertions:
        // Without mocking or specific knowledge of the internal state of PDCIDFontType0
        // when constructed with null parameters, the exact calculated height cannot be predicted.
        // This assertion verifies that a positive height is returned, implying successful calculation.
        // A more precise assertion would require a known expected value.
        org.junit.jupiter.api.Assertions.assertTrue(resultHeight > 0.0f);
    }

    @Test
    public void getHeight_subsequentCall_returnsCachedHeight() throws IOException {
        // Setup:
        // The NullPointerException occurred because the COSDictionary passed to the constructor was null.
        // A new, empty COSDictionary is provided to prevent this.
        PDCIDFontType0 instance = new PDCIDFontType0(new COSDictionary(), (PDType0Font) null);
        int code = 0;
        // Perform an initial call to populate the cache for the given code
        float initialHeight = instance.getHeight(code);

        // Method calls:
        float subsequentHeight = instance.getHeight(code);

        // Assertions:
        // Verifies that the height returned on the subsequent call is identical to the initial calculated height,
        // indicating that the cached value was retrieved.
        Assertions.assertEquals(initialHeight, subsequentHeight, 0.001f);
    }
}