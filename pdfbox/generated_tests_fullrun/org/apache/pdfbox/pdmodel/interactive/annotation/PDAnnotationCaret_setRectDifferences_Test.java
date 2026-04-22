package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;

public class PDAnnotationCaret_setRectDifferences_Test {

    @Test
    void setRectDifferences_validFloats_storesCorrectly() throws Exception {
        // Setup:
        PDAnnotationCaret instance = new PDAnnotationCaret();
        float differenceLeft = 1.5f;
        float differenceTop = 2.0f;
        float differenceRight = -3.5f;
        float differenceBottom = 4.0f;

        // Method calls:
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);

        // Assertions:
        COSDictionary dictionary = instance.getCOSObject();
        COSBase rdEntry = dictionary.getItem(COSName.RD);
        Assertions.assertNotNull(rdEntry);
        Assertions.assertTrue(rdEntry instanceof COSArray);
        COSArray margins = (COSArray) rdEntry;
        
        COSBase object0 = margins.getObject(0);
        Assertions.assertNotNull(object0);
        Assertions.assertTrue(object0 instanceof COSFloat);
        COSFloat float0 = (COSFloat) object0;
        Assertions.assertEquals(differenceLeft, float0.floatValue(), 0.001f);
        
        COSBase object1 = margins.getObject(1);
        Assertions.assertNotNull(object1);
        Assertions.assertTrue(object1 instanceof COSFloat);
        COSFloat float1 = (COSFloat) object1;
        Assertions.assertEquals(differenceTop, float1.floatValue(), 0.001f);
        
        COSBase object2 = margins.getObject(2);
        Assertions.assertNotNull(object2);
        Assertions.assertTrue(object2 instanceof COSFloat);
        COSFloat float2 = (COSFloat) object2;
        Assertions.assertEquals(differenceRight, float2.floatValue(), 0.001f);
        
        COSBase object3 = margins.getObject(3);
        Assertions.assertNotNull(object3);
        Assertions.assertTrue(object3 instanceof COSFloat);
        COSFloat float3 = (COSFloat) object3;
        Assertions.assertEquals(differenceBottom, float3.floatValue(), 0.001f);
        
        // Verify that no more than 4 elements are present by asserting that accessing index 4 throws an IndexOutOfBoundsException
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> margins.getObject(4));
    }
}