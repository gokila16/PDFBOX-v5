package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class PDSignature_getByteRange_Test {

    // Assuming PDSignature class exists with a constructor PDSignature(COSDictionary)
    // and the getByteRange() method as described in the test plan.
    // The example PDSignature class in the prompt comments is for context,
    // but the actual METHOD UNDER TEST implementation is used for behavior.
    // The test code itself must adhere to the ALLOWED DEPENDENCY SIGNATURES.

    @Test
    public void getByteRange_nullCOSArray() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDSignature signature = new PDSignature(dictionary);
        int[] result = signature.getByteRange();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getByteRange_emptyCOSArray() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray emptyArray = new COSArray();
        dictionary.setItem(COSName.BYTERANGE, emptyArray);
        PDSignature signature = new PDSignature(dictionary);
        int[] result = signature.getByteRange();
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void getByteRange_validCOSArrayWithMultipleIntegers() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray byteRangeArray = new COSArray();
        byteRangeArray.add(COSInteger.get(0));
        byteRangeArray.add(COSInteger.get(100));
        byteRangeArray.add(COSInteger.get(101));
        byteRangeArray.add(COSInteger.get(200));
        dictionary.setItem(COSName.BYTERANGE, byteRangeArray);
        PDSignature signature = new PDSignature(dictionary);
        int[] result = signature.getByteRange();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new int[]{0, 100, 101, 200}, result);
    }

    @Test
    public void getByteRange_COSArrayWithNonIntegerElements() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray byteRangeArray = new COSArray();
        byteRangeArray.add(COSInteger.get(10));
        byteRangeArray.add(new COSString("not an int")); // Non-integer type
        byteRangeArray.add(COSInteger.get(20));
        dictionary.setItem(COSName.BYTERANGE, byteRangeArray);
        PDSignature signature = new PDSignature(dictionary);
        int[] result = signature.getByteRange();
        Assertions.assertNotNull(result);
        // The COSArray.getInt(index) method returns -1 if the element at the given index is not an integer.
        Assertions.assertArrayEquals(new int[]{10, -1, 20}, result);
    }

    @Test
    public void getByteRange_COSArrayWithSingleInteger() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSArray byteRangeArray = new COSArray();
        byteRangeArray.add(COSInteger.get(123));
        dictionary.setItem(COSName.BYTERANGE, byteRangeArray);
        PDSignature signature = new PDSignature(dictionary);
        int[] result = signature.getByteRange();
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(new int[]{123}, result);
    }
}