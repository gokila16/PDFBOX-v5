package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class COSArray_toFloatArray_Test
{
    // Assuming COSArray, COSNumber, COSBoolean, COSNull, COSString are available in this package
    // and have the necessary constructors/static methods as used in the test plan.

    @Test
    void toFloatArrayFromEmptyArray() throws Exception
    {
        COSArray cosArray = new COSArray();
        float[] result = cosArray.toFloatArray();
        assertArrayEquals(new float[0], result, 0.0001f);
    }

    @Test
    void toFloatArrayWithOnlyNumbers() throws Exception
    {
        COSArray cosArray = new COSArray();
        COSNumber num1 = COSNumber.get("1.5");
        COSNumber num2 = COSNumber.get("-2.0");
        COSNumber num3 = COSNumber.get("3");
        cosArray.add(num1);
        cosArray.add(num2);
        cosArray.add(num3);
        float[] result = cosArray.toFloatArray();
        assertArrayEquals(new float[]{1.5f, -2.0f, 3.0f}, result, 0.0001f);
    }

    @Test
    void toFloatArrayWithMixedElements() throws Exception
    {
        COSArray cosArray = new COSArray();
        COSNumber num1 = COSNumber.get("10.0");
        COSBoolean bool = COSBoolean.TRUE; // A non-COSNumber COSBase
        COSNumber num2 = COSNumber.get("20");
        COSNull cosNull = COSNull.NULL; // Another non-COSNumber COSBase
        cosArray.add(num1);
        cosArray.add(bool);
        cosArray.add(num2);
        cosArray.add(cosNull);
        float[] result = cosArray.toFloatArray();
        assertArrayEquals(new float[]{10.0f, 0.0f, 20.0f, 0.0f}, result, 0.0001f);
    }

    @Test
    void toFloatArrayWithSingleNumber() throws Exception
    {
        COSArray cosArray = new COSArray();
        COSNumber num = COSNumber.get("42.7");
        cosArray.add(num);
        float[] result = cosArray.toFloatArray();
        assertArrayEquals(new float[]{42.7f}, result, 0.0001f);
    }

    @Test
    void toFloatArrayWithSingleNonNumber() throws Exception
    {
        COSArray cosArray = new COSArray();
        COSString str = new COSString("hello"); // A non-COSNumber COSBase
        cosArray.add(str);
        float[] result = cosArray.toFloatArray();
        assertArrayEquals(new float[]{0.0f}, result, 0.0001f);
    }
}