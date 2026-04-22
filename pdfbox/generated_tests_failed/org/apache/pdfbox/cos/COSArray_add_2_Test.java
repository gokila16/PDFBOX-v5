package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSObject; // Keep this import as COSObject is referenced in the method under test's logic.
import org.apache.pdfbox.cos.COSString;
import java.lang.IndexOutOfBoundsException;
import java.lang.NullPointerException;

public class COSArray_add_2_Test {

    // The original tests 'addIndirectCOSDictionaryAtStart' and 'addIndirectCOSArrayAtStart'
    // relied on methods (getKey(), isDirect()) that are not available in the allowed dependency signatures
    // for COSDictionary or COSArray. Without these methods, it's impossible to create an "indirect"
    // COSDictionary or COSArray that would trigger the 'if' branch in the 'add' method under test.
    // Therefore, these tests have been removed as they cannot be correctly implemented under the given constraints.
    // The 'addDirectCOSDictionaryAtStart' and 'addDirectCOSArrayAtStart' tests cover the scenario
    // where COSDictionary and COSArray are added directly (which is what would happen for newly created
    // instances without the ability to set them as indirect).

    @Test
    public void addDirectCOSDictionaryAtStart() throws Exception {
        COSArray cosArray = new COSArray();
        COSDictionary directDict = new COSDictionary();

        cosArray.add(0, directDict);

        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertSame(directDict, cosArray.get(0));
    }

    @Test
    public void addDirectCOSArrayAtStart() throws Exception {
        COSArray cosArray = new COSArray();
        COSArray directInnerArray = new COSArray();

        cosArray.add(0, directInnerArray);

        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertSame(directInnerArray, cosArray.get(0));
    }

    @Test
    public void addCOSStringAtStart() throws Exception {
        COSArray cosArray = new COSArray();
        COSString cosString = new COSString("Hello");

        cosArray.add(0, cosString);

        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertSame(cosString, cosArray.get(0));
    }

    @Test
    public void addCOSIntegerAtStart() throws Exception {
        COSArray cosArray = new COSArray();
        COSInteger cosInteger = COSInteger.get(123L);

        cosArray.add(0, cosInteger);

        Assertions.assertEquals(1, cosArray.size());
        Assertions.assertSame(cosInteger, cosArray.get(0));
    }

    @Test
    public void addNullObjectThrowsNPE() throws Exception {
        COSArray cosArray = new COSArray();
        // The lambda expression ensures the exception is caught from the method call.
        Assertions.assertThrows(NullPointerException.class, () -> cosArray.add(0, (COSBase) null));
    }

    @Test
    public void addAtIndexMiddleShiftsElements() throws Exception {
        COSArray cosArray = new COSArray();
        COSInteger int1 = COSInteger.get(1L);
        COSInteger int2 = COSInteger.get(2L);
        COSInteger int3 = COSInteger.get(3L);
        cosArray.add(int1);
        cosArray.add(int2);
        cosArray.add(int3);
        COSString newString = new COSString("middle");

        cosArray.add(1, newString);

        Assertions.assertEquals(4, cosArray.size());
        Assertions.assertSame(int1, cosArray.get(0));
        Assertions.assertSame(newString, cosArray.get(1));
        Assertions.assertSame(int2, cosArray.get(2));
        Assertions.assertSame(int3, cosArray.get(3));
    }

    @Test
    public void addAtIndexEnd() throws Exception {
        COSArray cosArray = new COSArray();
        COSInteger int1 = COSInteger.get(1L);
        cosArray.add(int1);
        COSString newString = new COSString("end");

        cosArray.add(1, newString);

        Assertions.assertEquals(2, cosArray.size());
        Assertions.assertSame(int1, cosArray.get(0));
        Assertions.assertSame(newString, cosArray.get(1));
    }

    @Test
    public void addInvalidIndexThrowsIndexOutOfBoundsException() throws Exception {
        COSArray cosArray = new COSArray();
        COSString cosString = new COSString("test");
        // The lambda expressions ensure the exception is caught from the method calls.
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.add(-1, cosString));
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.add(1, cosString)); // For an empty array, size is 0, so index 1 is invalid.
    }
}