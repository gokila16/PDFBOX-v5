package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSFloat;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotationLine_getStartPointEndingStyle_Test {

    // Define the expected string for COSName.NONE, as COSName.NONE.getName() is disallowed.
    // The method under test returns the name without the leading slash.
    private static final String LE_NONE_STRING = "None";
    // Define the expected string for COSName.LE, as COSName.LE.getName() is disallowed.
    // This assumes the internal string representation of COSName.LE is "LE" (without slash).
    private static final String LE_LE_STRING = "LE";

    @Test
    public void getStartPointEndingStyle_noLEEntry_returnsLENONE() throws Exception {
        // Scenario: The COSDictionary associated with the annotation does not contain an entry for COSName.LE.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 5
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDAnnotationLine instance = new PDAnnotationLine(dictionary);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(LE_NONE_STRING, result);
    }

    @Test
    public void getStartPointEndingStyle_LEEntryNotArray_returnsLENONE() throws Exception {
        // Scenario: The COSDictionary contains an entry for COSName.LE, but its value is not a COSArray.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 5
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Use COSFloat as a non-array, non-name value, as COSName.getPDFName is disallowed.
        COSFloat nonArrayValue = new COSFloat(1.0f); 
        dictionary.setItem(COSName.LE, nonArrayValue);
        PDAnnotationLine instance = new PDAnnotationLine(dictionary);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(LE_NONE_STRING, result);
    }

    @Test
    public void getStartPointEndingStyle_LEArraySizeLessThanTwo_returnsLENONE() throws Exception {
        // Scenario: The COSDictionary contains a COSArray for COSName.LE, but its size is less than 2.
        // Covers branches: Branch 2, Branch 3, Branch 5
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray array = new COSArray();
        // Use COSName.NONE as an allowed COSName, as COSName.getPDFName is disallowed.
        array.add(COSName.NONE); // Array size is 1
        dictionary.setItem(COSName.LE, array);
        PDAnnotationLine instance = new PDAnnotationLine(dictionary);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(LE_NONE_STRING, result);
    }

    @Test
    public void getStartPointEndingStyle_LEArraySizeTwoOrMore_returnsFirstElement() throws Exception {
        // Scenario: The COSDictionary contains a COSArray for COSName.LE with size 2 or more, and the first element is a valid COSName.
        // Covers branches: Branch 2, Branch 3, Branch 4
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray array = new COSArray();
        // Use COSName.LE as the expected style name, as COSName.getPDFName is disallowed.
        COSName expectedStyleNameObject = COSName.LE; 
        array.add(expectedStyleNameObject);
        // Add another COSName (e.g., COSName.NONE) to ensure array size >= 2.
        array.add(COSName.NONE); 
        dictionary.setItem(COSName.LE, array);
        PDAnnotationLine instance = new PDAnnotationLine(dictionary);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(LE_LE_STRING, result); // Assert with the hardcoded string for COSName.LE
    }

    @Test
    public void getStartPointEndingStyle_LEArrayFirstElementNotName_returnsLENONE() throws Exception {
        // Scenario: The COSDictionary contains a COSArray for COSName.LE with size 2 or more, but the first element is not a COSName.
        // Covers branches: Branch 2, Branch 3, Branch 4, Branch 5
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray array = new COSArray();
        COSFloat nonNameElement = new COSFloat(123.45f); // Not a COSName
        array.add(nonNameElement);
        // Add another COSName (e.g., COSName.NONE) to ensure array size >= 2.
        array.add(COSName.NONE); 
        dictionary.setItem(COSName.LE, array);
        PDAnnotationLine instance = new PDAnnotationLine(dictionary);
        // Method calls:
        String result = instance.getStartPointEndingStyle();
        // Assertions:
        Assertions.assertEquals(LE_NONE_STRING, result);
    }
}