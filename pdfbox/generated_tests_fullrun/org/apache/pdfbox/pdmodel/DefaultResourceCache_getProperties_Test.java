package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNull;

public class DefaultResourceCache_getProperties_Test {

    @Test
    void getProperties_cacheMiss_returnsNull() throws Exception {
        // Setup:
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject(null);

        // Method calls:
        PDPropertyList result = instance.getProperties(indirect);

        // Assertions:
        assertNull(result);
    }
}