package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DefaultResourceCache_removeProperties_Test {

    @Test
    public void removeProperties_objectNotFoundAndCacheDisabled() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(/* COSBase */null);
        // The internal 'properties' map of 'instance' is empty by default.

        // Method calls:
        PDPropertyList result = instance.removeProperties(indirect);

        // Assertions:
        Assertions.assertNull(result, "The method should return null when the object is not found and stable cache is disabled.");
    }
}