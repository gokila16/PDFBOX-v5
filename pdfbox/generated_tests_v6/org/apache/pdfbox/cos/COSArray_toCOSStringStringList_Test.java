package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSArray_toCOSStringStringList_Test {

    @Test
    public void happyPathTest() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        objects.add(COSString.parseHex("48656c6c6f")); // "Hello"
        objects.add(COSString.parseHex("576f726c64")); // "World"
        List<String> result = ((COSArray) new COSArray(objects)).toCOSStringStringList();
        Assertions.assertEquals(List.of("Hello", "World"), result);
    }

    @Test
    public void emptyArrayTest() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        List<String> result = ((COSArray) new COSArray(objects)).toCOSStringStringList();
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void invalidTypeTest() throws Exception {
        List<COSObjectable> objects = new ArrayList<>();
        objects.add((COSObjectable) new Object()); // Placeholder for non-COSString object
        Assertions.assertThrows(NullPointerException.class, () -> ((COSArray) new COSArray(objects)).toCOSStringStringList());
    }
}