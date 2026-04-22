package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDRectlinearMeasureDictionary_getLineSloaps_Test {

    @Test
    void getLineSloapsReturnsNullWhenCOSArraySIsNull() throws Exception {
        // Scenario: Verifies that the method returns null when the internal COSDictionary does not contain an entry for COSName.S, leading getCOSArray(COSName.S) to return null.
        // Covers branches: Branch 1 (false)
        // Setup:
        org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary instance = new org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        internalDict.removeItem(COSName.S); // Ensure COSName.S is not present, so getCOSArray returns null
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary[] result = instance.getLineSloaps();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getLineSloapsReturnsEmptyArrayWhenCOSArrayIsEmpty() throws Exception {
        // Scenario: Verifies that the method returns an empty PDNumberFormatDictionary array when the internal COSDictionary maps COSName.S to an empty COSArray.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary instance = new org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray emptyArray = new COSArray();
        internalDict.setItem(COSName.S, emptyArray);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary[] result = instance.getLineSloaps();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    void getLineSloapsReturnsArrayWithMultipleElements() throws Exception {
        // Scenario: Verifies that the method correctly processes a COSArray containing multiple COSDictionary objects and returns a corresponding array of PDNumberFormatDictionary objects.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary instance = new org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray sArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        sArray.add(dict1);
        sArray.add(dict2);
        internalDict.setItem(COSName.S, sArray);
        // Method calls:
        org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary[] result = instance.getLineSloaps();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertNotNull(result[0]);
        Assertions.assertTrue(result[0] instanceof org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary);
        Assertions.assertNotNull(result[1]);
        Assertions.assertTrue(result[1] instanceof org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary);
    }
}