package org.apache.pdfbox.pdmodel.graphics.state;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDExtendedGraphicsState_getTransfer2_Test
{
    @Test
    void getTransfer2ReturnsNullWhenTR2EntryIsMissing() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns null when the /TR2 entry is not present in the dictionary.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = instance.getCOSObject();
        // The dictionary dict is empty by default, so COSName.TR2 is not present.

        // Method calls:
        COSBase result = instance.getTransfer2();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getTransfer2ReturnsNonArrayCOSBaseWhenTR2EntryIsNonArray() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns the COSBase object when the /TR2 entry is present but is not a COSArray.
        // Covers branches: Branch 1 (false path)
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = instance.getCOSObject();
        COSName nonArrayObject = COSName.A;
        dict.setItem(COSName.TR2, nonArrayObject);

        // Method calls:
        COSBase result = instance.getTransfer2();

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof COSName);
        assertEquals(nonArrayObject, result);
    }

    @Test
    void getTransfer2ReturnsCOSArrayOfSizeFour() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns the COSArray object when the /TR2 entry is a COSArray of size 4.
        // Covers branches: Branch 1 (true path), Branch 2 (false path)
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = instance.getCOSObject();
        COSArray array = new COSArray();
        array.add(COSName.A);
        array.add(COSName.B);
        array.add(COSName.C);
        array.add(COSName.D);
        dict.setItem(COSName.TR2, array);

        // Method calls:
        COSBase result = instance.getTransfer2();

        // Assertions:
        assertNotNull(result);
        assertTrue(result instanceof COSArray);
        COSArray resultArray = (COSArray) result;
        assertNotNull(resultArray.getObject(0));
        assertNotNull(resultArray.getObject(1));
        assertNotNull(resultArray.getObject(2));
        assertNotNull(resultArray.getObject(3));
        // Verify that accessing index 4 throws an IndexOutOfBoundsException, confirming size is exactly 4.
        assertThrows(IndexOutOfBoundsException.class, () -> resultArray.getObject(4));
        assertSame(array, resultArray);
    }

    @Test
    void getTransfer2ReturnsNullWhenCOSArraySizeIsNotFour() throws Exception
    {
        // Scenario: Verifies that getTransfer2() returns null when the /TR2 entry is a COSArray but its size is not 4.
        // Covers branches: Branch 1 (true path), Branch 2 (true path)
        // Setup:
        PDExtendedGraphicsState instance = new PDExtendedGraphicsState();
        COSDictionary dict = instance.getCOSObject();
        COSArray array = new COSArray();
        array.add(COSName.A); // Array of size 1
        dict.setItem(COSName.TR2, array);

        // Method calls:
        COSBase result = instance.getTransfer2();

        // Assertions:
        assertNull(result);
    }
}