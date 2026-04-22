package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException; // Included as per PLANNED IMPORTS, though not directly used in these tests

public class COSArray_getInt_Test {

    @Test
    public void getInt_indexOutOfBounds_returnsDefaultValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        int defaultValue = 99;
        int result = cosArray.getInt(0, defaultValue);
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void getInt_negativeIndex_throwsIndexOutOfBoundsException() throws IOException { // Corrected line
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSNumber cosNumber = org.apache.pdfbox.cos.COSNumber.get("10");
        cosArray.add(cosNumber);
        int index = -1;
        int defaultValue = 0;
        Assertions.assertThrows(java.lang.IndexOutOfBoundsException.class, () -> {
            cosArray.getInt(index, defaultValue);
        });
    }

    @Test
    public void getInt_indexInBounds_objectIsNotCOSNumber_returnsDefaultValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSString cosString = new org.apache.pdfbox.cos.COSString("hello");
        cosArray.add(cosString);
        int defaultValue = 77;
        int result = cosArray.getInt(0, defaultValue);
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void getInt_indexInBounds_objectIsNull_returnsDefaultValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        cosArray.add((COSBase) null);
        int defaultValue = 88;
        int result = cosArray.getInt(0, defaultValue);
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void getInt_indexInBounds_objectIsCOSNumber_returnsIntValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSNumber cosNumber = org.apache.pdfbox.cos.COSNumber.get("123");
        cosArray.add(cosNumber);
        int defaultValue = 0;
        int result = cosArray.getInt(0, defaultValue);
        Assertions.assertEquals(123, result);
    }

    @Test
    public void getInt_multipleElements_retrievesCorrectIntValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSNumber num1 = org.apache.pdfbox.cos.COSNumber.get("10");
        org.apache.pdfbox.cos.COSString str = new org.apache.pdfbox.cos.COSString("test");
        org.apache.pdfbox.cos.COSNumber num2 = org.apache.pdfbox.cos.COSNumber.get("20");
        cosArray.add(num1);
        cosArray.add(str);
        cosArray.add(num2);
        int defaultValue = 0;
        int result = cosArray.getInt(2, defaultValue);
        Assertions.assertEquals(20, result);
    }

    @Test
    public void getInt_multipleElements_retrievesDefaultValueForNonCOSNumber() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSNumber num1 = org.apache.pdfbox.cos.COSNumber.get("10");
        org.apache.pdfbox.cos.COSString str = new org.apache.pdfbox.cos.COSString("test");
        org.apache.pdfbox.cos.COSNumber num2 = org.apache.pdfbox.cos.COSNumber.get("20");
        cosArray.add(num1);
        cosArray.add(str);
        cosArray.add(num2);
        int defaultValue = 50;
        int result = cosArray.getInt(1, defaultValue);
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void getInt_largeCOSNumber_returnsCorrectIntValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSNumber largeNum = org.apache.pdfbox.cos.COSNumber.get("2147483647"); // Integer.MAX_VALUE
        cosArray.add(largeNum);
        int defaultValue = 0;
        int result = cosArray.getInt(0, defaultValue);
        Assertions.assertEquals(Integer.MAX_VALUE, result);
    }

    @Test
    public void getInt_zeroIndex_returnsCorrectIntValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSNumber num = org.apache.pdfbox.cos.COSNumber.get("5");
        cosArray.add(num);
        int defaultValue = 0;
        int result = cosArray.getInt(0, defaultValue);
        Assertions.assertEquals(5, result);
    }

    @Test
    public void getInt_defaultValueIsZero_returnsZero() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        int defaultValue = 0;
        int result = cosArray.getInt(0, defaultValue); // Index 0 is out of bounds for an empty array
        Assertions.assertEquals(0, result);
    }

    @Test
    public void getInt_defaultValueIsNegative_returnsNegativeDefault() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        int defaultValue = -1;
        int result = cosArray.getInt(0, defaultValue); // Index 0 is out of bounds for an empty array
        Assertions.assertEquals(defaultValue, result);
    }

    @Test
    public void getInt_COSNumberIsNegative_returnsNegativeIntValue() throws Exception {
        org.apache.pdfbox.cos.COSArray cosArray = new org.apache.pdfbox.cos.COSArray();
        org.apache.pdfbox.cos.COSNumber negNum = org.apache.pdfbox.cos.COSNumber.get("-100");
        cosArray.add(negNum);
        int defaultValue = 0;
        int result = cosArray.getInt(0, defaultValue);
        Assertions.assertEquals(-100, result);
    }
}