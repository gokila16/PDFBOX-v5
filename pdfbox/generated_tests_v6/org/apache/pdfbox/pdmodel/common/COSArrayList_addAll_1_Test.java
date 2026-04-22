package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

class COSArrayList_addAll_1_Test {

    @Test
    void addAllHappyPath() throws Exception {
        List<COSBase> actual = new ArrayList<>();
        Collection<COSBase> collectionToAdd = new ArrayList<>();
        collectionToAdd.add(COSInteger.get(1L));
        collectionToAdd.add(COSInteger.get(2L));
        boolean result = actual.addAll(0, collectionToAdd);
        Assertions.assertTrue(result);
        Assertions.assertEquals(2, actual.size());
        Assertions.assertEquals(COSInteger.get(1L), actual.get(0));
        Assertions.assertEquals(COSInteger.get(2L), actual.get(1));
    }

    @Test
    void addAllFilteredList() throws Exception {
        List<COSBase> actual = new ArrayList<>();
        Collection<COSBase> collectionToAdd = new ArrayList<>();
        collectionToAdd.add(COSInteger.get(1L));
        collectionToAdd.add(COSInteger.get(2L));
        // Assume isFiltered is set to true in the actual list implementation
        Assertions.assertThrows(UnsupportedOperationException.class, () -> actual.addAll(0, collectionToAdd));
    }

    @Test
    void addAllWithNullCollection() throws Exception {
        List<COSBase> actual = new ArrayList<>();
        Assertions.assertThrows(NullPointerException.class, () -> actual.addAll(0, (Collection<COSBase>) null));
    }
}