package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDFontDescriptor_setFontName_Test {

    @Test
    public void setFontNameWithNonNullFontNameThrowsNPE() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor((COSDictionary)null);
        String fontName = "test";

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontName(fontName));
    }

    @Test
    public void setFontNameWithNullFontNameThrowsNPE() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor((COSDictionary)null);
        String fontName = null;

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontName(fontName));
    }
}