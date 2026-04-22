package org.apache.pdfbox.cos;

import org.junit.jupiter.api.*;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSInteger;

import static org.junit.jupiter.api.Assertions.*;

class COSArray_addAll_1_Test {

    @Test
    void addAllWithNullObjectList() throws Exception {
        // Setup:
        COSArray receiverArray = new COSArray();
        COSInteger initialElement = COSInteger.get(100);
        receiverArray.add(initialElement);

        // Method calls:
        receiverArray.addAll((COSArray) null);

        // Assertions:
        assertEquals(1, receiverArray.size());
        assertSame(initialElement, receiverArray.get(0));
    }

    @Test
    void addAllWithEmptyObjectList() throws Exception {
        // Setup:
        COSArray receiverArray = new COSArray();
        COSInteger initialElement = COSInteger.get(100);
        receiverArray.add(initialElement);
        COSArray emptyArray = new COSArray();

        // Method calls:
        receiverArray.addAll(emptyArray);

        // Assertions:
        assertEquals(1, receiverArray.size());
        assertSame(initialElement, receiverArray.get(0));
    }

    @Test
    void addAllWithNonEmptyObjectList() throws Exception {
        // Setup:
        COSArray receiverArray = new COSArray();
        COSInteger initialElement = COSInteger.get(100);
        receiverArray.add(initialElement);
        COSArray sourceArray = new COSArray();
        COSInteger int1 = COSInteger.get(1);
        COSInteger int2 = COSInteger.get(2);
        sourceArray.add(int1);
        sourceArray.add(int2);

        // Method calls:
        receiverArray.addAll(sourceArray);

        // Assertions:
        assertEquals(3, receiverArray.size());
        assertSame(initialElement, receiverArray.get(0));
        assertSame(int1, receiverArray.get(1));
        assertSame(int2, receiverArray.get(2));
    }
}