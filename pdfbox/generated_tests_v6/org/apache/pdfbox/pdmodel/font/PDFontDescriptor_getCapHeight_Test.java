package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_getCapHeight_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        dic.setFloat(COSName.CAP_HEIGHT, 10f); // Set a positive cap height
        float capHeight = instance.getCapHeight();
        Assertions.assertTrue(capHeight > 0, "Cap height should be positive.");
    }

    @Test
    public void negativeInfinityTest() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        dic.setFloat(COSName.CAP_HEIGHT, Float.NEGATIVE_INFINITY); // Set cap height to negative infinity
        float capHeight = instance.getCapHeight();
        Assertions.assertTrue(capHeight >= 0, "Cap height should be non-negative when adjusted from negative infinity.");
    }

    @Test
    public void nullDictionaryTest() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getCapHeight());
    }
}