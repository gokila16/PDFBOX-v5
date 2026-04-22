package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_toCOSNumberFloatList_Test {

    @Test
    void happyPathTest() throws Exception {
        COSNumber number1 = COSNumber.get("1.0");
        COSNumber number2 = COSNumber.get("2.5");
        COSArray cosArray = new COSArray();
        cosArray.add(number1);
        cosArray.add(number2);
        List<Float> result = cosArray.toCOSNumberFloatList();
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(1.0f, result.get(0));
        Assertions.assertEquals(2.5f, result.get(1));
    }

    @Test
    void mixedContentTest() throws Exception {
        COSNumber number1 = COSNumber.get("3.0");
        COSBase nonNumber = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return null;
            }
        };
        COSArray cosArray = new COSArray();
        cosArray.add(number1);
        cosArray.add(nonNumber);
        List<Float> result = cosArray.toCOSNumberFloatList();
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(3.0f, result.get(0));
        Assertions.assertNull(result.get(1));
    }

    @Test
    void emptyArrayTest() throws Exception {
        COSArray cosArray = new COSArray();
        List<Float> result = cosArray.toCOSNumberFloatList();
        Assertions.assertTrue(result.isEmpty());
    }
}