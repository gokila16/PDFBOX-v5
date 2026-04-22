package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_removeXObject_Test {

    @Test
    void removeXObject_happyPath() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(); // Corrected constructor usage
        PDXObject result = instance.removeXObject(indirect);
        Assertions.assertNotNull(result);
    }

    @Test
    void removeXObject_edgeCase_stableXObjectContainsKey() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(); // Corrected constructor usage
        Long objectKey = 1L; // Assuming a valid object key
        instance.stableXObject.add(objectKey);
        PDXObject result = instance.removeXObject(indirect);
        Assertions.assertNull(result);
    }

    @Test
    void removeXObject_expectedException_nullInput() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        Assertions.assertThrows(NullPointerException.class, () -> instance.removeXObject((COSObject) null));
    }
}