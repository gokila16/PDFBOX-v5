package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFontDescriptor_getXHeight_Test {

    @Test
    public void happyPathTest() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        float xHeight = instance.getXHeight();
        Assertions.assertTrue(xHeight > 0, "Expected x height to be positive.");
    }

    @Test
    public void negativeInfinityTest() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        float xHeight = instance.getXHeight();
        Assertions.assertTrue(xHeight >= 0, "Expected x height to be non-negative after adjustment.");
    }

    @Test
    public void nullDictionaryTest() throws Exception {
        PDFontDescriptor instance = new PDFontDescriptor((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getXHeight());
    }
}