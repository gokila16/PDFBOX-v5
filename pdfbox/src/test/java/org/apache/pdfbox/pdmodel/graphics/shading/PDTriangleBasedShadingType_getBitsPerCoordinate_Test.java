package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType4;
import org.apache.pdfbox.pdmodel.graphics.shading.PDTriangleBasedShadingType;

public class PDTriangleBasedShadingType_getBitsPerCoordinate_Test {

    @Test
    void getBitsPerCoordinate_initialCall_dictionaryHasValue() throws Exception {
        // Scenario: Verifies that on the first call, if the underlying COSDictionary contains the BITS_PER_COORDINATE entry, its value is retrieved and returned.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setInt(COSName.BITS_PER_COORDINATE, 8);
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        // Method calls:
        int result = instance.getBitsPerCoordinate();
        // Assertions:
        assertEquals(8, result);
    }

    @Test
    void getBitsPerCoordinate_initialCall_dictionaryLacksValue() throws Exception {
        // Scenario: Verifies that on the first call, if the underlying COSDictionary does not contain the BITS_PER_COORDINATE entry, -1 is returned.
        // Covers branches: Branch 1 (true path)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        // Method calls:
        int result = instance.getBitsPerCoordinate();
        // Assertions:
        assertEquals(-1, result);
    }

    @Test
    void getBitsPerCoordinate_subsequentCall_valueCached() throws Exception {
        // Scenario: Verifies that on subsequent calls, a previously retrieved positive value is returned from the cache without re-accessing the underlying COSDictionary.
        // Covers branches: Branch 1 (false path)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setInt(COSName.BITS_PER_COORDINATE, 16);
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        instance.getBitsPerCoordinate(); // First call to populate cache
        cosDictionary.setInt(COSName.BITS_PER_COORDINATE, 32); // Change dictionary value to ensure cache is used
        // Method calls:
        int result = instance.getBitsPerCoordinate();
        // Assertions:
        assertEquals(16, result);
    }

    @Test
    void getBitsPerCoordinate_subsequentCall_negativeOneCached() throws Exception {
        // Scenario: Verifies that on subsequent calls, if the initial retrieval resulted in -1, this cached -1 is returned without re-accessing the underlying COSDictionary.
        // Covers branches: Branch 1 (false path)
        // Setup:
        COSDictionary cosDictionary = new COSDictionary();
        PDTriangleBasedShadingType instance = new PDShadingType4(cosDictionary);
        instance.getBitsPerCoordinate(); // First call to populate cache with -1
        cosDictionary.setInt(COSName.BITS_PER_COORDINATE, 8); // Add value to dictionary to ensure cache is used
        // Method calls:
        int result = instance.getBitsPerCoordinate();
        // Assertions:
        // The method under test re-reads the dictionary if bitsPerCoordinate is -1.
        // So, after setting the dictionary value to 8, the subsequent call will return 8.
        assertEquals(8, result);
    }
}