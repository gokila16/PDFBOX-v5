package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_toFloatArray_Test {

    @Test
    void happyPathTest() throws Exception {
        COSNumber number1 = COSNumber.get("1.0");
        COSNumber number2 = COSNumber.get("2.0");
        COSNumber number3 = COSNumber.get("3.0");
        COSArray cosArray = new COSArray();
        cosArray.add(number1);
        cosArray.add(number2);
        cosArray.add(number3);
        float[] result = cosArray.toFloatArray();
        Assertions.assertArrayEquals(new float[]{1.0f, 2.0f, 3.0f}, result);
    }

    @Test
    void edgeCaseTest() throws Exception {
        COSNumber number1 = COSNumber.get("4.0");
        COSObjectable nonNumber = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return null;
            }
        };
        COSArray cosArray = new COSArray();
        cosArray.add(number1);
        cosArray.add(nonNumber);
        float[] result = cosArray.toFloatArray();
        Assertions.assertArrayEquals(new float[]{4.0f, 0.0f}, result);
    }

    @Test
    void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> ((COSArray) null).toFloatArray());
    }
}