package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSBase;

public class PDPageFitRectangleDestination_setLeft_Test
{
    @Test
    void testSetLeftWithNegativeOne() throws Exception
    {
        // Setup:
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int x = -1;

        // Method calls:
        instance.setLeft(x);

        // Assertions:
        // The internal COSArray field at index 2 should be null.
        COSArray cosArray = instance.getCOSObject(); // Use getCOSObject() as getCOSArray() is not public
        COSBase baseAtIndex2 = cosArray.get(2);
        Assertions.assertNotNull(baseAtIndex2, "Element at index 2 should not be null (COSNull.NULL expected)");
        Assertions.assertTrue(baseAtIndex2 instanceof COSNull, "Element at index 2 should be COSNull");
    }

    @Test
    void testSetLeftWithZero() throws Exception
    {
        // Setup:
        PDPageFitRectangleDestination instance = new PDPageFitRectangleDestination();
        int x = 0;

        // Method calls:
        instance.setLeft(x);

        // Assertions:
        // The internal COSArray field at index 2 should be the integer 0.
        COSArray cosArray = instance.getCOSObject(); // Use getCOSObject() as getCOSArray() is not public
        Assertions.assertEquals(0, cosArray.getInt(2), "Element at index 2 should be the integer 0");
    }
}