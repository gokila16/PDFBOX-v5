package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class COSArrayList_removeAll_Test {

    private final COSArray actual = new COSArray();

    @Test
    public void removeAllHappyPath() throws Exception {
        List<COSBase> array = new ArrayList<>();
        COSBase item1 = new COSInteger(1L);
        COSBase item2 = new COSInteger(2L);
        array.add(item1);
        array.add(item2);
        Collection<COSBase> collectionToRemove = new ArrayList<>();
        collectionToRemove.add(item1);
        boolean result = actual.removeAll(collectionToRemove);
        Assertions.assertTrue(result);
        Assertions.assertFalse(array.contains(item1));
        Assertions.assertTrue(array.contains(item2));
    }

    @Test
    public void removeAllEdgeCaseEmptyCollection() throws Exception {
        List<COSBase> array = new ArrayList<>();
        Collection<COSBase> emptyCollection = new ArrayList<>();
        boolean result = actual.removeAll(emptyCollection);
        Assertions.assertFalse(result);
        Assertions.assertTrue(array.isEmpty());
    }

    @Test
    public void removeAllWithNullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> actual.removeAll(null));
    }
}