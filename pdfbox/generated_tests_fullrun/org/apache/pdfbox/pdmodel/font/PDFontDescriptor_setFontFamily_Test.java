package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;

public class PDFontDescriptor_setFontFamily_Test {

    @Test
    public void setFontFamilyWithNonNullValueThrowsNPE() throws Exception {
        // Scenario: The font family is set with a non-null string, leading to COSString creation,
        // but the internal dictionary (dic) is null, causing a NullPointerException.
        // Covers branches: Branch 1 (taken)
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        String fontFamily = "test";
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontFamily(fontFamily));
    }

    @Test
    public void setFontFamilyWithNullValueThrowsNPE() throws Exception {
        // Scenario: The font family is set with a null string, so no COSString is created,
        // but the internal dictionary (dic) is null, causing a NullPointerException.
        // Covers branches: Branch 1 (not taken)
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor(/* COSDictionary */null);
        String fontFamily = null;
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFontFamily(fontFamily));
    }
}