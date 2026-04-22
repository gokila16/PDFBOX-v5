package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary; // Corrected package
import org.apache.pdfbox.pdmodel.interactive.measurement.PDRectlinearMeasureDictionary; // Corrected package

public class PDRectlinearMeasureDictionary_getDistances_Test {

    @Test
    public void getDistancesReturnsNullWhenCOSArrayDIsNull() throws Exception {
        // Scenario: Verify that getDistances returns null when the internal COSDictionary does not contain an entry for COSName.D.
        // Covers branches: Branch 1 (false)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        // Assuming getCOSObject() returns the internal COSDictionary, and it's initially empty or does not contain COSName.D
        // No explicit setItem for COSName.D is needed, as its absence will result in getCOSArray(COSName.D) returning null.
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getDistances();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getDistancesReturnsEmptyArrayWhenCOSArrayDIsEmpty() throws Exception {
        // Scenario: Verify that getDistances returns an empty PDNumberFormatDictionary array when the internal COSArray for COSName.D is empty.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject(); // Assuming getCOSObject() is public and returns the internal dictionary
        COSArray emptyCOSArray = new COSArray();
        internalDict.setItem(COSName.D, emptyCOSArray);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getDistances();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getDistancesReturnsArrayWithOneElementWhenCOSArrayDHasOneValidDictionary() throws Exception {
        // Scenario: Verify that getDistances returns an array with one PDNumberFormatDictionary when the internal COSArray for COSName.D contains one valid COSDictionary.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray cosArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        cosArray.add(dict1);
        internalDict.setItem(COSName.D, cosArray);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getDistances();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.length);
        Assertions.assertNotNull(result[0]);
        // Further assertions could check properties of result[0] if PDNumberFormatDictionary had public getters for its internal dictionary or properties.
    }

    @Test
    public void getDistancesReturnsArrayWithMultipleElementsWhenCOSArrayDHasMultipleValidDictionaries() throws Exception {
        // Scenario: Verify that getDistances returns an array with multiple PDNumberFormatDictionary objects when the internal COSArray for COSName.D contains multiple valid COSDictionary objects.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray cosArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSDictionary dict2 = new COSDictionary();
        COSDictionary dict3 = new COSDictionary();
        cosArray.add(dict1);
        cosArray.add(dict2);
        cosArray.add(dict3);
        internalDict.setItem(COSName.D, cosArray);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getDistances();
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertNotNull(result[0]);
        Assertions.assertNotNull(result[1]);
        Assertions.assertNotNull(result[2]);
    }

    @Test
    public void getDistancesThrowsClassCastExceptionWhenCOSArrayDContainsNonDictionaryObject() throws Exception {
        // Scenario: Verify that getDistances throws a ClassCastException when the internal COSArray for COSName.D contains an object that is not a COSDictionary.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (false)
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        COSDictionary internalDict = instance.getCOSObject();
        COSArray cosArray = new COSArray();
        COSDictionary dict1 = new COSDictionary();
        COSName nonDictionaryObject = COSName.D; // Using COSName as a non-COSDictionary COSBase object
        cosArray.add(dict1);
        cosArray.add(nonDictionaryObject);
        internalDict.setItem(COSName.D, cosArray);
        // Method calls:
        Assertions.assertThrows(ClassCastException.class, () -> {
            instance.getDistances();
        });
        // Assertions:
        // The assertion is part of the method call using assertThrows.
    }
}