package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDShadingType1_getDomain_Test {

    @Test
    public void testGetDomainReturnsValidCOSArray() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(cosDictionary);
        COSArray domainArray = instance.getDomain();
        Assertions.assertNotNull(domainArray);
    }

    @Test
    public void testGetDomainReturnsCachedValue() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(cosDictionary);
        COSArray initialDomainArray = instance.getDomain();
        COSArray cachedDomainArray = instance.getDomain();
        Assertions.assertSame(initialDomainArray, cachedDomainArray);
    }

    @Test
    public void testGetDomainReturnsDefaultWhenNull() throws Exception {
        COSDictionary cosDictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(cosDictionary);
        // TODO: Set up the instance to ensure domain is null
        COSArray domainArray = instance.getDomain();
        Assertions.assertArrayEquals(new float[]{0.0f, 1.0f, 0.0f, 1.0f}, domainArray.toFloatArray());
    }
}