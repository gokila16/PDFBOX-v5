package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSObject;

public class PDFontDescriptor_setCharacterSet_Test {

    @Test
    public void setCharacterSetWithNonNullString() throws Exception {
        // Scenario: Verify that when a non-null character set string is provided, it is correctly set in the font descriptor.
        // Covers branches: Branch 1 (true)
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor((COSDictionary)null);
        String charSet = "test";
        // Method calls:
        instance.setCharacterSet(charSet);
        // Assertions:
        String actualCharSet = instance.getCharacterSet();
        Assertions.assertEquals("test", actualCharSet);
    }

    @Test
    public void setCharacterSetWithNullString() throws Exception {
        // Scenario: Verify that when a null character set string is provided, the character set in the font descriptor is set to null.
        // Covers branches: Branch 1 (false)
        // Setup:
        PDFontDescriptor instance = new PDFontDescriptor((COSDictionary)null);
        String charSet = null;
        // Method calls:
        instance.setCharacterSet(charSet);
        // Assertions:
        String actualCharSet = instance.getCharacterSet();
        Assertions.assertNull(actualCharSet);
    }
}