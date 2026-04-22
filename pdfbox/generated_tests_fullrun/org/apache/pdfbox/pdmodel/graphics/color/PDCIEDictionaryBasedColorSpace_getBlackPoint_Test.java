package org.apache.pdfbox.pdmodel.graphics.color;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.awt.color.ColorSpace;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDCIEDictionaryBasedColorSpace;
import org.apache.pdfbox.pdmodel.graphics.color.PDCalGray;
import org.apache.pdfbox.pdmodel.graphics.color.PDTristimulus;

public class PDCIEDictionaryBasedColorSpace_getBlackPoint_Test {

    @Test
    void getBlackPoint_defaultValuesWhenNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDCIEDictionaryBasedColorSpace instance = new PDCalGray();

        // Method calls:
        PDTristimulus tristimulus = instance.getBlackPoint();

        // Assertions:
        Assertions.assertNotNull(tristimulus);
        Assertions.assertEquals(0.0f, tristimulus.getX(), 0.0001f);
        Assertions.assertEquals(0.0f, tristimulus.getY(), 0.0001f);
        Assertions.assertEquals(0.0f, tristimulus.getZ(), 0.0001f);
    }
}