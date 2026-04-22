package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDShadingType1_getDomain_Test
{
    @Test
    void getDomainWhenInitiallyNullAndDictionaryHasNoDomain() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDShadingType1 instance = new PDShadingType1(dictionary);

        // Method calls:
        COSArray result = instance.getDomain();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getDomainWhenInitiallyNullAndDictionaryHasDomain() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedDomain = new COSArray();
        expectedDomain.add(new COSFloat(0.0f));
        expectedDomain.add(new COSFloat(1.0f));
        expectedDomain.add(new COSFloat(0.0f));
        expectedDomain.add(new COSFloat(1.0f));
        dictionary.setItem(COSName.DOMAIN, expectedDomain);
        PDShadingType1 instance = new PDShadingType1(dictionary);

        // Method calls:
        COSArray result = instance.getDomain();

        // Assertions:
        assertNotNull(result);
        assertSame(expectedDomain, result);
    }

    @Test
    void getDomainWhenAlreadyCached() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray initialDomain = new COSArray();
        initialDomain.add(new COSFloat(0.0f));
        initialDomain.add(new COSFloat(1.0f));
        initialDomain.add(new COSFloat(0.0f));
        initialDomain.add(new COSFloat(1.0f));
        dictionary.setItem(COSName.DOMAIN, initialDomain);
        PDShadingType1 instance = new PDShadingType1(dictionary);
        COSArray firstCallResult = instance.getDomain(); // This call caches the domain

        // Method calls:
        COSArray secondCallResult = instance.getDomain();

        // Assertions:
        assertNotNull(secondCallResult);
        assertSame(firstCallResult, secondCallResult); // Ensure it's the same cached object
    }

    @Test
    void getDomainWhenConstructorDictionaryIsNull() throws Exception
    {
        // Setup:
        PDShadingType1 instance = new PDShadingType1((COSDictionary) null);

        // Method calls & Assertions:
        assertThrows(NullPointerException.class, () -> instance.getDomain());
    }
}