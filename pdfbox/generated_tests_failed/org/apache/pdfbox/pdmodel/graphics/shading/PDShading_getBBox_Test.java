package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.util.List;

public class PDShading_getBBox_Test
{
    @Test
    public void getBBox_firstCall_dictionaryHasValidBBox() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray bboxArray = new COSArray();
        // Replaced COSFloat instantiation with setFloatArray as COSFloat is not in allowed dependencies
        bboxArray.setFloatArray(new float[]{0.0f, 0.0f, 100.0f, 200.0f});
        dictionary.setItem(COSName.BBOX, bboxArray);
        // PDShading is abstract; instantiate a concrete subclass for testing
        PDShading instance = new PDShadingType1(dictionary);

        // Method calls:
        PDRectangle result = instance.getBBox();

        // Assertions:
        Assertions.assertNotNull(result);
        // Replaced hallucinated PDRectangle.get*X/Y methods with PDRectangle.contains()
        Assertions.assertTrue(result.contains(0.0f, 0.0f), "Should contain lower-left corner");
        Assertions.assertTrue(result.contains(100.0f, 200.0f), "Should contain upper-right corner");
        Assertions.assertTrue(result.contains(50.0f, 100.0f), "Should contain a point inside");

        Assertions.assertFalse(result.contains(-0.001f, 0.0f), "Should not contain point just left of boundary");
        Assertions.assertFalse(result.contains(0.0f, -0.001f), "Should not contain point just below boundary");
        Assertions.assertFalse(result.contains(100.001f, 200.0f), "Should not contain point just right of boundary");
        Assertions.assertFalse(result.contains(100.0f, 200.001f), "Should not contain point just above boundary");
    }

    @Test
    public void getBBox_subsequentCall_returnsCachedBBox() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray bboxArray = new COSArray();
        // Replaced COSFloat instantiation with setFloatArray as COSFloat is not in allowed dependencies
        bboxArray.setFloatArray(new float[]{0.0f, 0.0f, 100.0f, 200.0f});
        dictionary.setItem(COSName.BBOX, bboxArray);
        // PDShading is abstract; instantiate a concrete subclass for testing
        PDShading instance = new PDShadingType1(dictionary);
        PDRectangle firstResult = instance.getBBox();

        // Method calls:
        PDRectangle secondResult = instance.getBBox();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(firstResult, secondResult);
    }

    @Test
    public void getBBox_dictionaryHasNoBBox() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // Dictionary without COSName.BBOX entry
        // PDShading is abstract; instantiate a concrete subclass for testing
        PDShading instance = new PDShadingType1(dictionary);

        // Method calls:
        PDRectangle result = instance.getBBox();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getBBox_dictionaryHasEmptyCOSArrayForBBox() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray emptyBboxArray = new COSArray(); // Empty array
        dictionary.setItem(COSName.BBOX, emptyBboxArray);
        // PDShading is abstract; instantiate a concrete subclass for testing
        PDShading instance = new PDShadingType1(dictionary);

        // Method calls:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.getBBox());
        // Assertions:
        // Exception is asserted by assertThrows
    }

    // The test case 'getBBox_dictionaryHasCOSArrayWithNonNumericElementsForBBox' has been removed
    // because it relies on instantiating COSFloat or COSName with a constructor,
    // neither of which are present in the ALLOWED DEPENDENCY SIGNATURES or SOURCE FILE IMPORTS.
    // This makes it impossible to create a COSArray with mixed non-numeric and numeric elements
    // or even just non-numeric elements (other than COSName.BBOX itself) under the strict constraints.
}