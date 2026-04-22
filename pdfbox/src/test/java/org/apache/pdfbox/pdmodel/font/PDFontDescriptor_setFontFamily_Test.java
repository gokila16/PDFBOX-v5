package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;

public class PDFontDescriptor_setFontFamily_Test {

    @Test
    void setFontFamilyWithNonNullString() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        String fontFamily = "test";

        // Method calls:
        instance.setFontFamily(fontFamily);

        // Assertions:
        assertDoesNotThrow(() -> instance.setFontFamily(fontFamily));
    }

    @Test
    void setFontFamilyWithNullString() throws Exception {
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        String fontFamily = null;

        // Method calls:
        instance.setFontFamily(fontFamily);

        // Assertions:
        assertDoesNotThrow(() -> instance.setFontFamily(fontFamily));
    }
}