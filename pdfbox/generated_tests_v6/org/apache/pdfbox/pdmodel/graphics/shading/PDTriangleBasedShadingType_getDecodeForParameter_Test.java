package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDTriangleBasedShadingType_getDecodeForParameter_Test {

    @Test
    void testGetDecodeForParameterHappyPath() throws Exception {
        COSArray decodeValues = new COSArray();
        decodeValues.add(new COSInteger(0L, false)); // min value
        decodeValues.add(new COSInteger(10L, false)); // max value
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        instance.getCOSObject().setItem(COSName.DECODE, decodeValues);
        PDRange range = instance.getDecodeForParameter(0);
        Assertions.assertNotNull(range);
        Assertions.assertEquals(0, range.getMin());
        Assertions.assertEquals(10, range.getMax());
    }

    @Test
    void testGetDecodeForParameterNullDecodeValues() throws Exception {
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        PDRange range = instance.getDecodeForParameter(0);
        Assertions.assertNull(range);
    }

    @Test
    void testGetDecodeForParameterOutOfBounds() throws Exception {
        COSArray decodeValues = new COSArray();
        decodeValues.add(new COSInteger(0L, false)); // min value
        decodeValues.add(new COSInteger(10L, false)); // max value
        PDTriangleBasedShadingType instance = new PDShadingType4(new COSDictionary());
        instance.getCOSObject().setItem(COSName.DECODE, decodeValues);
        PDRange range = instance.getDecodeForParameter(1);
        Assertions.assertNull(range);
    }
}