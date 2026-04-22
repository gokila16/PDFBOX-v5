package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDCIDFontType0_getAverageFontWidth_Test {

    @Test
    public void getAverageFontWidth_happyPath() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDType0Font font = new PDType0Font(dict); // Create a valid PDType0Font
        PDCIDFontType0 instance = new PDCIDFontType0(dict, font);
        float avgWidth = instance.getAverageFontWidth();
        float expectedAvgWidth = 500; // Replace with the expected average width
        float delta = 0.01f; // Allowable delta for floating point comparison
        assertEquals(expectedAvgWidth, avgWidth, delta);
    }

    @Test
    public void getAverageFontWidth_cacheUsage() throws IOException {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDType0Font font = new PDType0Font(dict); // Create a valid PDType0Font
        PDCIDFontType0 instance = new PDCIDFontType0(dict, font);
        float firstCall = instance.getAverageFontWidth();
        float secondCall = instance.getAverageFontWidth();
        assertSame(firstCall, secondCall);
    }

    @Test
    public void getAverageFontWidth_nullAvgWidth() throws Exception {
        COSDictionary dict = new COSDictionary(); // Create a valid COSDictionary
        PDType0Font font = new PDType0Font(dict); // Create a valid PDType0Font
        PDCIDFontType0 instance = new PDCIDFontType0(dict, font);
        assertThrows(NullPointerException.class, () -> instance.getAverageFontWidth());
    }
}