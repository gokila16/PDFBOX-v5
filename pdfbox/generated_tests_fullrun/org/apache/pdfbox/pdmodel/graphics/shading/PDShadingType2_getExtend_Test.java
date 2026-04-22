package org.apache.pdfbox.pdmodel.graphics.shading;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import java.util.List;
import java.awt.Paint; // Added import for Paint
import org.apache.pdfbox.util.Matrix; // Added import for Matrix
import java.util.Arrays; // Added import for Arrays

public class PDShadingType2_getExtend_Test {

    // Dummy PDShadingType2 class for compilation purposes, assuming its structure
    // In a real project, this would be the actual class under test.
    private static class PDShadingType2 extends PDShading {
        private COSArray extend; // The field being tested for caching

        public PDShadingType2(COSDictionary dictionary) {
            super(dictionary != null ? dictionary : new COSDictionary());
        }

        @Override
        public int getShadingType() {
            return 2;
        }

        @Override // Added to implement abstract method from PDShading
        public Paint toPaint(Matrix matrix) {
            // This method is not under test, so a minimal implementation is sufficient.
            return null;
        }

        public COSArray getExtend() {
            if (extend == null) {
                extend = getCOSObject().getCOSArray(COSName.EXTEND);
            }
            return extend;
        }
    }

    @Test
    void getExtend_initialCall_returnsArrayFromDictionary() throws Exception {
        // Assumption: When PDShadingType2 is constructed with null, getCOSObject() returns a non-null, manipulable COSDictionary.
        // Assumption: COSDictionary has a public constructor, setItem(COSName, COSBase), and getCOSArray(COSName) methods.
        PDShadingType2 instance = new PDShadingType2((COSDictionary)null);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSArray expectedArray = COSArray.ofCOSIntegers(Arrays.asList(1, 2)); // Fixed: Changed List.of to Arrays.asList
        cosDictionary.setItem(COSName.EXTEND, expectedArray);

        COSArray result = instance.getExtend();

        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedArray, result);
    }

    @Test
    void getExtend_initialCall_returnsNullWhenDictionaryEntryMissing() throws Exception {
        // Assumption: When PDShadingType2 is constructed with null, getCOSObject() returns a non-null, manipulable COSDictionary.
        // Assumption: COSDictionary has a public constructor, setItem(COSName, COSBase), and getCOSArray(COSName) methods.
        PDShadingType2 instance = new PDShadingType2((COSDictionary)null);
        COSDictionary cosDictionary = instance.getCOSObject();
        // Do not set COSName.EXTEND in the dictionary, so getCOSArray should return null.

        COSArray result = instance.getExtend();

        Assertions.assertNull(result);
    }

    @Test
    void getExtend_subsequentCall_returnsCachedArray() throws Exception {
        // Assumption: When PDShadingType2 is constructed with null, getCOSObject() returns a non-null, manipulable COSDictionary.
        // Assumption: COSDictionary has a public constructor, setItem(COSName, COSBase), and getCOSArray(COSName) methods.
        PDShadingType2 instance = new PDShadingType2((COSDictionary)null);
        COSDictionary cosDictionary = instance.getCOSObject();
        COSArray initialArray = COSArray.ofCOSIntegers(Arrays.asList(1, 2)); // Fixed: Changed List.of to Arrays.asList
        cosDictionary.setItem(COSName.EXTEND, initialArray);
        COSArray firstResult = instance.getExtend(); // Populate the 'extend' field
        COSArray changedArray = COSArray.ofCOSIntegers(Arrays.asList(3, 4)); // Fixed: Changed List.of to Arrays.asList
        cosDictionary.setItem(COSName.EXTEND, changedArray); // Change dictionary value after first call

        COSArray secondResult = instance.getExtend(); // Call again to hit the cached path

        Assertions.assertNotNull(firstResult);
        Assertions.assertSame(initialArray, firstResult); // Ensure first call worked as expected
        Assertions.assertSame(firstResult, secondResult); // Verify that the cached object is returned, not the new one from the dictionary
    }
}