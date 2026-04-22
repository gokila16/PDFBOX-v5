package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;

public class DefaultResourceCache_getShading_Test {

    @Test
    public void getShading_notFoundInCache_returnsNull() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        
        // Method calls:
        PDShading result = instance.getShading(indirect);
        
        // Assertions:
        Assertions.assertNull(result);
    }
}