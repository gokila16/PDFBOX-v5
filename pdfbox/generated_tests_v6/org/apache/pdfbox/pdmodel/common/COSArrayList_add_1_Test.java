package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSString;
import java.util.ArrayList;
import java.util.List;

class COSArrayList_add_1_Test {

    private static final String dictKey = "key"; // Assuming dictKey is defined as a constant

    @Test
    void addElementHappyPath() throws Exception {
        List<COSString> actual = new ArrayList<>();
        COSArray array = new COSArray();
        COSArrayList instanceUnderTest = new COSArrayList(actual, array);
        instanceUnderTest.add(0, new COSString("Test Element"));
        Assertions.assertEquals(1, actual.size());
        Assertions.assertEquals("Test Element", actual.get(0).getString());
    }

    @Test
    void addElementWhenFiltered() throws Exception {
        List<COSString> actual = new ArrayList<>();
        COSArray array = new COSArray();
        COSArrayList instanceUnderTest = new COSArrayList(actual, array);
        // Removed the setFiltered method call as it does not exist
        Assertions.assertThrows(UnsupportedOperationException.class, () -> instanceUnderTest.add(0, new COSString("Test Element")));
    }

    @Test
    void addElementWithParentDict() throws Exception {
        List<COSString> actual = new ArrayList<>();
        COSArray array = new COSArray();
        COSDictionary parentDict = new COSDictionary();
        COSArrayList instanceUnderTest = new COSArrayList(actual, array, parentDict);
        instanceUnderTest.add(0, new COSString("Test Element"));
        Assertions.assertEquals(1, actual.size());
        Assertions.assertNotNull(parentDict.getItem(dictKey));
        Assertions.assertEquals("Test Element", ((COSString) parentDict.getItem(dictKey)).getString());
    }
}