package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.function.Executable;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.util.Arrays;
import java.util.List;

public class PDShadingType2_getDomain_Test {

    @Test
    void getDomainReturnsArrayWhenPresentInDictionary() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedDomain = COSArray.ofCOSIntegers(Arrays.asList(0, 1));
        dictionary.setItem(COSName.DOMAIN, expectedDomain);
        PDShadingType2 instance = new PDShadingType2(dictionary);

        COSArray result = instance.getDomain();

        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedDomain, result);
    }

    @Test
    void getDomainReturnsNullWhenNotPresentInDictionary() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDShadingType2 instance = new PDShadingType2(dictionary);

        COSArray result = instance.getDomain();

        Assertions.assertNull(result);
    }

    @Test
    void getDomainCachesResultOnSubsequentCalls() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedDomain = COSArray.ofCOSIntegers(Arrays.asList(0, 1));
        dictionary.setItem(COSName.DOMAIN, expectedDomain);
        PDShadingType2 instance = new PDShadingType2(dictionary);

        COSArray firstResult = instance.getDomain();
        COSArray secondResult = instance.getDomain();

        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(expectedDomain, firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult);
    }

    @Test
    void getDomainThrowsNPEWhenInternalDictionaryIsNull() throws Exception {
        PDShadingType2 instance = new PDShadingType2((COSDictionary) null);

        Executable executable = () -> instance.getDomain();

        Assertions.assertThrows(NullPointerException.class, executable);
    }
}