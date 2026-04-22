package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import java.util.Iterator;

public class COSArray_setFloatArray_Test {

    @Test
    public void setFloatArrayWithNonEmptyArray() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSFloat initialFloat1 = new COSFloat(10.0f);
        COSFloat initialFloat2 = new COSFloat(20.0f);
        cosArray.add(initialFloat1);
        cosArray.add(initialFloat2);
        float[] inputFloats = {1.0f, 2.5f, 3.0f};

        // Method calls:
        cosArray.setFloatArray(inputFloats);

        // Assertions:
        Assertions.assertEquals(3, cosArray.size());
        Iterator<COSBase> iterator = cosArray.iterator();
        COSBase firstElement = iterator.next();
        Assertions.assertTrue(firstElement instanceof COSFloat);
        Assertions.assertEquals(1.0f, ((COSFloat) firstElement).floatValue(), 0.001f);
        COSBase secondElement = iterator.next();
        Assertions.assertTrue(secondElement instanceof COSFloat);
        Assertions.assertEquals(2.5f, ((COSFloat) secondElement).floatValue(), 0.001f);
        COSBase thirdElement = iterator.next();
        Assertions.assertTrue(thirdElement instanceof COSFloat);
        Assertions.assertEquals(3.0f, ((COSFloat) thirdElement).floatValue(), 0.001f);
    }

    @Test
    public void setFloatArrayWithEmptyArray() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        COSFloat initialFloat1 = new COSFloat(10.0f);
        COSFloat initialFloat2 = new COSFloat(20.0f);
        cosArray.add(initialFloat1);
        cosArray.add(initialFloat2);
        float[] emptyFloats = {};

        // Method calls:
        cosArray.setFloatArray(emptyFloats);

        // Assertions:
        Assertions.assertEquals(0, cosArray.size());
    }

    @Test
    public void setFloatArrayWithNull() throws Exception {
        // Setup:
        COSArray cosArray = new COSArray();
        float[] nullFloats = (float[]) null;

        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> cosArray.setFloatArray(nullFloats));
    }
}