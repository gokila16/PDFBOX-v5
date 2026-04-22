package org.apache.pdfbox.pdmodel.graphics.state;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;

public class PDSoftMask_getBackdropColor_Test {

    // Assuming PDSoftMask is available in the same package or imported
    // and has a constructor PDSoftMask(COSDictionary dictionary)
    // and a method getCOSObject() which returns the underlying COSDictionary.

    @Test
    void getBackdropColor_dictionaryContainsCOSArray_returnsAndCaches() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray expectedArray = new COSArray();
        dictionary.setItem(COSName.BC, expectedArray);
        PDSoftMask instance = new PDSoftMask(dictionary);

        // Method calls:
        COSArray firstResult = instance.getBackdropColor();
        COSArray secondResult = instance.getBackdropColor();

        // Assertions:
        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(expectedArray, firstResult);
        Assertions.assertSame(expectedArray, secondResult);
    }

    @Test
    void getBackdropColor_dictionaryContainsNull_returnsAndCachesNull() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        PDSoftMask instance = new PDSoftMask(dictionary);

        // Method calls:
        COSArray firstResult = instance.getBackdropColor();
        COSArray secondResult = instance.getBackdropColor();

        // Assertions:
        Assertions.assertNull(firstResult);
        Assertions.assertNull(secondResult);
    }

    @Test
    void getBackdropColor_dictionaryContainsNonCOSArray_throwsClassCastException() {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        // Replace COSName.getPDFName with an existing COSName constant
        COSName nonArrayObject = COSName.A; // Using COSName.A as an example of a non-COSArray object
        dictionary.setItem(COSName.BC, nonArrayObject);
        PDSoftMask instance = new PDSoftMask(dictionary);

        // Method calls and Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> instance.getBackdropColor());
    }
}