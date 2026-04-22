package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class PDFontDescriptor_getPanose_Test {

    @Test
    public void getPanoseReturnsPDPanoseWhenStyleContainsValidPanose() throws IOException {
        COSDictionary styleDictionary = new COSDictionary();
        COSString panoseString = COSString.parseHex("00000000000000000000000000000000"); // Example hex string for valid Panose
        styleDictionary.setItem(COSName.PANOSE, panoseString);
        PDFontDescriptor instance = new PDFontDescriptor(styleDictionary);
        PDPanose result = instance.getPanose();
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof PDPanose);
    }

    @Test
    public void getPanoseReturnsNullWhenStyleIsNull() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor((COSDictionary) null);
        PDPanose result = instance.getPanose();
        Assertions.assertNull(result);
    }

    @Test
    public void getPanoseReturnsNullWhenPanoseIsInvalid() throws IOException {
        COSDictionary styleDictionary = new COSDictionary();
        COSString panoseString = COSString.parseHex("000000"); // Example hex string for invalid Panose
        styleDictionary.setItem(COSName.PANOSE, panoseString);
        PDFontDescriptor instance = new PDFontDescriptor(styleDictionary);
        PDPanose result = instance.getPanose();
        Assertions.assertNull(result);
    }
}