package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDCIEDictionaryBasedColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDTristimulus;

public class PDCIEDictionaryBasedColorSpace_getBlackPoint_Test {

    @Test
    void getBlackPointReturnsDefaultWhenNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDCIEDictionaryBasedColorSpace instance = new PDCalGray(dictionary);

        // Method calls:
        PDTristimulus result = instance.getBlackPoint();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0.0f, result.getX(), 0.001f);
        Assertions.assertEquals(0.0f, result.getY(), 0.001f);
        Assertions.assertEquals(0.0f, result.getZ(), 0.001f);
    }

    @Test
    void getBlackPointReturnsExistingValueWhenPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray blackPointArray = new COSArray();
        blackPointArray.add(new COSFloat(0.1f));
        blackPointArray.add(new COSFloat(0.2f));
        blackPointArray.add(new COSFloat(0.3f));
        dictionary.setItem(COSName.BLACK_POINT, blackPointArray);
        PDCIEDictionaryBasedColorSpace instance = new PDCalGray(dictionary);

        // Method calls:
        PDTristimulus result = instance.getBlackPoint();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0.1f, result.getX(), 0.001f);
        Assertions.assertEquals(0.2f, result.getY(), 0.001f);
        Assertions.assertEquals(0.3f, result.getZ(), 0.001f);
    }
}