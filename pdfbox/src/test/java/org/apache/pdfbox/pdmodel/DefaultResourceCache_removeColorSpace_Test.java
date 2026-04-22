package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import java.lang.ref.SoftReference;

public class DefaultResourceCache_removeColorSpace_Test {

    @Test
    void removeColorSpaceWhenColorSpaceIsNotPresent() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(null);

        // Method calls:
        PDColorSpace result = instance.removeColorSpace(indirect);

        // Assertions:
        Assertions.assertEquals(null, result);
    }
}