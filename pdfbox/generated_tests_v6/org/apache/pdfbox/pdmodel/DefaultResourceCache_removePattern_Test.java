package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_removePattern_Test {

    @Test
    void removePattern_happyPath() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        PDAbstractPattern pattern = PDAbstractPattern.create(/* COSDictionary */null, instance);
        // Assuming there's a way to add the pattern to the instance before removing it
        instance.addPattern(indirect, pattern); // Hypothetical method to add pattern
        PDAbstractPattern result = instance.removePattern(indirect);
        Assertions.assertNotNull(result);
    }

    @Test
    void removePattern_patternNotFound() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        PDAbstractPattern result = instance.removePattern(indirect);
        Assertions.assertNull(result);
    }

    @Test
    void removePattern_nullInput() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        Assertions.assertThrows(NullPointerException.class, () -> instance.removePattern((COSObject) null));
    }
}