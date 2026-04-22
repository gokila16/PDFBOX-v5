package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.Collection;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_addAll_2_Test {

    @Test
    void addAllAtMiddleIndexModifiesArray() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(10));
        cosArray.add(COSInteger.get(20));
        cosArray.add(COSInteger.get(30));
        Collection<COSBase> objectList = new ArrayList<>();
        objectList.add(COSInteger.get(100));
        objectList.add(COSInteger.get(200));
        int index = 1;
        // Method calls:
        cosArray.addAll(index, objectList);
        // Assertions:
        Assertions.assertEquals(5, cosArray.size());
        Assertions.assertSame(COSInteger.get(10), cosArray.get(0));
        Assertions.assertSame(COSInteger.get(100), cosArray.get(1));
        Assertions.assertSame(COSInteger.get(200), cosArray.get(2));
        Assertions.assertSame(COSInteger.get(20), cosArray.get(3));
        Assertions.assertSame(COSInteger.get(30), cosArray.get(4));
    }

    @Test
    void addAllAtStartIndexModifiesArray() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(10));
        cosArray.add(COSInteger.get(20));
        Collection<COSBase> objectList = new ArrayList<>();
        objectList.add(COSInteger.get(100));
        objectList.add(COSInteger.get(200));
        int index = 0;
        // Method calls:
        cosArray.addAll(index, objectList);
        // Assertions:
        Assertions.assertEquals(4, cosArray.size());
        Assertions.assertSame(COSInteger.get(100), cosArray.get(0));
        Assertions.assertSame(COSInteger.get(200), cosArray.get(1));
        Assertions.assertSame(COSInteger.get(10), cosArray.get(2));
        Assertions.assertSame(COSInteger.get(20), cosArray.get(3));
    }

    @Test
    void addAllAtEndIndexModifiesArray() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(10));
        cosArray.add(COSInteger.get(20));
        Collection<COSBase> objectList = new ArrayList<>();
        objectList.add(COSInteger.get(100));
        objectList.add(COSInteger.get(200));
        int index = cosArray.size();
        // Method calls:
        cosArray.addAll(index, objectList);
        // Assertions:
        Assertions.assertEquals(4, cosArray.size());
        Assertions.assertSame(COSInteger.get(10), cosArray.get(0));
        Assertions.assertSame(COSInteger.get(20), cosArray.get(1));
        Assertions.assertSame(COSInteger.get(100), cosArray.get(2));
        Assertions.assertSame(COSInteger.get(200), cosArray.get(3));
    }

    @Test
    void addAllEmptyCollectionDoesNotModifyArray() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(10));
        cosArray.add(COSInteger.get(20));
        int initialSize = cosArray.size();
        Collection<COSBase> objectList = new ArrayList<>();
        int index = 1;
        // Method calls:
        cosArray.addAll(index, objectList);
        // Assertions:
        Assertions.assertEquals(initialSize, cosArray.size());
        Assertions.assertSame(COSInteger.get(10), cosArray.get(0));
        Assertions.assertSame(COSInteger.get(20), cosArray.get(1));
    }

    @Test
    void addAllWithNegativeIndexThrowsIndexOutOfBoundsException() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        Collection<COSBase> objectList = new ArrayList<>();
        objectList.add(COSInteger.get(100));
        int index = -1;
        // Method calls:
        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.addAll(index, objectList));
    }

    @Test
    void addAllWithIndexGreaterThanSizeThrowsIndexOutOfBoundsException() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        cosArray.add(COSInteger.get(10));
        Collection<COSBase> objectList = new ArrayList<>();
        objectList.add(COSInteger.get(100));
        int index = cosArray.size() + 1;
        // Method calls:
        // Assertions:
        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> cosArray.addAll(index, objectList));
    }

    @Test
    void addAllWithNullCollectionThrowsNullPointerException() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        int index = 0;
        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> cosArray.addAll(index, (Collection<COSBase>) null));
    }
}