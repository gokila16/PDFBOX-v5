package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.shading.PDShadingType4;
import org.apache.pdfbox.pdmodel.graphics.shading.PDTriangleBasedShadingType;

public class PDTriangleBasedShadingType_getBitsPerComponent_Test {

    @Test
    public void getBitsPerComponent_firstCall_valuePresentInDictionary() throws Exception {
        // Scenario: Verifies that on the first call, when COSName.BITS_PER_COMPONENT is present in the underlying dictionary with a positive integer, the method returns that value and caches it.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setInt(COSName.BITS_PER_COMPONENT, 8);
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);
        // Method calls:
        int result = instance.getBitsPerComponent();
        // Assertions:
        Assertions.assertEquals(8, result);
    }

    @Test
    public void getBitsPerComponent_firstCall_valueNotPresentInDictionary() throws Exception {
        // Scenario: Verifies that on the first call, when COSName.BITS_PER_COMPONENT is not present in the underlying dictionary, the method returns -1 (the default value from getInt) and caches it.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);
        // Method calls:
        int result = instance.getBitsPerComponent();
        // Assertions:
        Assertions.assertEquals(-1, result);
    }

    @Test
    public void getBitsPerComponent_subsequentCall_returnsCachedValue() throws Exception {
        // Scenario: Verifies that on subsequent calls, the method returns the previously cached value, ignoring any changes to the underlying dictionary.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        dictionary.setInt(COSName.BITS_PER_COMPONENT, 16);
        PDTriangleBasedShadingType instance = new PDShadingType4(dictionary);
        int firstResult = instance.getBitsPerComponent(); // First call to populate the cache
        dictionary.setInt(COSName.BITS_PER_COMPONENT, 4); // Change the dictionary value after caching
        // Method calls:
        int secondResult = instance.getBitsPerComponent();
        // Assertions:
        Assertions.assertEquals(16, firstResult);
        Assertions.assertEquals(16, secondResult);
    }
}