package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class COSArrayList_addAll_0_Test {

    private boolean isFiltered = false;
    private COSDictionary parentDict = null;
    private final ArrayList<COSBase> actual = new ArrayList<>();

    private void setFiltered(boolean filtered) {
        isFiltered = filtered;
    }

    @Test
    void addAllHappyPath() throws Exception {
        Collection<COSBase> collectionToAdd = new ArrayList<>();
        collectionToAdd.add(new COSInteger(1L));
        collectionToAdd.add(new COSString("test"));
        boolean result = actual.addAll(collectionToAdd);
        assertTrue(result);
        assertEquals(2, actual.size());
    }

    @Test
    void addAllFilteredList() throws Exception {
        Collection<COSBase> collectionToAdd = new ArrayList<>();
        collectionToAdd.add(new COSInteger(1L));
        setFiltered(true);
        assertThrows(UnsupportedOperationException.class, () -> actual.addAll(collectionToAdd));
    }

    @Test
    void addAllWithParentDict() throws Exception {
        Collection<COSBase> collectionToAdd = new ArrayList<>();
        collectionToAdd.add(new COSInteger(1L));
        collectionToAdd.add(new COSString("test"));
        parentDict = new COSDictionary();
        boolean result = actual.addAll(collectionToAdd);
        assertTrue(result);
        assertEquals(2, actual.size());
        assertNull(parentDict);
    }
}