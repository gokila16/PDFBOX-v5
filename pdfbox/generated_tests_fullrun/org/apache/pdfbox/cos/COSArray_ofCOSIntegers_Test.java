package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Assertions;

class COSArray_ofCOSIntegers_Test
{
    @Test
    @DisplayName("ofCOSIntegers_nullListThrowsNPE")
    void ofCOSIntegers_nullListThrowsNPE() throws Exception
    {
        // Setup:
        List<Integer> inputList = null;

        // Method calls:
        // Method call is part of the assertThrows lambda
        // Assertions:
        Assertions.assertThrows(java.lang.NullPointerException.class, () -> org.apache.pdfbox.cos.COSArray.ofCOSIntegers(inputList));
    }

    @Test
    @DisplayName("ofCOSIntegers_emptyList")
    void ofCOSIntegers_emptyList() throws Exception
    {
        // Setup:
        List<Integer> inputList = new java.util.ArrayList<Integer>();

        // Method calls:
        org.apache.pdfbox.cos.COSArray result = org.apache.pdfbox.cos.COSArray.ofCOSIntegers(inputList);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.size());
    }

    @Test
    @DisplayName("ofCOSIntegers_singlePositiveInteger")
    void ofCOSIntegers_singlePositiveInteger() throws Exception
    {
        // Setup:
        List<Integer> inputList = new java.util.ArrayList<Integer>();
        inputList.add(123);

        // Method calls:
        org.apache.pdfbox.cos.COSArray result = org.apache.pdfbox.cos.COSArray.ofCOSIntegers(inputList);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        org.apache.pdfbox.cos.COSBase cosBase = result.get(0);
        Assertions.assertTrue(cosBase instanceof org.apache.pdfbox.cos.COSInteger);
        org.apache.pdfbox.cos.COSInteger cosInteger = (org.apache.pdfbox.cos.COSInteger) cosBase;
        Assertions.assertEquals(123, cosInteger.intValue());
    }

    @Test
    @DisplayName("ofCOSIntegers_multiplePositiveIntegers")
    void ofCOSIntegers_multiplePositiveIntegers() throws Exception
    {
        // Setup:
        List<Integer> inputList = new java.util.ArrayList<Integer>();
        inputList.add(1);
        inputList.add(255);
        inputList.add(1000);

        // Method calls:
        org.apache.pdfbox.cos.COSArray result = org.apache.pdfbox.cos.COSArray.ofCOSIntegers(inputList);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.size());
        org.apache.pdfbox.cos.COSBase cosBase0 = result.get(0);
        Assertions.assertTrue(cosBase0 instanceof org.apache.pdfbox.cos.COSInteger);
        org.apache.pdfbox.cos.COSInteger cosInteger0 = (org.apache.pdfbox.cos.COSInteger) cosBase0;
        Assertions.assertEquals(1, cosInteger0.intValue());
        org.apache.pdfbox.cos.COSBase cosBase1 = result.get(1);
        Assertions.assertTrue(cosBase1 instanceof org.apache.pdfbox.cos.COSInteger);
        org.apache.pdfbox.cos.COSInteger cosInteger1 = (org.apache.pdfbox.cos.COSInteger) cosBase1;
        Assertions.assertEquals(255, cosInteger1.intValue());
        org.apache.pdfbox.cos.COSBase cosBase2 = result.get(2);
        Assertions.assertTrue(cosBase2 instanceof org.apache.pdfbox.cos.COSInteger);
        org.apache.pdfbox.cos.COSInteger cosInteger2 = (org.apache.pdfbox.cos.COSInteger) cosBase2;
        Assertions.assertEquals(1000, cosInteger2.intValue());
    }

    @Test
    @DisplayName("ofCOSIntegers_listWithZero")
    void ofCOSIntegers_listWithZero() throws Exception
    {
        // Setup:
        List<Integer> inputList = new java.util.ArrayList<Integer>();
        inputList.add(0);

        // Method calls:
        org.apache.pdfbox.cos.COSArray result = org.apache.pdfbox.cos.COSArray.ofCOSIntegers(inputList);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        org.apache.pdfbox.cos.COSBase cosBase = result.get(0);
        Assertions.assertTrue(cosBase instanceof org.apache.pdfbox.cos.COSInteger);
        org.apache.pdfbox.cos.COSInteger cosInteger = (org.apache.pdfbox.cos.COSInteger) cosBase;
        Assertions.assertEquals(0, cosInteger.intValue());
    }

    @Test
    @DisplayName("ofCOSIntegers_listWithNegativeInteger")
    void ofCOSIntegers_listWithNegativeInteger() throws Exception
    {
        // Setup:
        List<Integer> inputList = new java.util.ArrayList<Integer>();
        inputList.add(-50);

        // Method calls:
        org.apache.pdfbox.cos.COSArray result = org.apache.pdfbox.cos.COSArray.ofCOSIntegers(inputList);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        org.apache.pdfbox.cos.COSBase cosBase = result.get(0);
        Assertions.assertTrue(cosBase instanceof org.apache.pdfbox.cos.COSInteger);
        org.apache.pdfbox.cos.COSInteger cosInteger = (org.apache.pdfbox.cos.COSInteger) cosBase;
        Assertions.assertEquals(-50, cosInteger.intValue());
    }

    @Test
    @DisplayName("ofCOSIntegers_listWithLargeInteger")
    void ofCOSIntegers_listWithLargeInteger() throws Exception
    {
        // Setup:
        List<Integer> inputList = new java.util.ArrayList<Integer>();
        inputList.add(2147483647); // Integer.MAX_VALUE

        // Method calls:
        org.apache.pdfbox.cos.COSArray result = org.apache.pdfbox.cos.COSArray.ofCOSIntegers(inputList);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.size());
        org.apache.pdfbox.cos.COSBase cosBase = result.get(0);
        Assertions.assertTrue(cosBase instanceof org.apache.pdfbox.cos.COSInteger);
        org.apache.pdfbox.cos.COSInteger cosInteger = (org.apache.pdfbox.cos.COSInteger) cosBase;
        Assertions.assertEquals(2147483647L, cosInteger.longValue());
    }
}