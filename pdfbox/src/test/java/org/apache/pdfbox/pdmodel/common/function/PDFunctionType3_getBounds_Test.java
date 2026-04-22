package org.apache.pdfbox.pdmodel.common.function;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary; // Assuming COSDictionary is needed for setup
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFunctionType3_getBounds_Test {

    // Assuming PDFunctionType3 exists and has a constructor PDFunctionType3(COSBase cosObject)
    // and a method getCOSObject() that returns the internal COSBase.
    // For the purpose of this test, we'll use the actual PDFunctionType3 class
    // which is expected to be available in the classpath.

    @Test
    void getBounds_initialCall_cosObjectIsNull_throwsNPE() {
        // Setup:
        // The constructor of PDFunctionType3 likely takes a COSBase.
        // If the internal cosObject is null, then getCOSObject() will return null,
        // leading to a NullPointerException when getCOSArray() is called on it.
        PDFunctionType3 instance = new PDFunctionType3((COSBase) null);

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.getBounds());
    }

    @Test
    void getBounds_initialCall_cosObjectHasNoBoundsEntry_returnsNull() throws Exception {
        // Setup:
        // Assumption: org.apache.pdfbox.cos.COSDictionary can be constructed and manipulated for test setup.
        org.apache.pdfbox.cos.COSDictionary cosDictionary = new org.apache.pdfbox.cos.COSDictionary();
        // The COSDictionary does not have a COSName.BOUNDS entry.
        PDFunctionType3 instance = new PDFunctionType3(cosDictionary);

        // Method calls:
        COSArray result = instance.getBounds();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getBounds_initialCall_cosObjectHasBoundsEntry_returnsCOSArray() throws Exception {
        // Setup:
        COSArray expectedBounds = new COSArray();
        // Assumption: org.apache.pdfbox.cos.COSDictionary can be constructed and manipulated for test setup.
        org.apache.pdfbox.cos.COSDictionary cosDictionary = new org.apache.pdfbox.cos.COSDictionary();
        // Assumption: COSDictionary.setItem is callable for setup
        cosDictionary.setItem(COSName.BOUNDS, expectedBounds);
        PDFunctionType3 instance = new PDFunctionType3(cosDictionary);

        // Method calls:
        COSArray result = instance.getBounds();

        // Assertions:
        Assertions.assertSame(expectedBounds, result);
    }

    @Test
    void getBounds_subsequentCall_returnsCachedCOSArray() throws Exception {
        // Setup:
        COSArray expectedBounds = new COSArray();
        // Assumption: org.apache.pdfbox.cos.COSDictionary can be constructed and manipulated for test setup.
        org.apache.pdfbox.cos.COSDictionary cosDictionary = new org.apache.pdfbox.cos.COSDictionary();
        // Assumption: COSDictionary.setItem is callable for setup
        cosDictionary.setItem(COSName.BOUNDS, expectedBounds);
        PDFunctionType3 instance = new PDFunctionType3(cosDictionary);
        // First call to initialize and cache 'bounds'
        instance.getBounds();

        // Method calls:
        // Second call, should return cached value
        COSArray result = instance.getBounds();

        // Assertions:
        Assertions.assertSame(expectedBounds, result);
    }
}