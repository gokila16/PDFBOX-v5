package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.DefaultResourceCache;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DefaultResourceCache_getXObject_Test {

    @Test
    void getXObject_notFoundInCache_returnsNull() throws Exception {
        // Setup
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(null);

        // Method calls
        PDXObject result = instance.getXObject(indirect);

        // Assertions
        Assertions.assertNull(result);
    }
}