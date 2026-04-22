package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;

public class DefaultResourceCache_getPattern_Test {

    @Test
    void getPatternReturnsNullWhenNotFound() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);

        // Method calls:
        PDAbstractPattern result = instance.getPattern(indirect);

        // Assertions:
        Assertions.assertEquals(null, result);
    }

    @Test
    void getPatternReturnsNullWhenSoftReferenceIsNull() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        // Since PDAbstractPattern cannot be constructed due to missing COSDictionary construction,
        // we put a null PDAbstractPattern into the cache. This ensures patterns.get(indirect)
        // returns a non-null SoftReference, but pattern.get() will return null.
        instance.putPattern(indirect, (PDAbstractPattern) null);

        // Method calls:
        PDAbstractPattern result = instance.getPattern(indirect);

        // Assertions:
        Assertions.assertEquals(null, result);
    }
}