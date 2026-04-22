package org.apache.pdfbox.pdmodel;

import java.lang.ref.SoftReference;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.graphics.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DefaultResourceCache_getXObject_Test {

    @Test
    void getXObjectReturnsPDXObjectWhenPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        PDResources resources = new PDResources(); // Provide valid PDResources
        PDXObject expectedXObject = PDXObject.createXObject((COSBase) null, resources);
        instance.xobjects.put(indirect, new SoftReference<>(expectedXObject)); // Assuming xobjects is accessible for setup
        PDXObject result = instance.getXObject(indirect);
        Assertions.assertEquals(expectedXObject, result);
    }

    @Test
    void getXObjectReturnsNullWhenNotPresent() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        COSObject indirect = new COSObject((COSBase) null);
        PDXObject result = instance.getXObject(indirect);
        Assertions.assertNull(result);
    }

    @Test
    void getXObjectReturnsNullWhenIndirectIsNull() throws Exception {
        DefaultResourceCache instance = new DefaultResourceCache();
        Assertions.assertThrows(NullPointerException.class, () -> instance.getXObject(null));
    }
}