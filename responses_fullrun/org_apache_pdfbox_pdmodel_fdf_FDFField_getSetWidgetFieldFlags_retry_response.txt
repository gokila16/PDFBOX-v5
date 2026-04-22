package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.fdf.FDFField;

public class FDFField_getSetWidgetFieldFlags_Test
{
    @Test
    public void getSetWidgetFieldFlags_fieldExistsAndIsCOSNumber_returnsCorrectInteger() throws Exception
    {
        // Scenario: Verifies that the method returns the correct integer value when the 'SetF' entry exists in the dictionary and is a COSNumber.
        // Covers branches: Branch 1 (taken path)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber cosNumber = COSNumber.get("123"); // Corrected: Use public factory method COSNumber.get()
        dictionary.setItem(COSName.SET_F, cosNumber);
        FDFField fdfField = new FDFField(dictionary);
        // Method calls:
        Integer result = fdfField.getSetWidgetFieldFlags();
        // Assertions:
        Assertions.assertEquals(Integer.valueOf(123), result);
    }

    @Test
    public void getSetWidgetFieldFlags_fieldDoesNotExist_returnsNull() throws Exception
    {
        // Scenario: Verifies that the method returns null when the 'SetF' entry does not exist in the dictionary.
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFField fdfField = new FDFField(dictionary);
        // Method calls:
        Integer result = fdfField.getSetWidgetFieldFlags();
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getSetWidgetFieldFlags_fieldExistsButIsNotCOSNumber_returnsNull() throws Exception
    {
        // Scenario: Verifies that the method returns null when the 'SetF' entry exists but is not a COSNumber (e.g., a COSString).
        // Covers branches: Branch 1 (not-taken path)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSString cosString = new COSString("not a number");
        dictionary.setItem(COSName.SET_F, cosString);
        FDFField fdfField = new FDFField(dictionary);
        // Method calls:
        Integer result = fdfField.getSetWidgetFieldFlags();
        // Assertions:
        Assertions.assertNull(result);
    }
}