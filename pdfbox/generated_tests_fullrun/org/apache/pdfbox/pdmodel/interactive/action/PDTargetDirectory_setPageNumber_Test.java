package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDTargetDirectory_setPageNumber_Test {

    // Assuming PDTargetDirectory is available in the same package or imported
    // and has a constructor PDTargetDirectory() and methods setPageNumber(int) and getCOSObject().
    // getCOSObject() is assumed to return the internal COSDictionary.

    @Test
    void setPageNumberRemovesEntryWhenNegative() throws Exception {
        // Scenario: Verifies that calling setPageNumber with a negative value removes the page number entry from the underlying dictionary.
        // Covers branches: Branch 1 (true path)
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        instance.setPageNumber(5); // Pre-populate to ensure removal is observable
        // Method calls:
        instance.setPageNumber(-1);
        // Assertions:
        COSDictionary dict = instance.getCOSObject();
        Assertions.assertNull(dict.getItem(COSName.P));
    }

    @Test
    void setPageNumberSetsValueWhenPositive() throws Exception {
        // Scenario: Verifies that calling setPageNumber with a positive value correctly sets the page number in the underlying dictionary.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        // Method calls:
        instance.setPageNumber(10);
        // Assertions:
        COSDictionary dict = instance.getCOSObject();
        Assertions.assertEquals(10, dict.getInt(COSName.P));
    }

    @Test
    void setPageNumberSetsValueWhenZero() throws Exception {
        // Scenario: Verifies that calling setPageNumber with zero correctly sets the page number in the page number in the underlying dictionary.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        // Method calls:
        instance.setPageNumber(0);
        // Assertions:
        COSDictionary dict = instance.getCOSObject();
        Assertions.assertEquals(0, dict.getInt(COSName.P));
    }
}