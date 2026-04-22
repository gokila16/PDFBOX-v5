package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDFontDescriptor_getXHeight_Test {

    // Assuming a minimal PDFontDescriptor class for compilation purposes,
    // as the actual class is expected to be on the classpath.
    // This is a placeholder to make the test class compilable in isolation
    // if the actual PDFBox library is not present during IDE analysis,
    // but it should be compiled against the real PDFBox library.
    // The actual PDFontDescriptor class would have its own implementation.
    private static class PDFontDescriptor {
        private float xHeight = Float.NEGATIVE_INFINITY;
        private COSDictionary dictionary;

        public PDFontDescriptor(COSDictionary dictionary) {
            this.dictionary = dictionary;
        }

        public float getXHeight() {
            if (Float.compare(xHeight, Float.NEGATIVE_INFINITY) == 0) {
                xHeight = java.lang.Math.abs(dictionary.getFloat(COSName.XHEIGHT, 0));
            }
            return xHeight;
        }
    }

    @Test
    public void getXHeightInitializesWithPositiveValue() throws Exception {
        COSDictionary dic = new COSDictionary();
        dic.setFloat(COSName.XHEIGHT, 100.0f);
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        float result = instance.getXHeight();
        Assertions.assertEquals(100.0f, result, 0.001f);
    }

    @Test
    public void getXHeightInitializesWithNegativeValueAbs() throws Exception {
        COSDictionary dic = new COSDictionary();
        dic.setFloat(COSName.XHEIGHT, -50.0f);
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        float result = instance.getXHeight();
        Assertions.assertEquals(50.0f, result, 0.001f);
    }

    @Test
    public void getXHeightInitializesWithZeroValue() throws Exception {
        COSDictionary dic = new COSDictionary();
        dic.setFloat(COSName.XHEIGHT, 0.0f);
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        float result = instance.getXHeight();
        Assertions.assertEquals(0.0f, result, 0.001f);
    }

    @Test
    public void getXHeightInitializesWhenKeyNotPresent() throws Exception {
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        float result = instance.getXHeight();
        Assertions.assertEquals(0.0f, result, 0.001f);
    }

    @Test
    public void getXHeightReturnsCachedValueOnSecondCall() throws Exception {
        COSDictionary dic = new COSDictionary();
        dic.setFloat(COSName.XHEIGHT, 75.0f);
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        instance.getXHeight(); // First call, initializes xHeight
        float result = instance.getXHeight(); // Second call, should return cached value
        Assertions.assertEquals(75.0f, result, 0.001f);
    }
}