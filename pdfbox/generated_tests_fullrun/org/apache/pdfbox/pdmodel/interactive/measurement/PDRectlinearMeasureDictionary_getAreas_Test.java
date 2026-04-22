package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDRectlinearMeasureDictionary_getAreas_Test {

    // Assuming PDRectlinearMeasureDictionary and PDNumberFormatDictionary are available
    // and PDRectlinearMeasureDictionary has a constructor that accepts a COSDictionary
    // and PDNumberFormatDictionary can be instantiated from a COSDictionary.

    @Test
    void getAreasReturnsNullWhenCOSArrayAIsNull() throws Exception {
        // Scenario: Verifies that getAreas() returns null when the underlying COSDictionary does not contain COSName.A, or COSName.A maps to null.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        COSDictionary cosDictionaryForReceiver = new COSDictionary();
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary(cosDictionaryForReceiver);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getAreas();
        // Assertions:
        assertNull(result);
    }

    @Test
    void getAreasReturnsEmptyArrayWhenCOSArrayAIsEmpty() throws Exception {
        // Scenario: Verifies that getAreas() returns an empty array when COSName.A maps to an empty COSArray.
        // Covers branches: Branch 1 (taken path), Branch 2 (not-taken path)
        // Setup:
        COSDictionary cosDictionaryForReceiver = new COSDictionary();
        COSArray emptyCosArray = new COSArray();
        cosDictionaryForReceiver.setItem(COSName.A, emptyCosArray);
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary(cosDictionaryForReceiver);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getAreas();
        // Assertions:
        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    void getAreasReturnsArrayWithOneElement() throws Exception {
        // Scenario: Verifies that getAreas() returns an array with one PDNumberFormatDictionary when COSName.A maps to a COSArray containing one COSDictionary.
        // Covers branches: Branch 1 (taken path), Branch 2 (taken path)
        // Setup:
        COSDictionary cosDictionaryForReceiver = new COSDictionary();
        COSArray cosArrayWithOneDict = new COSArray();
        COSDictionary innerDict = new COSDictionary();
        cosArrayWithOneDict.add(innerDict);
        cosDictionaryForReceiver.setItem(COSName.A, cosArrayWithOneDict);
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary(cosDictionaryForReceiver);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getAreas();
        // Assertions:
        assertNotNull(result);
        assertEquals(1, result.length);
        assertNotNull(result[0]);
        assertTrue(result[0] instanceof PDNumberFormatDictionary);
    }

    @Test
    void getAreasReturnsArrayWithMultipleElements() throws Exception {
        // Scenario: Verifies that getAreas() returns an array with multiple PDNumberFormatDictionary objects when COSName.A maps to a COSArray containing multiple COSDictionary objects.
        // Covers branches: Branch 1 (taken path), Branch 2 (taken path)
        // Setup:
        COSDictionary cosDictionaryForReceiver = new COSDictionary();
        COSArray cosArrayWithMultipleDicts = new COSArray();
        COSDictionary innerDict1 = new COSDictionary();
        COSDictionary innerDict2 = new COSDictionary();
        cosArrayWithMultipleDicts.add(innerDict1);
        cosArrayWithMultipleDicts.add(innerDict2);
        cosDictionaryForReceiver.setItem(COSName.A, cosArrayWithMultipleDicts);
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary(cosDictionaryForReceiver);
        // Method calls:
        PDNumberFormatDictionary[] result = instance.getAreas();
        // Assertions:
        assertNotNull(result);
        assertEquals(2, result.length);
        assertNotNull(result[0]);
        assertTrue(result[0] instanceof PDNumberFormatDictionary);
        assertNotNull(result[1]);
        assertTrue(result[1] instanceof PDNumberFormatDictionary);
    }
}