package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFont_getFontDescriptor_Test {

    @Test
    void getFontDescriptor_firstCall_descriptorExistsInDictionary() throws IOException {
        // Setup:
        org.apache.pdfbox.cos.COSDictionary fontDescriptorDict = new org.apache.pdfbox.cos.COSDictionary();
        org.apache.pdfbox.cos.COSDictionary mainDict = new org.apache.pdfbox.cos.COSDictionary();
        mainDict.setItem(org.apache.pdfbox.cos.COSName.FONT_DESC, fontDescriptorDict);
        org.apache.pdfbox.pdmodel.font.PDCIDFont font = new org.apache.pdfbox.pdmodel.font.PDCIDFontType2(mainDict, (org.apache.pdfbox.pdmodel.font.PDType0Font) null, (org.apache.fontbox.ttf.TrueTypeFont) null);

        // Method calls:
        org.apache.pdfbox.pdmodel.font.PDFontDescriptor result = font.getFontDescriptor();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof org.apache.pdfbox.pdmodel.font.PDFontDescriptor);
    }

    @Test
    void getFontDescriptor_firstCall_descriptorMissingInDictionary() throws IOException {
        // Setup:
        org.apache.pdfbox.cos.COSDictionary mainDict = new org.apache.pdfbox.cos.COSDictionary();
        org.apache.pdfbox.pdmodel.font.PDCIDFont font = new org.apache.pdfbox.pdmodel.font.PDCIDFontType2(mainDict, (org.apache.pdfbox.pdmodel.font.PDType0Font) null, (org.apache.fontbox.ttf.TrueTypeFont) null);

        // Method calls:
        org.apache.pdfbox.pdmodel.font.PDFontDescriptor result = font.getFontDescriptor();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getFontDescriptor_secondCall_returnsCachedValue() throws IOException {
        // Setup:
        org.apache.pdfbox.cos.COSDictionary fontDescriptorDict = new org.apache.pdfbox.cos.COSDictionary();
        org.apache.pdfbox.cos.COSDictionary mainDict = new org.apache.pdfbox.cos.COSDictionary();
        mainDict.setItem(org.apache.pdfbox.cos.COSName.FONT_DESC, fontDescriptorDict);
        org.apache.pdfbox.pdmodel.font.PDCIDFont font = new org.apache.pdfbox.pdmodel.font.PDCIDFontType2(mainDict, (org.apache.pdfbox.pdmodel.font.PDType0Font) null, (org.apache.fontbox.ttf.TrueTypeFont) null);

        // Method calls:
        org.apache.pdfbox.pdmodel.font.PDFontDescriptor firstResult = font.getFontDescriptor();
        org.apache.pdfbox.pdmodel.font.PDFontDescriptor secondResult = font.getFontDescriptor();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}