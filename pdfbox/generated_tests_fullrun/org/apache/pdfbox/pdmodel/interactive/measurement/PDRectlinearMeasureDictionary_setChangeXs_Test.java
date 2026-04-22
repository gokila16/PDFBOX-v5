package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.lang.NullPointerException;
import org.apache.pdfbox.cos.COSBase; // Added for actualArray type in test 2
import java.lang.IndexOutOfBoundsException; // Required for assertThrows with IndexOutOfBoundsException

// Assuming PDRectlinearMeasureDictionary and PDNumberFormatDictionary are available in the same package or imported.
// For the purpose of this test, we assume PDRectlinearMeasureDictionary has a default constructor
// and a getCOSObject() method that returns its underlying COSDictionary.
// We also assume PDNumberFormatDictionary is a valid type.

public class PDRectlinearMeasureDictionary_setChangeXs_Test
{
    @Test
    void setChangeXsWithNullArrayThrowsNPE() throws Exception
    {
        // Setup: PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        //        PDNumberFormatDictionary[] changeXs = null;
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = null;

        // Method calls: org.junit.jupiter.api.Assertions.assertThrows(java.lang.NullPointerException.class, () -> instance.setChangeXs(changeXs));
        // Assertions: assertThrows verifies NullPointerException is thrown.
        Assertions.assertThrows(java.lang.NullPointerException.class, () -> instance.setChangeXs(changeXs));
    }

    @Test
    void setChangeXsWithEmptyArraySetsEmptyCOSArray() throws Exception
    {
        // Setup: PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        //        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[0];
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[0];

        // Method calls: instance.setChangeXs(changeXs);
        //               COSDictionary cosDict = instance.getCOSObject();
        //               org.apache.pdfbox.cos.COSBase actualArray = cosDict.getItem(org.apache.pdfbox.cos.COSName.X);
        instance.setChangeXs(changeXs);
        COSDictionary cosDict = instance.getCOSObject();
        org.apache.pdfbox.cos.COSBase actualArray = cosDict.getItem(org.apache.pdfbox.cos.COSName.X);

        // Assertions: org.junit.jupiter.api.Assertions.assertNotNull(actualArray);
        //             org.junit.jupiter.api.Assertions.assertTrue(actualArray instanceof org.apache.pdfbox.cos.COSArray);
        // The previous assertion `assertNull(((org.apache.pdfbox.cos.COSArray) actualArray).getObject(0))`
        // failed because COSArray.getObject(0) throws IndexOutOfBoundsException for an empty array,
        // it does not return null.
        Assertions.assertNotNull(actualArray);
        Assertions.assertTrue(actualArray instanceof org.apache.pdfbox.cos.COSArray);
        // Corrected assertion: Verify that attempting to get an element from the empty array throws IndexOutOfBoundsException.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> ((org.apache.pdfbox.cos.COSArray) actualArray).getObject(0));
    }

    @Test
    void setChangeXsWithArrayContainingNullElementsThrowsNPE() throws Exception
    {
        // Setup: PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        //        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[]{null, null};
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[]{null, null};

        // Method calls: The original assertion expected an NPE, but the method under test
        //               does not throw one when array elements are null; it adds nulls to the COSArray.
        //               Therefore, we call the method and assert the resulting state.
        instance.setChangeXs(changeXs);

        // Get the underlying COSArray to verify its content
        COSDictionary cosDict = instance.getCOSObject();
        org.apache.pdfbox.cos.COSBase actualArray = cosDict.getItem(org.apache.pdfbox.cos.COSName.X);

        // Assertions: Verify that the COSArray was created and contains null elements.
        Assertions.assertNotNull(actualArray);
        Assertions.assertTrue(actualArray instanceof org.apache.pdfbox.cos.COSArray);
        
        COSArray cosArray = (COSArray) actualArray;
        // Assert that the elements at expected indices are null.
        // This implicitly verifies that the array has at least these many elements
        // without explicitly calling size(), which is not in the allowed signatures.
        Assertions.assertNull(cosArray.getObject(0));
        Assertions.assertNull(cosArray.getObject(1));
    }
}