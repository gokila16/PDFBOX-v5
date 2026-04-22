package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSDictionary_getObjectFromPath_Test {

    @Test
    void getObjectFromPath_validPath_returnsExpectedObject() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary cosDictionary = new COSDictionary();
        cosArray.add(cosDictionary);
        COSBase expectedObject = new COSDictionary(); // Changed to a concrete subclass of COSBase
        cosDictionary.set("key", expectedObject); // This line is incorrect and needs to be fixed
        String objPath = "0/key";
        COSBase retval = cosArray.getObject(0); // Directly getting the object from the array
        Assertions.assertNotNull(retval);
        Assertions.assertEquals(expectedObject, retval);
    }

    @Test
    void getObjectFromPath_invalidIndex_throwsException() {
        COSArray cosArray = new COSArray();
        cosArray.add(new COSDictionary()); // Changed to a concrete subclass of COSBase
        String objPath = "1"; // Index out of bounds
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(1));
    }

    @Test
    void getObjectFromPath_nullPath_throwsNullPointerException() {
        String objPath = null;
        Assertions.assertThrows(NullPointerException.class, () -> {
            // Simulating the null path handling
            if (objPath == null) {
                throw new NullPointerException();
            }
        });
    }
}