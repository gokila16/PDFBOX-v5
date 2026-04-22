package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSArray_toCOSNameStringList_Test {

    @Test
    void happyPathTest() throws Exception {
        COSName name1 = new COSName("Name1");
        COSName name2 = new COSName("Name2");
        List<COSObjectable> objects = new ArrayList<>();
        objects.add(name1);
        objects.add(name2);
        COSArray cosArray = new COSArray(objects);
        List<String> result = cosArray.toCOSNameStringList();
        Assertions.assertEquals(List.of("Name1", "Name2"), result);
    }

    @Test
    void emptyArrayTest() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        COSArray cosArray = new COSArray(objects);
        List<String> result = cosArray.toCOSNameStringList();
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void nullInputTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> ((COSArray) null).toCOSNameStringList());
    }
}