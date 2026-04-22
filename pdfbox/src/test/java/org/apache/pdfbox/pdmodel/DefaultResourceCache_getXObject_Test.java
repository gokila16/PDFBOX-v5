package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;

public class DefaultResourceCache_getXObject_Test {

    @Test
    public void getXObjectReturnsNullWhenNotFound() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((/* COSBase */null));

        // Method calls:
        PDXObject result = instance.getXObject(indirect);

        // Assertions:
        Assertions.assertEquals(null, result);
    }
}