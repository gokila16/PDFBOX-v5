package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.assertEquals; // Added static import for assertEquals
import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;

class DefaultResourceCache_removeShading_Test {

    @Test
    void removeShadingReturnsNullWhenKeyIsNullAndShadingMapIsEmpty() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((org.apache.pdfbox.cos.COSBase)null);
        
        PDShading result = instance.removeShading(indirect);
        
        assertEquals(null, result);
    }
}