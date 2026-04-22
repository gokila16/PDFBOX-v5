package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIEDictionaryBasedColorSpace_getWhitepoint_Test {

    @Test
    public void getWhitepointReturnsDefaultWhitepointWhenNoWhitePointSet() throws Exception {
        PDCIEDictionaryBasedColorSpace instance = new PDCIEDictionaryBasedColorSpace(new COSArray());
        PDTristimulus result = instance.getWhitepoint();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new float[]{1.0f, 1.0f, 1.0f}, result.toFloatArray());
    }

    @Test
    public void getWhitepointReturnsCorrectWhitepointWhenWhitePointSet() throws Exception {
        COSArray array = new COSArray();
        COSDictionary dictionary = new COSDictionary();
        array.add(dictionary);
        PDCIEDictionaryBasedColorSpace instance = new PDCIEDictionaryBasedColorSpace(array);
        COSArray whitePointArray = new COSArray();
        whitePointArray.add(new COSFloat(0.5f));
        whitePointArray.add(new COSFloat(0.5f));
        whitePointArray.add(new COSFloat(0.5f));
        dictionary.set(COSName.WHITE_POINT, whitePointArray);
        PDTristimulus result = instance.getWhitepoint();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new float[]{0.5f, 0.5f, 0.5f}, result.toFloatArray());
    }

    @Test
    public void getWhitepointNeverReturnsNull() throws Exception {
        PDCIEDictionaryBasedColorSpace instance = new PDCIEDictionaryBasedColorSpace(new COSArray());
        PDTristimulus result = instance.getWhitepoint();
        Assertions.assertNotNull(result);
    }
}