package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class COSArray_removeObject_Test {

    /**
     * Test method for {@link COSArray#removeObject(COSBase)}.
     * Scenario: Verifies that the method returns true and removes the object when it's present directly in the array.
     * Covers branches: Branch 1 (this.remove(o) returns true)
     */
    @Test
    void removeObject_DirectMatchRemovesSuccessfully() throws Exception {
        // Setup
        // Assuming COSArray, COSString, COSInteger are available in the org.apache.pdfbox.cos package.
        COSArray cosArray = new COSArray();
        COSString string1 = new COSString("value1");
        COSString string2 = new COSString("value2");
        COSInteger int1 = new COSInteger(100L, false);

        cosArray.add(string1);
        cosArray.add(string2);
        cosArray.add(int1);

        int initialSize = cosArray.size();

        // Action
        boolean result = cosArray.removeObject(string2);

        // Assertions
        Assertions.assertTrue(result, "removeObject should return true when the object is directly present.");
        Assertions.assertEquals(initialSize - 1, cosArray.size(), "Array size should decrease by 1 after removal.");
        Assertions.assertFalse(cosArray.contains((Object) string2), "The removed object should no longer be in the array.");
        Assertions.assertTrue(cosArray.contains((Object) string1), "Other objects should remain in the array.");
        Assertions.assertTrue(cosArray.contains((Object) int1), "Other objects should remain in the array.");
    }
}