package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.NullPointerException;

class PDRectlinearMeasureDictionary_setDistances_Test {

    // Test method 1: setDistancesWithNullArrayThrowsNPE
    // Scenario: Verify that calling setDistances with a null array throws a NullPointerException.
    // Covers branches: Branch 1
    @Test
    void setDistancesWithNullArrayThrowsNPE() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] distances = null;

        // Method calls & Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.setDistances(distances));
    }

    // Test method 2: setDistancesWithEmptyArray
    // Scenario: Verify that calling setDistances with an empty array completes without throwing an exception.
    // Covers branches: Branch 2
    @Test
    void setDistancesWithEmptyArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] distances = new PDNumberFormatDictionary[0];

        // Method calls & Assertions:
        Assertions.assertDoesNotThrow(() -> instance.setDistances(distances));
        // Note: Due to constraints, direct verification of the COSArray content set via getCOSObject().setItem()
        // is not possible as COSDictionary.getItem() is not an allowed method call.
        // Also, PDNumberFormatDictionary instances cannot be constructed, preventing tests with non-empty arrays.
    }
}