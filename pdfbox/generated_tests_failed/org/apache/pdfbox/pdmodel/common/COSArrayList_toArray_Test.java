package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSNull;
import org.apache.pdfbox.cos.COSArray; // Added this import

public class COSArrayList_toArray_Test
{
    @Test
    public void toArrayWithNullArray() throws Exception
    {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        // Fix: COSArrayList constructor requires a List and a COSArray
        COSArrayList list = new COSArrayList(actualList, new COSArray());
        COSBase[] nullArray = null;

        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> list.toArray(nullArray));
    }

    @Test
    public void toArrayWithEmptyListAndEmptyArray() throws Exception
    {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        // Fix: COSArrayList constructor requires a List and a COSArray
        COSArrayList list = new COSArrayList(actualList, new COSArray());
        COSBase[] emptyArray = new COSBase[0];

        // Method calls:
        // Fix: Add explicit cast as the compiler reports incompatible types
        COSBase[] result = (COSBase[]) list.toArray(emptyArray);

        // Assertions:
        Assertions.assertSame(emptyArray, result);
        Assertions.assertEquals(0, result.length);
    }

    @Test
    public void toArrayWithEmptyListAndLargerArray() throws Exception
    {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        // Fix: COSArrayList constructor requires a List and a COSArray
        COSArrayList list = new COSArrayList(actualList, new COSArray());
        COSBase[] largerArray = new COSBase[2];
        // Fix: COSInteger constructor requires long and boolean
        largerArray[0] = new COSInteger(1L);
        largerArray[1] = new COSString("test");

        // Method calls:
        // Fix: Add explicit cast as the compiler reports incompatible types
        COSBase[] result = (COSBase[]) list.toArray(largerArray);

        // Assertions:
        Assertions.assertSame(largerArray, result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertNull(result[0]);
        Assertions.assertEquals(new COSString("test"), result[1]);
    }

    @Test
    public void toArrayWithPopulatedListAndExactSizeArray() throws Exception
    {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        // Fix: COSInteger constructor requires long and boolean
        COSInteger int1 = new COSInteger(10L);
        COSString str1 = new COSString("hello");
        actualList.add(int1);
        actualList.add(str1);
        // Fix: COSArrayList constructor requires a List and a COSArray
        COSArrayList list = new COSArrayList(actualList, new COSArray());
        COSBase[] exactSizeArray = new COSBase[2];

        // Method calls:
        // Fix: Add explicit cast as the compiler reports incompatible types
        COSBase[] result = (COSBase[]) list.toArray(exactSizeArray);

        // Assertions:
        Assertions.assertSame(exactSizeArray, result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertSame(int1, result[0]);
        Assertions.assertSame(str1, result[1]);
    }

    @Test
    public void toArrayWithPopulatedListAndLargeEnoughArrayWithNullTermination() throws Exception
    {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        // Fix: COSInteger constructor requires long and boolean
        COSInteger int1 = new COSInteger(10L);
        COSString str1 = new COSString("hello");
        actualList.add(int1);
        actualList.add(str1);
        // Fix: COSArrayList constructor requires a List and a COSArray
        COSArrayList list = new COSArrayList(actualList, new COSArray());
        COSBase[] largeEnoughArray = new COSBase[3];
        largeEnoughArray[2] = COSNull.NULL;

        // Method calls:
        // Fix: Add explicit cast as the compiler reports incompatible types
        COSBase[] result = (COSBase[]) list.toArray(largeEnoughArray);

        // Assertions:
        Assertions.assertSame(largeEnoughArray, result);
        Assertions.assertEquals(3, result.length);
        Assertions.assertSame(int1, result[0]);
        Assertions.assertSame(str1, result[1]);
        Assertions.assertNull(result[2]);
    }

    @Test
    public void toArrayWithPopulatedListAndTooSmallArray() throws Exception
    {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        // Fix: COSInteger constructor requires long and boolean
        COSInteger int1 = new COSInteger(10L);
        COSString str1 = new COSString("hello");
        actualList.add(int1);
        actualList.add(str1);
        // Fix: COSArrayList constructor requires a List and a COSArray
        COSArrayList list = new COSArrayList(actualList, new COSArray());
        COSBase[] tooSmallArray = new COSBase[1];
        tooSmallArray[0] = COSNull.NULL;

        // Method calls:
        // Fix: Add explicit cast as the compiler reports incompatible types
        COSBase[] result = (COSBase[]) list.toArray(tooSmallArray);

        // Assertions:
        Assertions.assertNotSame(tooSmallArray, result);
        Assertions.assertEquals(2, result.length);
        Assertions.assertSame(int1, result[0]);
        Assertions.assertSame(str1, result[1]);
        Assertions.assertSame(COSNull.NULL, tooSmallArray[0]);
    }
}