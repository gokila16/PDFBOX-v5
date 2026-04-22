package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*; // Corrected: Added static import for assertions
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.action.PDTargetDirectory; // Corrected: Changed package for PDTargetDirectory

public class PDTargetDirectory_setAnnotationIndex_Test {

    @Test
    void setAnnotationIndexRemovesEntryWhenIndexIsNegative() throws Exception {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        COSDictionary dict = instance.getCOSObject();
        dict.setInt(COSName.A, 10);
        int index = -1;

        // Method calls:
        instance.setAnnotationIndex(index);

        // Assertions:
        assertNull(dict.getItem(COSName.A));
    }

    @Test
    void setAnnotationIndexSetsEntryWhenIndexIsNonNegative() throws Exception {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        COSDictionary dict = instance.getCOSObject();
        int index = 5;

        // Method calls:
        instance.setAnnotationIndex(index);

        // Assertions:
        assertEquals(index, dict.getInt(COSName.A));
    }
}