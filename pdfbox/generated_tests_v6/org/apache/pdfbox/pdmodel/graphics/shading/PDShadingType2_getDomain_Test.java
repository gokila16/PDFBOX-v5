package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShadingType2_getDomain_Test {

    @Test
    public void happyPathGetDomain() throws Exception {
        PDShadingType2 instance = new PDShadingType2((COSDictionary) null);
        COSArray domainArray = new COSArray();
        // TODO: Add elements to domainArray as needed
        instance.getCOSObject().setFloatArray(domainArray.toFloatArray());
        COSArray result = instance.getDomain();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(domainArray, result);
    }

    @Test
    public void nullDomainReturnsDefault() throws Exception {
        PDShadingType2 instance = new PDShadingType2((COSDictionary) null);
        COSArray result = instance.getDomain();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new float[] { 0, 1 }, result.toFloatArray());
    }

    @Test
    public void getDomainThrowsNullPointerException() throws Exception {
        PDShadingType2 instance = new PDShadingType2((COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getDomain());
    }
}