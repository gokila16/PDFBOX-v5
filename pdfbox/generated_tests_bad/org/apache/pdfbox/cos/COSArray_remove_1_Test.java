package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.List;

public class COSArray_remove_1_Test // Renamed class as per constraint 1
{
    @Test
    void removesExistingObjectAndReturnsTrue() throws Exception
    {
        // Scenario: Verifies that an existing object is successfully removed from the array and the method returns true, indicating the update state was triggered.
        // Covers branches: Branch 1 (objects.remove(o) returns true), Branch 2 (getUpdateState().update() is called)
        // Setup:
        COSArray array = new COSArray();
        COSName name1 = COSName.get("Test1"); // Corrected COSName creation
        COSName name2 = COSName.get("Test2"); // Corrected COSName creation
        array.add(name1);
        array.add(name2);
        array.setNeedToBeUpdated(false); // Reset update state before test

        // Method calls:
        boolean result = array.remove(name1);

        // Assertions:
        Assertions.assertTrue(result);
        List<COSBase> currentList1 = array.toList();
        Assertions.assertFalse(currentList1.contains(name1));
        Assertions.assertEquals(1, array.size());
        List<COSBase> currentList2 = array.toList();
        Assertions.assertTrue(currentList2.contains(name2));
        Assertions.assertTrue(array.isNeedToBeUpdated(), "Update state should have been triggered."); // Corrected update state check
    }

    @Test
    void doesNotRemoveNonExistingObjectAndReturnsFalse() throws Exception
    {
        // Scenario: Verifies that a non-existing object is not removed from the array and the method returns false, indicating the update state was not triggered.
        // Covers branches: Branch 1 (objects.remove(o) returns false), Branch 2 (getUpdateState().update() is not called)
        // Setup:
        COSArray array = new COSArray();
        COSName name1 = COSName.get("Test1"); // Corrected COSName creation
        COSName name2 = COSName.get("Test2"); // Corrected COSName creation
        COSName nonExistingName = COSName.get("NonExisting"); // Corrected COSName creation
        array.add(name1);
        array.add(name2);
        array.setNeedToBeUpdated(false); // Reset update state before test

        // Method calls:
        boolean result = array.remove(nonExistingName);

        // Assertions:
        Assertions.assertFalse(result);
        List<COSBase> currentList3 = array.toList();
        Assertions.assertTrue(currentList3.contains(name1));
        List<COSBase> currentList4 = array.toList();
        Assertions.assertTrue(currentList4.contains(name2));
        Assertions.assertEquals(2, array.size());
        Assertions.assertFalse(array.isNeedToBeUpdated(), "Update state should not have been triggered."); // Corrected update state check
    }

    @Test
    void removesNullObjectIfPresentAndReturnsTrue() throws Exception
    {
        // Scenario: Verifies that a null object, if present in the array, is successfully removed and the method returns true.
        // Covers branches: Branch 1 (objects.remove(o) returns true), Branch 2 (getUpdateState().update() is called)
        // Setup:
        COSArray array = new COSArray();
        COSName name1 = COSName.get("Test1"); // Corrected COSName creation
        COSBase nullObject = (COSBase) null;
        array.add(name1);
        array.add(nullObject);
        array.setNeedToBeUpdated(false); // Reset update state before test

        // Method calls:
        boolean result = array.remove(nullObject);

        // Assertions:
        Assertions.assertTrue(result);
        List<COSBase> currentList5 = array.toList();
        Assertions.assertFalse(currentList5.contains(nullObject)); // COSArray.contains handles null correctly
        Assertions.assertEquals(1, array.size());
        List<COSBase> currentList6 = array.toList();
        Assertions.assertTrue(currentList6.contains(name1));
        Assertions.assertTrue(array.isNeedToBeUpdated(), "Update state should have been triggered."); // Corrected update state check
    }

    @Test
    void doesNotRemoveNullObjectIfNotPresentAndReturnsFalse() throws Exception
    {
        // Scenario: Verifies that attempting to remove a null object when it's not present in the array does not change the array and returns false.
        // Covers branches: Branch 1 (objects.remove(o) returns false), Branch 2 (getUpdateState().update() is not called)
        // Setup:
        COSArray array = new COSArray();
        COSName name1 = COSName.get("Test1"); // Corrected COSName creation
        COSBase nullObject = (COSBase) null;
        array.add(name1);
        array.setNeedToBeUpdated(false); // Reset update state before test

        // Method calls:
        boolean result = array.remove(nullObject);

        // Assertions:
        Assertions.assertFalse(result);
        List<COSBase> currentList7 = array.toList();
        Assertions.assertTrue(currentList7.contains(name1));
        Assertions.assertEquals(1, array.size());
        Assertions.assertFalse(array.isNeedToBeUpdated(), "Update state should not have been triggered."); // Corrected update state check
    }
}