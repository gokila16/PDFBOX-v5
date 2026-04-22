package org.apache.pdfbox.pdmodel.font;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat; // Added import for COSFloat
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDFontDescriptor_getCapHeight_Test
{
    // Assuming PDFontDescriptor is a class that takes a COSDictionary in its constructor
    // and has a getCapHeight() method that implements the described logic.
    // For the purpose of this test, we are not redefining PDFontDescriptor,
    // but assuming its existence and behavior as per the test plan.

    @Test
    void capHeightInitializedWithPositiveValueFromDictionary() throws Exception
    {
        // Scenario: The capHeight is initially uninitialized (Float.NEGATIVE_INFINITY) and the COSDictionary contains a positive value for CAP_HEIGHT.
        // Covers branches: Branch 1 (taken path - dic.getFloat returns positive, Math.abs applied)
        // Setup:
        COSDictionary dic = new COSDictionary();
        dic.setItem(COSName.CAP_HEIGHT, new COSFloat(700.0f)); // Corrected: Wrap float in COSFloat
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        float result = instance.getCapHeight();
        // Assertions:
        assertEquals(700.0f, result, 0.001f);
    }

    @Test
    void capHeightInitializedWithNegativeValueFromDictionary() throws Exception
    {
        // Scenario: The capHeight is initially uninitialized (Float.NEGATIVE_INFINITY) and the COSDictionary contains a negative value for CAP_HEIGHT, which should be made absolute.
        // Covers branches: Branch 1 (taken path - dic.getFloat returns negative, Math.abs applied)
        // Setup:
        COSDictionary dic = new COSDictionary();
        dic.setItem(COSName.CAP_HEIGHT, new COSFloat(-500.0f)); // Corrected: Wrap float in COSFloat
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        float result = instance.getCapHeight();
        // Assertions:
        assertEquals(500.0f, result, 0.001f);
    }

    @Test
    void capHeightInitializedWhenDictionaryLacksCapHeightEntry() throws Exception
    {
        // Scenario: The capHeight is initially uninitialized (Float.NEGATIVE_INFINITY) and the COSDictionary does not contain a CAP_HEIGHT entry, resulting in the default value of 0.
        // Covers branches: Branch 1 (taken path - dic.getFloat returns default 0, Math.abs applied)
        // Setup:
        COSDictionary dic = new COSDictionary();
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        float result = instance.getCapHeight();
        // Assertions:
        assertEquals(0.0f, result, 0.001f);
    }

    @Test
    void capHeightAlreadyInitializedReturnsCachedValue() throws Exception
    {
        // Scenario: The capHeight has already been initialized by a previous call to getCapHeight(); subsequent calls should return the cached value without re-evaluating the dictionary.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        COSDictionary dic = new COSDictionary();
        dic.setItem(COSName.CAP_HEIGHT, new COSFloat(600.0f)); // Corrected: Wrap float in COSFloat
        PDFontDescriptor instance = new PDFontDescriptor(dic);
        // Method calls:
        float firstResult = instance.getCapHeight();
        float secondResult = instance.getCapHeight();
        // Assertions:
        assertEquals(600.0f, firstResult, 0.001f);
        assertEquals(600.0f, secondResult, 0.001f);
        assertEquals(firstResult, secondResult, 0.001f);
    }
}