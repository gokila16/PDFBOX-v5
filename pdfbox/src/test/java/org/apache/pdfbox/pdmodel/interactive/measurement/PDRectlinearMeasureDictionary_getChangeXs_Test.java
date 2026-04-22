package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class PDRectlinearMeasureDictionary_getChangeXs_Test {

    @Test
    public void getChangeXsReturnsNullWhenXEntryIsMissing() throws Exception {
        // Scenario: Verifies that the method returns null when the underlying dictionary does not contain an entry for COSName.X.
        // Covers branches: Branch 1 (x is null), Branch 2 (x is null)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assuming a newly constructed PDRectlinearMeasureDictionary has an empty internal COSDictionary,
        // or one that does not contain COSName.X, leading to getCOSArray(COSName.X) returning null.
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getChangeXs();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getChangeXsReturnsEmptyArrayWhenXEntryIsEmptyArray() throws Exception {
        // Scenario: Verifies that the method returns an empty array when COSName.X maps to an empty COSArray.
        // Covers branches: Branch 1 (x is a COSArray), Branch 2 (x is not null), Branch 3 (loop does not execute)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray emptyArray = new COSArray();
        instance.setItem(COSName.X, emptyArray); // Assuming PDRectlinearMeasureDictionary extends COSDictionary
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getChangeXs();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getChangeXsReturnsPopulatedArrayWhenXEntryHasValidDictionaries() throws Exception {
        // Scenario: Verifies that the method correctly processes a COSArray containing valid COSDictionary objects and returns a populated array of PDNumberFormatDictionary.
        // Covers branches: Branch 1 (x is a COSArray), Branch 2 (x is not null), Branch 3 (loop executes), Branch 4 (cast succeeds)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray xArray = new COSArray();
        COSDictionary innerDict1 = new COSDictionary();
        COSDictionary innerDict2 = new COSDictionary();
        xArray.add(innerDict1);
        xArray.add(innerDict2);
        instance.setItem(COSName.X, xArray); // Assuming PDRectlinearMeasureDictionary extends COSDictionary
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getChangeXs();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertTrue(result[0] instanceof PDNumberFormatDictionary);
        Assertions.assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }

    @Test
    public void getChangeXsThrowsClassCastExceptionWhenXEntryHasNonDictionaryElements() throws Exception {
        // Scenario: Verifies that a ClassCastException is thrown when the COSArray for COSName.X contains elements that are not COSDictionary objects.
        // Covers branches: Branch 1 (x is a COSArray), Branch 2 (x is not null), Branch 3 (loop executes), Branch 4 (cast fails)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSArray xArray = new COSArray();
        COSDictionary innerDict1 = new COSDictionary();
        COSName nonDictElement = COSName.X; // COSName is a COSBase but not a COSDictionary
        xArray.add(innerDict1);
        xArray.add(nonDictElement);
        instance.setItem(COSName.X, xArray); // Assuming PDRectlinearMeasureDictionary extends COSDictionary
        // Method calls:
        Executable executable = () -> instance.getChangeXs();
        // Assertions:
        Assertions.assertThrows(ClassCastException.class, executable);
    }
}