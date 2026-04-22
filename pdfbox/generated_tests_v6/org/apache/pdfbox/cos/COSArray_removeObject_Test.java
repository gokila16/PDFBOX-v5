package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_removeObject_Test {

    @Test
    void removeObject_happyPath() throws Exception {
        COSArray array = new COSArray();
        COSObject object = new COSObject(new COSBase() {}); // Provide a valid COSBase instance
        array.add(object);
        boolean removed = array.removeObject(object);
        Assertions.assertTrue(removed, "The object should be removed successfully.");
        Assertions.assertEquals(0, array.size(), "The array should be empty after removal.");
    }

    @Test
    void removeObject_objectNotFound() throws Exception {
        COSArray array = new COSArray();
        COSObject existingObject = new COSObject(new COSBase() {}); // Provide a valid COSBase instance
        COSObject nonExistingObject = new COSObject(new COSBase() {}); // Provide a valid COSBase instance
        array.add(existingObject);
        boolean removed = array.removeObject(nonExistingObject);
        Assertions.assertFalse(removed, "The method should return false when the object is not found.");
        Assertions.assertEquals(1, array.size(), "The array should still contain one object.");
    }

    @Test
    void removeObject_nullInput() throws Exception {
        COSArray array = new COSArray();
        Assertions.assertThrows(NullPointerException.class, () -> array.removeObject((COSBase) null), "Removing null should throw a NullPointerException.");
    }
}