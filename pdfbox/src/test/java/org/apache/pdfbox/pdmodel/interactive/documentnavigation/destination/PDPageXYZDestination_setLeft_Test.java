package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;

public class PDPageXYZDestination_setLeft_Test {

    @Test
    void setLeftWithNegativeOne() throws Exception {
        // Setup:
        PDPageXYZDestination instance = new PDPageXYZDestination();
        // Method calls:
        instance.setLeft(-1);
        // Assertions:
        COSArray array = instance.getCOSArray();
        COSBase value = array.get(2);
        assertNull(value);
    }

    @Test
    void setLeftWithPositiveValue() throws Exception {
        // Setup:
        PDPageXYZDestination instance = new PDPageXYZDestination();
        // Method calls:
        instance.setLeft(100);
        // Assertions:
        COSArray array = instance.getCOSArray();
        int value = array.getInt(2);
        assertEquals(100, value);
    }

    @Test
    void setLeftWithZero() throws Exception {
        // Setup:
        PDPageXYZDestination instance = new PDPageXYZDestination();
        // Method calls:
        instance.setLeft(0);
        // Assertions:
        COSArray array = instance.getCOSArray();
        int value = array.getInt(2);
        assertEquals(0, value);
    }
}