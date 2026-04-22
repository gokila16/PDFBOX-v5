package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDTargetDirectory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDTargetDirectory_setPageNumber_Test {

    @Test
    void setPageNumberRemovesItemWhenNegative() throws Exception {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        COSDictionary cosDictionary = (COSDictionary) instance.getCOSObject();
        cosDictionary.setInt(COSName.P, 10);
        int pageNumber = -1;

        // Method calls:
        instance.setPageNumber(pageNumber);

        // Assertions:
        Assertions.assertFalse(cosDictionary.containsKey(COSName.P));
    }

    @Test
    void setPageNumberSetsValueWhenNonNegative() throws Exception {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        COSDictionary cosDictionary = (COSDictionary) instance.getCOSObject();
        int pageNumber = 0;

        // Method calls:
        instance.setPageNumber(pageNumber);

        // Assertions:
        Assertions.assertTrue(cosDictionary.containsKey(COSName.P));
        Assertions.assertEquals(pageNumber, cosDictionary.getInt(COSName.P));
    }
}