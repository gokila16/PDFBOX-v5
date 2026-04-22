package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_getPattern_Test {

    @Test
    void getPatternReturnsPatternWhenPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        COSDictionary dictionary = null; // Create a valid COSDictionary if needed
        PDAbstractPattern pattern = PDAbstractPattern.create(dictionary, instance);
        instance.put(indirect, new SoftReference<>(pattern)); // Assuming a put method exists to add to the cache
        PDAbstractPattern result = instance.getPattern(indirect);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(pattern, result);
    }

    @Test
    void getPatternReturnsNullWhenNotPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        PDAbstractPattern result = instance.getPattern(indirect);
        Assertions.assertNull(result);
    }

    @Test
    void getPatternThrowsNullPointerExceptionWhenIndirectIsNull() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getPattern(null));
    }
}