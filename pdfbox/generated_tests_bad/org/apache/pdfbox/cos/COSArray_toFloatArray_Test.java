package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSString;

class COSArray_toFloatArray_Test
{
    @Test
    void toFloatArray_emptyArray() throws Exception
    {
        // Setup:
        COSArray cosArray = new COSArray();
        // For the purpose of this test, assume:
        // cosArray.size() returns 0.
        // cosArray.getObject(any int) would throw IndexOutOfBoundsException.

        // Method calls:
        float[] result = cosArray.toFloatArray();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    void toFloatArray_onlyNumbers() throws Exception
    {
        // Setup:
        COSNumber number1 = COSNumber.get("1.5");
        COSNumber number2 = COSNumber.get("2.0");
        COSNumber number3 = COSNumber.get("-3.7");
        COSArray cosArray = new COSArray();
        cosArray.add(number1);
        cosArray.add(number2);
        cosArray.add(number3);
        // For the purpose of this test, assume:
        // cosArray.size() returns 3.
        // cosArray.getObject(0) returns number1.
        // cosArray.getObject(1) returns number2.
        // cosArray.getObject(2) returns number3.

        // Method calls:
        float[] result = cosArray.toFloatArray();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertEquals(1.5f, result[0], 0.001f);
        Assertions.assertEquals(2.0f, result[1], 0.001f);
        Assertions.assertEquals(-3.7f, result[2], 0.001f);
    }

    @Test
    void toFloatArray_mixedContent() throws Exception
    {
        // Setup:
        COSNumber number1 = COSNumber.get("10.0");
        COSNumber number2 = COSNumber.get("20.0");
        COSBase nonNumber1 = new COSString("hello"); // Construct a COSBase instance that is not a COSNumber (e.g., COSString, COSName).
        COSBase nonNumber2 = new COSName("SomeName"); // Construct a COSBase instance that is not a COSNumber.
        COSArray cosArray = new COSArray();
        cosArray.add(number1);
        cosArray.add(nonNumber1);
        cosArray.add(number2);
        cosArray.add(nonNumber2);
        // For the purpose of this test, assume:
        // cosArray.size() returns 4.
        // cosArray.getObject(0) returns number1.
        // cosArray.getObject(1) returns nonNumber1.
        // cosArray.getObject(2) returns number2.
        // cosArray.getObject(3) returns nonNumber2.

        // Method calls:
        float[] result = cosArray.toFloatArray();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertEquals(4, result.length);
        Assertions.assertEquals(10.0f, result[0], 0.001f);
        Assertions.assertEquals(0.0f, result[1], 0.001f);
        Assertions.assertEquals(20.0f, result[2], 0.001f);
        Assertions.assertEquals(0.0f, result[3], 0.001f);
    }
}