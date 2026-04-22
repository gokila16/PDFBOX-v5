package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collection;

public class COSArray_addAll_2_Test {

    @Test
    void addAllInsertsElementsAndListModified() throws Exception {
        // Setup
        COSArray cosArray = new COSArray();
        COSInteger int1 = new COSInteger(1L, false);
        cosArray.add(int1);
        cosArray.add(COSInteger.ZERO);
        Collection<COSBase> objectList = new ArrayList<>();
        COSInteger int10 = new COSInteger(10L, false);
        COSInteger int20 = new COSInteger(20L, false);
        objectList.add(int10);
        objectList.add(int20);
        int index = 1;

        // Method calls
        cosArray.addAll(index, objectList);

        // Assertions
        Assertions.assertEquals(4, cosArray.size());
        Assertions.assertEquals(int1, cosArray.get(0));
        Assertions.assertEquals(int10, cosArray.get(1));
        Assertions.assertEquals(int20, cosArray.get(2));
        Assertions.assertEquals(COSInteger.ZERO, cosArray.get(3));
    }

    @Test
    void addAllWithEmptyCollectionDoesNotModifyList() throws Exception {
        // Setup
        COSArray cosArray = new COSArray();
        COSInteger int1 = new COSInteger(1L, false);
        COSInteger int2 = new COSInteger(2L, false);
        cosArray.add(int1);
        cosArray.add(int2);
        Collection<COSBase> objectList = new ArrayList<>();
        int index = 1;

        // Method calls
        cosArray.addAll(index, objectList);

        // Assertions
        Assertions.assertEquals(2, cosArray.size());
        Assertions.assertEquals(int1, cosArray.get(0));
        Assertions.assertEquals(int2, cosArray.get(1));
    }
}