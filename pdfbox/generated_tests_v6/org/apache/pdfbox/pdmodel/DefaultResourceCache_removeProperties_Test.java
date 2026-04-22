package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_removeProperties_Test {

    @Test
    void removePropertiesHappyPath() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        PDPropertyList propertyList = PDPropertyList.create((COSDictionary) null);
        instance.properties.put(indirect, new SoftReference<>(propertyList));
        
        instance.removeProperties(indirect);
        
        Assertions.assertNull(instance.properties.get(indirect));
    }

    @Test
    void removePropertiesMaxRemovalsReached() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        // Set max removals to 1 for this test
        instance.removeProperties(indirect);
        
        PDPropertyList propertyList = PDPropertyList.create((COSDictionary) null);
        instance.properties.put(indirect, new SoftReference<>(propertyList));
        
        instance.removeProperties(indirect);
        
        Assertions.assertTrue(instance.stableProperties.contains(indirect.getObject().hashCode()));
    }

    @Test
    void removePropertiesNullInput() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeProperties((COSObject) null));
    }
}