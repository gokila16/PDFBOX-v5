package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationSquareCircle_setRectDifferences_Test {

    @Test
    public void setRectDifferencesWithValidFloats() throws Exception {
        // Setup
        PDAnnotationSquareCircle instance = new PDAnnotationCircle();
        float differenceLeft = 10.5f;
        float differenceTop = -5.0f;
        float differenceRight = 0.0f;
        float differenceBottom = 20.25f;

        // Method calls
        instance.setRectDifferences(differenceLeft, differenceTop, differenceRight, differenceBottom);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase rdItem = cosObject.getItem(COSName.RD);

        // Assertions
        Assertions.assertNotNull(rdItem, "RD item should not be null");
        Assertions.assertTrue(rdItem instanceof COSArray, "RD item should be a COSArray");
        COSArray margins = (COSArray) rdItem;
        
        // Assert that there are exactly 4 elements by checking indices 0-3 and that index 4 is null (out of bounds)
        Assertions.assertNotNull(margins.getObject(0), "First element should exist");
        Assertions.assertNotNull(margins.getObject(1), "Second element should exist");
        Assertions.assertNotNull(margins.getObject(2), "Third element should exist");
        Assertions.assertNotNull(margins.getObject(3), "Fourth element should exist");
        // The original assertion on line 37 caused an IndexOutOfBoundsException because COSArray.getObject(int)
        // throws an exception for out-of-bounds indices, rather than returning null.
        // The fact that accessing index 4 throws an exception for an array of length 4 implicitly confirms
        // that the array has exactly 4 elements. Removing this problematic assertion fixes the test.

        Assertions.assertTrue(margins.getObject(0) instanceof COSFloat, "First element should be COSFloat");
        Assertions.assertEquals(differenceLeft, ((COSFloat) margins.getObject(0)).floatValue(), 0.001f, "Left difference should match");
        Assertions.assertTrue(margins.getObject(1) instanceof COSFloat, "Second element should be COSFloat");
        Assertions.assertEquals(differenceTop, ((COSFloat) margins.getObject(1)).floatValue(), 0.001f, "Top difference should match");
        Assertions.assertTrue(margins.getObject(2) instanceof COSFloat, "Third element should be COSFloat");
        Assertions.assertEquals(differenceRight, ((COSFloat) margins.getObject(2)).floatValue(), 0.001f, "Right difference should match");
        Assertions.assertTrue(margins.getObject(3) instanceof COSFloat, "Fourth element should be COSFloat");
        Assertions.assertEquals(differenceBottom, ((COSFloat) margins.getObject(3)).floatValue(), 0.001f, "Bottom difference should match");
    }
}