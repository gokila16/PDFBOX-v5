package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType4;
import org.apache.pdfbox.pdmodel.graphics.shading.PDTriangleBasedShadingType;

public class PDTriangleBasedShadingType_getBitsPerCoordinate_Test {

    @Test
    public void getBitsPerCoordinate_initialCall_valueInDictionary() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setInt(COSName.BITS_PER_COORDINATE, 8);
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);

        // Method calls:
        int result = instance.getBitsPerCoordinate();

        // Assertions:
        Assertions.assertEquals(8, result);
    }

    @Test
    public void getBitsPerCoordinate_initialCall_noValueInDictionary() throws Exception {
        // Scenario: Verifies that the method returns -1 when bits per coordinate is not specified in the COS dictionary.
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);

        // Method calls:
        int result = instance.getBitsPerCoordinate();

        // Assertions:
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void getBitsPerCoordinate_subsequentCall_valueAlreadyCached() throws Exception {
        // Scenario: Verifies that the method returns the cached bits per coordinate on subsequent calls without re-accessing the dictionary.
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setInt(COSName.BITS_PER_COORDINATE, 16);
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);
        instance.getBitsPerCoordinate(); // First call to cache the value

        // Method calls:
        int result = instance.getBitsPerCoordinate(); // Subsequent call

        // Assertions:
        Assertions.assertEquals(16, result);
    }
}