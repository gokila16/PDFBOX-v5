package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDCIEDictionaryBasedColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDTristimulus;

public class PDCIEDictionaryBasedColorSpace_getWhitepoint_Test {

    @Test
    public void getWhitepointReturnsDefaultWhenNotPresent() throws Exception {
        // Setup:
        PDCIEDictionaryBasedColorSpace instance = new PDCalGray();

        // Method calls:
        PDTristimulus result = instance.getWhitepoint();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1.0f, result.getX(), 0.001f);
        Assertions.assertEquals(1.0f, result.getY(), 0.001f);
        Assertions.assertEquals(1.0f, result.getZ(), 0.001f);
    }

    @Test
    public void getWhitepointReturnsExistingValueWhenPresent() throws Exception {
        // Setup:
        COSArray whitepointArray = new COSArray();
        whitepointArray.add(COSFloat.get(0.5f));
        whitepointArray.add(COSFloat.get(0.6f));
        whitepointArray.add(COSFloat.get(0.7f));
        COSDictionary dict = new COSDictionary();
        dict.setItem(COSName.WHITE_POINT, whitepointArray);
        COSArray colorSpaceArray = new COSArray();
        colorSpaceArray.add(COSName.CALGRAY);
        colorSpaceArray.add(dict);
        PDCIEDictionaryBasedColorSpace instance = new PDCalGray(colorSpaceArray);

        // Method calls:
        PDTristimulus result = instance.getWhitepoint();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0.5f, result.getX(), 0.001f);
        Assertions.assertEquals(0.6f, result.getY(), 0.001f);
        Assertions.assertEquals(0.7f, result.getZ(), 0.001f);
    }
}