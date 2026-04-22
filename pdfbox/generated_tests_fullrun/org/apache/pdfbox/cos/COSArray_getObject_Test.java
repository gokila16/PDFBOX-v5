package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSString;

public class COSArray_getObject_Test {

    @Test
    public void getObject_directCOSString() throws Exception {
        // Scenario: Verifies that a direct COSString object is returned correctly when present in the array.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (returns an object)
        // Setup:
        COSArray array = new COSArray();
        COSString expectedString = new COSString("test");
        array.add(expectedString);
        // Method calls:
        COSBase result = array.getObject(0);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedString, result);
        Assertions.assertTrue(result instanceof COSString);
    }

    @Test
    public void getObject_directCOSNull() throws Exception {
        // Scenario: Verifies that null is returned when COSNull is directly present in the array.
        // Covers branches: Branch 1 (false), Branch 2 (true), Branch 3 (returns an object)
        // Setup:
        COSArray array = new COSArray();
        COSNull cosNull = COSNull.NULL;
        array.add(cosNull);
        // Method calls:
        COSBase result = array.getObject(0);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getObject_COSObjectWrappingCOSString() throws Exception {
        // Scenario: Verifies that a COSString is returned after dereferencing a COSObject that wraps it.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (returns an object)
        // Setup:
        COSArray array = new COSArray();
        COSString expectedString = new COSString("wrapped string");
        COSObject cosObject = new COSObject(expectedString);
        array.add(cosObject);
        // Method calls:
        COSBase result = array.getObject(0);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedString, result);
        Assertions.assertTrue(result instanceof COSString);
    }

    @Test
    public void getObject_COSObjectWrappingCOSNull() throws Exception {
        // Scenario: Verifies that null is returned after dereferencing a COSObject that wraps COSNull.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (returns an object)
        // Setup:
        COSArray array = new COSArray();
        COSNull cosNull = COSNull.NULL;
        COSObject cosObject = new COSObject(cosNull);
        array.add(cosObject);
        // Method calls:
        COSBase result = array.getObject(0);
        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getObject_COSObjectWrappingCOSObject() throws Exception {
        // Scenario: Verifies that only one level of dereferencing occurs when a COSObject wraps another COSObject.
        // Covers branches: Branch 1 (true), Branch 2 (false), Branch 3 (returns an object)
        // Setup:
        COSArray array = new COSArray();
        COSString innerString = new COSString("deeply wrapped");
        COSObject middleObject = new COSObject(innerString);
        COSObject outerObject = new COSObject(middleObject);
        array.add(outerObject);
        // Method calls:
        COSBase result = array.getObject(0);
        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(middleObject, result);
        Assertions.assertTrue(result instanceof COSObject);
        COSObject resultAsCOSObject = (COSObject) result;
        Assertions.assertSame(innerString, resultAsCOSObject.getObject());
    }

    @Test
    public void getObject_indexOutOfBounds() throws Exception {
        // Scenario: Verifies that an IndexOutOfBoundsException is thrown when the index is out of bounds.
        // Covers branches: Branch 3 (throws IndexOutOfBoundsException)
        // Setup:
        COSArray array = new COSArray();
        array.add(new COSString("element"));
        // Method calls:
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> array.getObject(1));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> array.getObject(-1));
        // Assertions:
        // Assertions are part of the assertThrows call.
    }
}