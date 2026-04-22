package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDShadingType2_getDomain_Test {

    // Assuming PDShadingType2 has a constructor PDShadingType2(COSDictionary)
    // and internally uses getCOSObject().getCOSArray(COSName.DOMAIN) to retrieve the domain.
    // For the purpose of this test, we don't need to mock or implement PDShadingType2,
    // as we are testing its public behavior based on the COSDictionary provided.

    @Test
    public void getDomainReturnsCOSArrayWhenPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedArray = new COSArray();
        dictionary.setItem(COSName.DOMAIN, expectedArray);
        PDShadingType2 instance = new PDShadingType2(dictionary);

        // Method calls:
        COSArray result = instance.getDomain();

        // Assertions:
        Assertions.assertSame(expectedArray, result);
    }

    @Test
    public void getDomainReturnsNullWhenNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDShadingType2 instance = new PDShadingType2(dictionary);

        // Method calls:
        COSArray result = instance.getDomain();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getDomainReturnsCachedValueOnSecondCall() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray initialArray = new COSArray();
        dictionary.setItem(COSName.DOMAIN, initialArray);
        PDShadingType2 instance = new PDShadingType2(dictionary);

        // Method calls:
        COSArray firstResult = instance.getDomain();
        COSArray secondResult = instance.getDomain();

        // Assertions:
        Assertions.assertSame(initialArray, firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }
}