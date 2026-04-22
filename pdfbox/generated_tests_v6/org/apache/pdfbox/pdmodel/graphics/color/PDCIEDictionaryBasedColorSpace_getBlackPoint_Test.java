package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIEDictionaryBasedColorSpace_getBlackPoint_Test {

    @Test
    public void getBlackPointReturnsDefaultBlackPoint() throws Exception {
        COSArray bp = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        dictionary.setFloatArray(new float[]{0.0f, 0.0f, 0.0f});
        PDCIEDictionaryBasedColorSpace instance = new PDCIEDictionaryBasedColorSpace(dictionary);
        PDTristimulus result = instance.getBlackPoint();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new float[]{0.0f, 0.0f, 0.0f}, result.toFloatArray());
    }

    @Test
    public void getBlackPointReturnsSetBlackPoint() throws Exception {
        COSArray bp = new COSArray();
        bp.add(new COSFloat(0.1f));
        bp.add(new COSFloat(0.2f));
        bp.add(new COSFloat(0.3f));
        COSDictionary dictionary = new COSDictionary();
        dictionary.setFloatArray(new float[]{0.1f, 0.2f, 0.3f});
        PDCIEDictionaryBasedColorSpace instance = new PDCIEDictionaryBasedColorSpace(dictionary);
        PDTristimulus result = instance.getBlackPoint();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new float[]{0.1f, 0.2f, 0.3f}, result.toFloatArray());
    }

    @Test
    public void getBlackPointHandlesNullDictionary() throws Exception {
        PDCIEDictionaryBasedColorSpace instance = new PDCIEDictionaryBasedColorSpace(null);
        PDTristimulus result = instance.getBlackPoint();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new float[]{0.0f, 0.0f, 0.0f}, result.toFloatArray());
    }
}