package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShading;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_getShading_Test {

    @Test
    void getShadingReturnsShadingWhenPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        COSDictionary shadingDictionary = new COSDictionary(); // Provide a valid COSDictionary
        PDShading shading = PDShading.create(shadingDictionary);
        instance.shadings.put(indirect, new SoftReference<>(shading)); // Assuming shadings is accessible for setup
        
        PDShading result = instance.getShading(indirect);
        
        Assertions.assertNotNull(result);
        Assertions.assertEquals(shading, result);
    }

    @Test
    void getShadingReturnsNullWhenNotPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        
        PDShading result = instance.getShading(indirect);
        
        Assertions.assertNull(result);
    }

    @Test
    void getShadingThrowsNullPointerExceptionWhenIndirectIsNull() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        
        Assertions.assertThrows(NullPointerException.class, () -> instance.getShading(null));
    }
}