package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSNull;

public class COSArray_indexOf_Test {

    @Test
    public void indexOfObjectInEmptyArray() throws Exception {
        COSArray array = new COSArray();
        COSBase searchString = new COSString("test");
        int actualIndex = array.indexOf(searchString);
        Assertions.assertEquals(-1, actualIndex);
    }

    @Test
    public void indexOfNonExistingNonNullObjectInNonEmptyArray() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("one"));
        array.add(new COSString("two"));
        COSBase searchString = new COSString("three");
        int actualIndex = array.indexOf(searchString);
        Assertions.assertEquals(-1, actualIndex);
    }

    @Test
    public void indexOfExistingNonNullObjectAtBeginning() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("one"));
        array.add(new COSString("two"));
        COSBase searchString = new COSString("one");
        int actualIndex = array.indexOf(searchString);
        Assertions.assertEquals(0, actualIndex);
    }

    @Test
    public void indexOfExistingNonNullObjectInMiddle() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("one"));
        array.add(new COSString("two"));
        array.add(new COSString("three"));
        COSBase searchString = new COSString("two");
        int actualIndex = array.indexOf(searchString);
        Assertions.assertEquals(1, actualIndex);
    }

    @Test
    public void indexOfExistingNonNullObjectAtEnd() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("one"));
        array.add(new COSString("two"));
        array.add(new COSString("three"));
        COSBase searchString = new COSString("three");
        int actualIndex = array.indexOf(searchString);
        Assertions.assertEquals(2, actualIndex);
    }

    @Test
    public void indexOfNullInArrayWithNullAtBeginning() throws Exception {
        COSArray array = new COSArray();
        array.add(COSNull.NULL);
        array.add(new COSString("one"));
        COSBase searchNull = COSNull.NULL;
        int actualIndex = array.indexOf(searchNull);
        Assertions.assertEquals(0, actualIndex);
    }

    @Test
    public void indexOfNullInArrayWithNullInMiddle() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("one"));
        array.add(COSNull.NULL);
        array.add(new COSString("two"));
        COSBase searchNull = COSNull.NULL;
        int actualIndex = array.indexOf(searchNull);
        Assertions.assertEquals(1, actualIndex);
    }

    @Test
    public void indexOfNullInArrayWithNullAtEnd() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("one"));
        array.add(new COSString("two"));
        array.add(COSNull.NULL);
        COSBase searchNull = COSNull.NULL;
        int actualIndex = array.indexOf(searchNull);
        Assertions.assertEquals(2, actualIndex);
    }

    @Test
    public void indexOfNonNullObjectInArrayContainingNullsButObjectNotFound() throws Exception {
        COSArray array = new COSArray();
        array.add(COSNull.NULL);
        array.add(new COSString("one"));
        COSBase searchString = new COSString("two");
        int actualIndex = array.indexOf(searchString);
        Assertions.assertEquals(-1, actualIndex);
    }

    @Test
    public void indexOfNonNullObjectInArrayContainingNullsAndObjectFoundAfterNull() throws Exception {
        COSArray array = new COSArray();
        array.add(COSNull.NULL);
        array.add(new COSString("one"));
        COSBase searchString = new COSString("one");
        int actualIndex = array.indexOf(searchString);
        Assertions.assertEquals(1, actualIndex);
    }

    @Test
    public void indexOfNullInArrayWithoutNulls() throws Exception {
        COSArray array = new COSArray();
        array.add(new COSString("one"));
        array.add(new COSString("two"));
        COSBase searchNull = COSNull.NULL;
        int actualIndex = array.indexOf(searchNull);
        Assertions.assertEquals(-1, actualIndex);
    }
}