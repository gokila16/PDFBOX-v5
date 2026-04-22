package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Assertions.assertSame;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;

public class PDExtendedGraphicsState_getTransfer2_Test
{
    @Test
    void getTransfer2_tr2EntryIsNull() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns null when the /TR2 entry is not present in the dictionary.
        // Covers branches: Branch 1 (base is null), Branch 2 (condition is false), Branch 3 (return null skipped), Branch 4 (return base executed)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dictionary);
        // Method calls:
        COSBase result = instance.getTransfer2();
        // Assertions:
        assertEquals((COSBase) null, result);
    }

    @Test
    void getTransfer2_tr2EntryIsNonCOSArray() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns the COSBase object when the /TR2 entry is present but is not a COSArray.
        // Covers branches: Branch 1 (base is non-null), Branch 2 (condition is false), Branch 3 (return null skipped), Branch 4 (return base executed)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName nonArrayObject = COSName.IDENTITY;
        dictionary.setItem(COSName.TR2, nonArrayObject);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dictionary);
        // Method calls:
        COSBase result = instance.getTransfer2();
        // Assertions:
        assertSame(nonArrayObject, result);
    }

    @Test
    void getTransfer2_tr2EntryIsCOSArrayWithIncorrectSize() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns null when the /TR2 entry is a COSArray but its size is not 4.
        // Covers branches: Branch 1 (base is non-null), Branch 2 (condition is true), Branch 3 (return null executed), Branch 4 (return base skipped)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray incorrectSizeArray = new COSArray();
        incorrectSizeArray.add(new COSFloat(1.0f)); // Size 1, not 4
        dictionary.setItem(COSName.TR2, incorrectSizeArray);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dictionary);
        // Method calls:
        COSBase result = instance.getTransfer2();
        // Assertions:
        assertEquals((COSBase) null, result);
    }

    @Test
    void getTransfer2_tr2EntryIsCOSArrayWithCorrectSize() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns the COSArray when the /TR2 entry is a COSArray with size 4.
        // Covers branches: Branch 1 (base is non-null), Branch 2 (condition is false), Branch 3 (return null skipped), Branch 4 (return base executed)
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray correctSizeArray = new COSArray();
        correctSizeArray.add(new COSFloat(1.0f));
        correctSizeArray.add(new COSFloat(2.0f));
        correctSizeArray.add(new COSFloat(3.0f));
        correctSizeArray.add(new COSFloat(4.0f)); // Size 4
        dictionary.setItem(COSName.TR2, correctSizeArray);
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState(dictionary);
        // Method calls:
        COSBase result = instance.getTransfer2();
        // Assertions:
        assertSame(correctSizeArray, result);
    }
}