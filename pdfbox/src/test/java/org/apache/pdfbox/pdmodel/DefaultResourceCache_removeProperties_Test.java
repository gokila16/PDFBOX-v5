package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;
import java.lang.ref.SoftReference;
import java.util.Map;

// The DefaultResourceCache, COSObject, and PDPropertyList classes are assumed to be
// available on the classpath from the Apache PDFBox library.
// As per Rule 5, these production classes are not redefined here.

public class DefaultResourceCache_removeProperties_Test {

    @Test
    public void removePropertiesReturnsNullWhenCacheIsEmptyAndObjectKeyIsNull() throws Exception {
        // Setup: DefaultResourceCache instance = new DefaultResourceCache();
        //        COSObject indirect = new COSObject(/* COSBase */null);
        DefaultResourceCache instance = new DefaultResourceCache();
        // The comment /* COSBase */null indicates the constructor expects a COSBase,
        // but since COSBase is not imported and null is compatible with Object,
        // passing null directly is the correct interpretation under Rule 4.
        COSObject indirect = new COSObject(null);

        // Method calls: PDPropertyList result = instance.removeProperties(indirect);
        PDPropertyList result = instance.removeProperties(indirect);

        // Assertions: assertEquals(null, result);
        Assertions.assertEquals(null, result);
    }
}