package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class DefaultResourceCache_getColorSpace_Test {

    @Test
    public void getColorSpace_cacheMiss_returnsNull() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((org.apache.pdfbox.cos.COSBase)null); // Cast null to COSBase

        // Method calls:
        PDColorSpace result = instance.getColorSpace(indirect);

        // Assertions:
        Assertions.assertNull(result);
    }
}