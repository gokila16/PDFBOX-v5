package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSFloat;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_setFloatArray_Test {

    @Test
    void setFloatArray_happyPath() throws Exception {
        COSArray cosArray = new COSArray();
        float[] inputArray = new float[]{1.0f, 2.0f, 3.0f};
        cosArray.setFloatArray(inputArray);
        Assertions.assertEquals(3, cosArray.size());
        Assertions.assertEquals(1.0f, ((COSFloat) cosArray.get(0)).floatValue());
        Assertions.assertEquals(2.0f, ((COSFloat) cosArray.get(1)).floatValue());
        Assertions.assertEquals(3.0f, ((COSFloat) cosArray.get(2)).floatValue());
    }

    @Test
    void setFloatArray_emptyArray() throws Exception {
        COSArray cosArray = new COSArray();
        float[] inputArray = new float[]{};
        cosArray.setFloatArray(inputArray);
        Assertions.assertEquals(0, cosArray.size());
    }

    @Test
    void setFloatArray_nullInput() throws Exception {
        COSArray cosArray = new COSArray();
        Assertions.assertThrows(NullPointerException.class, () -> cosArray.setFloatArray(null));
    }
}