package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.cos.COSString;

public class COSArray_removeObject_Test
{
    @Test
    void removeObjectDirectlyPresent() throws Exception
    {
        // Scenario: Verifies that the method correctly removes an object when it is directly present in the array.
        // Covers branches: Branch 1, Branch 2 (false path), Branch 7 (false path)
        // Setup:
        COSArray array = new COSArray();
        COSString objToRemove = new COSString("test");
        array.add(objToRemove);
        COSString otherObj = new COSString("other");
        array.add(otherObj);
        // Method calls:
        boolean result = array.removeObject(objToRemove);
        // Assertions:
        assertTrue(result);
        
        // The COSArray class does not have a 'contains' method.
        // Manually check for presence by iterating.
        boolean objToRemoveFound = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(objToRemove)) {
                objToRemoveFound = true;
                break;
            }
        }
        assertFalse(objToRemoveFound);

        boolean otherObjFound = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(otherObj)) {
                otherObjFound = true;
                break;
            }
        }
        assertTrue(otherObjFound);
        assertEquals(1, array.size());
    }

    @Test
    void removeObjectNotPresentInEmptyArray() throws Exception
    {
        // Scenario: Verifies that the method returns false and does not modify the array when the object is not present and the array is empty.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (false path), Branch 7 (true path)
        // Setup:
        COSArray array = new COSArray();
        COSString objToRemove = new COSString("test");
        // Method calls:
        boolean result = array.removeObject(objToRemove);
        // Assertions:
        assertFalse(result);
        assertEquals(0, array.size());
    }

    @Test
    void removeObjectNotPresentWithNonCOSObjectEntries() throws Exception
    {
        // Scenario: Verifies that the method returns false when the object is not present and the array contains only non-COSObject entries.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (true path), Branch 4 (false path), Branch 7 (true path)
        // Setup:
        COSArray array = new COSArray();
        COSString obj1 = new COSString("one");
        COSInteger obj2 = COSInteger.get(2);
        array.add(obj1);
        array.add(obj2);
        COSString objToRemove = new COSString("three");
        // Method calls:
        boolean result = array.removeObject(objToRemove);
        // Assertions:
        assertFalse(result);
        assertEquals(2, array.size());

        // The COSArray class does not have a 'contains' method.
        // Manually check for presence by iterating.
        boolean obj1Found = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(obj1)) {
                obj1Found = true;
                break;
            }
        }
        assertTrue(obj1Found);

        boolean obj2Found = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(obj2)) {
                obj2Found = true;
                break;
            }
        }
        assertTrue(obj2Found);
    }

    @Test
    void removeWrappedObjectSuccessfully() throws Exception
    {
        // Scenario: Verifies that the method correctly removes an object when it is wrapped inside a COSObject within the array.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (true path), Branch 4 (true path), Branch 5 (true path), Branch 6 (true path)
        // Setup:
        COSArray array = new COSArray();
        COSString innerObj = new COSString("wrapped");
        COSObject cosObj = new COSObject(innerObj);
        array.add(cosObj);
        COSString otherObj = new COSString("other");
        array.add(otherObj);
        // Method calls:
        boolean result = array.removeObject(innerObj);
        // Assertions:
        assertTrue(result);

        // The COSArray class does not have a 'contains' method.
        // Manually check for presence by iterating.
        boolean cosObjFound = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(cosObj)) {
                cosObjFound = true;
                break;
            }
        }
        assertFalse(cosObjFound);

        boolean otherObjFound = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(otherObj)) {
                otherObjFound = true;
                break;
            }
        }
        assertTrue(otherObjFound);
        assertEquals(1, array.size());
    }

    @Test
    void removeObjectNotPresentInArrayWithWrappedObjects() throws Exception
    {
        // Scenario: Verifies that the method returns false when the object is not present, even if the array contains COSObject wrappers that do not match the target.
        // Covers branches: Branch 1 (false path), Branch 2 (true path), Branch 3 (true path), Branch 4 (true path), Branch 5 (false path), Branch 7 (true path)
        // Setup:
        COSArray array = new COSArray();
        COSString innerObj1 = new COSString("wrapped1");
        COSObject cosObj1 = new COSObject(innerObj1);
        array.add(cosObj1);
        COSString innerObj2 = new COSString("wrapped2");
        COSObject cosObj2 = new COSObject(innerObj2);
        array.add(cosObj2);
        COSString objToRemove = new COSString("not_present");
        // Method calls:
        boolean result = array.removeObject(objToRemove);
        // Assertions:
        assertFalse(result);
        assertEquals(2, array.size());

        // The COSArray class does not have a 'contains' method.
        // Manually check for presence by iterating.
        boolean cosObj1Found = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(cosObj1)) {
                cosObj1Found = true;
                break;
            }
        }
        assertTrue(cosObj1Found);

        boolean cosObj2Found = false;
        for (int i = 0; i < array.size(); i++) {
            if (array.get(i).equals(cosObj2)) {
                cosObj2Found = true;
                break;
            }
        }
        assertTrue(cosObj2Found);
    }
}