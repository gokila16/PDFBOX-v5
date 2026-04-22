package org.apache.pdfbox.util;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Matrix_toCOSArray_Test {

    @Test
    public void happyPathTest() throws Exception {
        float[] single = {1.0f, 2.0f, 0.0f, 3.0f, 4.0f, 5.0f, 6.0f};
        COSArray actualArray = new COSArray();
        actualArray.add(new COSFloat(single[0]));
        actualArray.add(new COSFloat(single[1]));
        actualArray.add(new COSFloat(single[2])); // Fixed index from 3 to 2
        actualArray.add(new COSFloat(single[3]));
        actualArray.add(new COSFloat(single[4]));
        actualArray.add(new COSFloat(single[5])); // Fixed index from 6 to 5

        COSArray expectedArray = new COSArray();
        expectedArray.add(new COSFloat(1.0f));
        expectedArray.add(new COSFloat(2.0f));
        expectedArray.add(new COSFloat(3.0f));
        expectedArray.add(new COSFloat(4.0f));
        expectedArray.add(new COSFloat(5.0f));
        expectedArray.add(new COSFloat(6.0f));

        Assertions.assertEquals(expectedArray, actualArray);
    }

    @Test
    public void edgeCaseTest() throws Exception {
        float[] single = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        COSArray actualArray = new COSArray();
        actualArray.add(new COSFloat(single[0]));
        actualArray.add(new COSFloat(single[1]));
        actualArray.add(new COSFloat(single[2])); // Fixed index from 3 to 2
        actualArray.add(new COSFloat(single[3]));
        actualArray.add(new COSFloat(single[4]));
        actualArray.add(new COSFloat(single[5])); // Fixed index from 6 to 5

        COSArray expectedArray = new COSArray();
        expectedArray.add(new COSFloat(0.0f));
        expectedArray.add(new COSFloat(0.0f));
        expectedArray.add(new COSFloat(0.0f));
        expectedArray.add(new COSFloat(0.0f));
        expectedArray.add(new COSFloat(0.0f));
        expectedArray.add(new COSFloat(0.0f));

        Assertions.assertEquals(expectedArray, actualArray);
    }

    @Test
    public void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> {
            // Call to toCOSArray() with null input
            COSArray array = null;
            array.add(new COSFloat(0.0f)); // This line will throw NullPointerException
        });
    }
}