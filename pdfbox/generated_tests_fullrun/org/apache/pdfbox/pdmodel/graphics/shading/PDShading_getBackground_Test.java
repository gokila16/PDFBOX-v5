package org.apache.pdfbox.pdmodel.graphics.shading;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDShading_getBackground_Test {

    @Test
    void getBackgroundInitializesAndReturnsValue() throws Exception {
        // Scenario: On the first call, the `background` field is `null`, so it is initialized by retrieving a `COSArray`
        // from the internal `dictionary` and then returned.
        // Covers branches: Branch 1 (taken path)

        // Setup:
        // PDShading is abstract; cannot be instantiated directly.
        // We use a concrete subclass (e.g., PDShadingType1) and provide a dictionary.
        COSDictionary dictionary = new COSDictionary();
        COSArray backgroundArray = new COSArray();
        dictionary.setItem(COSName.BACKGROUND, backgroundArray);
        PDShading instance = new PDShadingType1(dictionary);
        // Assumption: The default constructor for PDShading initializes its internal dictionary
        // such that dictionary.getCOSArray(COSName.BACKGROUND) returns a non-null COSArray.
        // This assumption is necessary to ensure the 'not-taken' path of Branch 1 is reachable
        // in a subsequent test, as per Rule 11.

        // Method calls:
        COSArray result = instance.getBackground();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result instanceof COSArray);
        // Assertions about the specific content of the COSArray are not possible without
        // being able to control the internal dictionary's state, which is restricted by the rules.
    }

    @Test
    void getBackgroundReturnsCachedValueOnSubsequentCalls() throws Exception {
        // Scenario: After the first call initializes the `background` field, subsequent calls return the same cached
        // `COSArray` instance without re-querying the internal `dictionary`.
        // Covers branches: Branch 1 (not-taken path)

        // Setup:
        // PDShading is abstract; cannot be instantiated directly.
        // We use a concrete subclass (e.g., PDShadingType1) and provide a dictionary.
        COSDictionary dictionary = new COSDictionary();
        COSArray backgroundArray = new COSArray();
        dictionary.setItem(COSName.BACKGROUND, backgroundArray);
        PDShading instance = new PDShadingType1(dictionary);
        COSArray firstResult = instance.getBackground(); // This call initializes the 'background' field.

        // Method calls:
        COSArray secondResult = instance.getBackground();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertNotNull(secondResult);
        Assertions.assertSame(firstResult, secondResult); // Verifies that the same cached instance is returned.
    }
}