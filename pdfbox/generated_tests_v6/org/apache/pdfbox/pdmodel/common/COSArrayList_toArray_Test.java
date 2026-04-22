package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class COSArrayList_toArray_Test {

    @Test
    public void happyPathToArrayTest() throws Exception {
        COSArray actual = new COSArray();
        actual.add(new COSInteger(1L, false)); // Added boolean argument
        actual.add(new COSFloat(2.0f));
        actual.add(new COSString("test"));
        COSBase[] expectedArray = new COSBase[3];
        COSBase[] resultArray = actual.toArray(expectedArray);
        assertArrayEquals(expectedArray, resultArray);
    }

    @Test
    public void edgeCaseToArrayTest() throws Exception {
        COSArray actual = new COSArray();
        COSBase[] expectedArray = new COSBase[0];
        COSBase[] resultArray = actual.toArray(expectedArray);
        assertArrayEquals(expectedArray, resultArray);
    }

    @Test
    public void nullArrayInputTest() throws Exception {
        COSArray actual = new COSArray();
        assertThrows(NullPointerException.class, () -> actual.toArray(null));
    }
}