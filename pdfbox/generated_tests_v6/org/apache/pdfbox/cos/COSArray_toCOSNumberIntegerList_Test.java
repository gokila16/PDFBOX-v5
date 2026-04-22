package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class COSArray_toCOSNumberIntegerList_Test {

    @Test
    void happyPathTest() throws Exception {
        COSArray value = new COSArray();
        value.add(COSNumber.get("1"));
        value.add(COSNumber.get("2"));
        value.add(COSNumber.get("3"));
        List<Integer> result = value.toCOSNumberIntegerList();
        assertEquals(Arrays.asList(1, 2, 3), result);
    }

    @Test
    void mixedContentTest() throws Exception {
        COSArray value = new COSArray();
        value.add(COSNumber.get("1"));
        value.add(new COSObjectable() {
            // Implement required methods here
            @Override
            public COSBase getCOSObject() {
                return null;
            }
        });
        value.add(COSNumber.get("2"));
        List<Integer> result = value.toCOSNumberIntegerList();
        assertEquals(Arrays.asList(1, null, 2), result);
    }

    @Test
    void emptyArrayTest() throws Exception {
        COSArray value = new COSArray();
        List<Integer> result = value.toCOSNumberIntegerList();
        assertTrue(result.isEmpty());
    }
}