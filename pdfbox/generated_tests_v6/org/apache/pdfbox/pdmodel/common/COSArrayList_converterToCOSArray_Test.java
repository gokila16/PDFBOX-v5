package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.ArrayList;
import java.util.List;

class TestCOSObjectable implements COSObjectable {
    @Override
    public COSBase getCOSObject() {
        return new COSString("Test");
    }
}

public class COSArrayList_converterToCOSArray_Test {

    @Test
    public void testConverterToCOSArrayWithValidCOSObjectableList() throws Exception {
        List<COSObjectable> cosObjectableList = new ArrayList<>();
        cosObjectableList.add(new TestCOSObjectable());
        COSArray result = COSArrayList.converterToCOSArray(cosObjectableList);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(1, result.toCOSStringStringList().size());
    }

    @Test
    public void testConverterToCOSArrayWithNullList() throws Exception {
        COSArray result = COSArrayList.converterToCOSArray((List<?>) null);
        Assertions.assertNull(result);
    }

    @Test
    public void testConverterToCOSArrayWithUnsupportedType() throws Exception {
        List<Object> unsupportedList = new ArrayList<>();
        unsupportedList.add(new Object());
        Assertions.assertThrows(IllegalArgumentException.class, () -> COSArrayList.converterToCOSArray(unsupportedList));
    }
}