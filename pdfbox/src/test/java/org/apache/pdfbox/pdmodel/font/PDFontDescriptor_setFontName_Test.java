package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDFontDescriptor_setFontName_Test {

    @Test
    void setFontNameWithNonNullFontNameThrowsNullPointerException() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.font.PDFontDescriptor instance = new org.apache.pdfbox.pdmodel.font.PDFontDescriptor(/* COSDictionary */null);
        String fontName = "test";

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.setFontName(fontName));
    }

    @Test
    void setFontNameWithNullFontNameThrowsNullPointerException() throws Exception {
        // Setup:
        org.apache.pdfbox.pdmodel.font.PDFontDescriptor instance = new org.apache.pdfbox.pdmodel.font.PDFontDescriptor(/* COSDictionary */null);
        String fontName = null;

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.setFontName(fontName));
    }
}