package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.state.PDSoftMask;

class PDSoftMask_getSubType_Test {

    @Test
    void getSubTypeReturnsAlphaWhenSIsAlpha() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.S, COSName.ALPHA);
        PDSoftMask instance = new PDSoftMask(dictionary);
        COSName result = instance.getSubType();
        Assertions.assertSame(COSName.ALPHA, result);
    }

    @Test
    void getSubTypeReturnsLuminosityWhenSIsLuminosity() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.S, COSName.LUMINOSITY);
        PDSoftMask instance = new PDSoftMask(dictionary);
        COSName result = instance.getSubType();
        Assertions.assertSame(COSName.LUMINOSITY, result);
    }

    @Test
    void getSubTypeReturnsNullWhenSIsNotPresent() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDSoftMask instance = new PDSoftMask(dictionary);
        COSName result = instance.getSubType();
        Assertions.assertNull(result);
    }

    @Test
    void getSubTypeIsCachedAfterFirstCall() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setItem(COSName.S, COSName.ALPHA);
        PDSoftMask instance = new PDSoftMask(dictionary);
        COSName firstResult = instance.getSubType();
        dictionary.removeItem(COSName.S); // Modify the underlying dictionary
        COSName secondResult = instance.getSubType();
        Assertions.assertSame(COSName.ALPHA, firstResult);
        Assertions.assertSame(COSName.ALPHA, secondResult); // Should still be ALPHA due to caching
    }
}