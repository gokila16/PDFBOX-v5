package org.apache.pdfbox.pdmodel.common.function;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRange;

public class PDFunctionType0_getDecodeForParameter_Test
{
    // Assuming PDFunctionType0 is available on the classpath and has the necessary constructor and method.

    @Test
    void getDecodeForParameterReturnsNullWhenDecodeValuesIsNull() throws Exception
    {
        // Setup:
        PDFunctionType0 instance = new PDFunctionType0((COSDictionary) null);
        int paramNum = 0;

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getDecodeForParameterReturnsNullWhenDecodeValuesIsEmpty() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray decodeArray = new COSArray();
        dictionary.setItem(COSName.DECODE, decodeArray);
        PDFunctionType0 instance = new PDFunctionType0(dictionary);
        int paramNum = 0;

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getDecodeForParameterThrowsIndexOutOfBoundsWhenDecodeValuesSizeIsBarelySufficient() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray decodeArray = new COSArray();
        decodeArray.add(COSInteger.get(10)); // Size is 1
        dictionary.setItem(COSName.DECODE, decodeArray);
        PDFunctionType0 instance = new PDFunctionType0(dictionary);
        int paramNum = 0; // paramNum * 2 + 1 = 1. Condition is met.

        // Method calls & Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> instance.getDecodeForParameter(paramNum));
    }

    @Test
    void getDecodeForParameterReturnsPDRangeForParamZero() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray decodeArray = new COSArray();
        decodeArray.add(COSInteger.get(10));
        decodeArray.add(COSInteger.get(20));
        dictionary.setItem(COSName.DECODE, decodeArray);
        PDFunctionType0 instance = new PDFunctionType0(dictionary);
        int paramNum = 0;

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(10.0f, result.getMin(), 0.001f);
        Assertions.assertEquals(20.0f, result.getMax(), 0.001f);
    }

    @Test
    void getDecodeForParameterReturnsPDRangeForHigherParamNum() throws Exception
    {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSArray decodeArray = new COSArray();
        decodeArray.add(COSInteger.get(0));
        decodeArray.add(COSInteger.get(1));
        decodeArray.add(COSInteger.get(100));
        decodeArray.add(COSInteger.get(200));
        decodeArray.add(COSInteger.get(300)); // Add extra to ensure size is > paramNum*2+1
        dictionary.setItem(COSName.DECODE, decodeArray);
        PDFunctionType0 instance = new PDFunctionType0(dictionary);
        int paramNum = 1; // paramNum * 2 + 1 = 3. Array size 4 is sufficient.

        // Method calls:
        PDRange result = instance.getDecodeForParameter(paramNum);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(100.0f, result.getMin(), 0.001f);
        Assertions.assertEquals(200.0f, result.getMax(), 0.001f);
    }
}