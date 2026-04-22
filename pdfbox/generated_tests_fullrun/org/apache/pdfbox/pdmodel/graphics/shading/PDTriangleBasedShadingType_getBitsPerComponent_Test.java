package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDTriangleBasedShadingType;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType4;

public class PDTriangleBasedShadingType_getBitsPerComponent_Test {

    @Test
    void getBitsPerComponent_valuePresentInDictionary() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        int expectedBits = 8;
        cosDictionary.setInt(COSName.BITS_PER_COMPONENT, expectedBits);
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);

        // Method calls:
        int result1 = instance.getBitsPerComponent();
        int result2 = instance.getBitsPerComponent();

        // Assertions:
        assertEquals(expectedBits, result1);
        assertEquals(expectedBits, result2);
    }

    @Test
    void getBitsPerComponent_valueNotPresentInDictionary() throws Exception {
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);

        // Method calls:
        int result1 = instance.getBitsPerComponent();
        int result2 = instance.getBitsPerComponent();

        // Assertions:
        assertEquals(-1, result1);
        assertEquals(-1, result2);
    }
}