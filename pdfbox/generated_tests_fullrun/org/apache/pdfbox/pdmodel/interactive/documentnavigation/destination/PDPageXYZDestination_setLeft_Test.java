package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;

public class PDPageXYZDestination_setLeft_Test {

    @Test
    void setLeft_xIsNegativeOne_setsNullAtIndexTwo() throws Exception {
        // Setup: PDPageXYZDestination instance = new PDPageXYZDestination();
        PDPageXYZDestination instance = new PDPageXYZDestination();

        // Method calls: instance.setLeft(-1);
        instance.setLeft(-1);

        // Assertions:
        COSArray cosArray = (COSArray) instance.getCOSObject();
        assertEquals(5, cosArray.size());
        assertNull(cosArray.getObject(2));
        assertEquals(-1, cosArray.getInt(2));
    }

    @Test
    void setLeft_xIsZero_setsZeroAtIndexTwo() throws Exception {
        // Setup: PDPageXYZDestination instance = new PDPageXYZDestination();
        PDPageXYZDestination instance = new PDPageXYZDestination();

        // Method calls: instance.setLeft(0);
        instance.setLeft(0);

        // Assertions:
        COSArray cosArray = (COSArray) instance.getCOSObject();
        assertEquals(5, cosArray.size());
        assertNotNull(cosArray.getObject(2));
        assertTrue(cosArray.getObject(2) instanceof COSNumber);
        assertEquals(0, cosArray.getInt(2));
    }

    @Test
    void setLeft_xIsPositive_setsValueAtIndexTwo() throws Exception {
        // Setup: PDPageXYZDestination instance = new PDPageXYZDestination();
        PDPageXYZDestination instance = new PDPageXYZDestination();

        // Method calls: instance.setLeft(100);
        instance.setLeft(100);

        // Assertions:
        COSArray cosArray = (COSArray) instance.getCOSObject();
        assertEquals(5, cosArray.size());
        assertNotNull(cosArray.getObject(2));
        assertTrue(cosArray.getObject(2) instanceof COSNumber);
        assertEquals(100, cosArray.getInt(2));
    }

    @Test
    void setLeft_xIsNegativeOtherThanOne_setsValueAtIndexTwo() throws Exception {
        // Setup: PDPageXYZDestination instance = new PDPageXYZDestination();
        PDPageXYZDestination instance = new PDPageXYZDestination();

        // Method calls: instance.setLeft(-5);
        instance.setLeft(-5);

        // Assertions:
        COSArray cosArray = (COSArray) instance.getCOSObject();
        assertEquals(5, cosArray.size());
        assertNotNull(cosArray.getObject(2));
        assertTrue(cosArray.getObject(2) instanceof COSNumber);
        assertEquals(-5, cosArray.getInt(2));
    }
}