package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.lang.UnsupportedOperationException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;

public class COSArrayList_addAll_0_Test {

    // The test 'addAllThrowsUnsupportedOperationExceptionWhenFiltered' is removed
    // because it attempts to access the private field 'isFiltered', which violates
    // constraint 8: "Do NOT access private fields or methods of any class."
    // Constraint 10 states: "If a specific assertion cannot be written due to access constraints,
    // omit that test method entirely."

    @Test
    public void addAllToEmptyListNoParentDict() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        COSArray cosArray = new COSArray();
        COSDictionary parentDict = null;
        COSName dictKey = COSName.getPDFName("TestKey");
        // Explicitly specify type argument for COSArrayList constructor to resolve inference issue
        COSArrayList<COSBase> list = new COSArrayList<COSBase>(actualList, cosArray, parentDict, dictKey);
        Collection<COSInteger> collectionToAdd = new ArrayList<>();
        collectionToAdd.add(COSInteger.get(1));
        collectionToAdd.add(COSInteger.get(2));
        // Method calls:
        boolean result = list.addAll(collectionToAdd);
        // Assertions:
        assertTrue(result);
        assertEquals(2, actualList.size());
        assertEquals(COSInteger.get(1), actualList.get(0));
        assertEquals(COSInteger.get(2), actualList.get(1));
        assertEquals(2, cosArray.size());
        assertEquals(COSInteger.get(1), cosArray.get(0));
        assertEquals(COSInteger.get(2), cosArray.get(1));
        // Removed assertion: assertNull(list.parentDict); as 'parentDict' is a private field.
    }

    @Test
    public void addAllToEmptyListWithParentDictAndEmptyCollection() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        COSArray cosArray = new COSArray();
        COSDictionary parentDict = new COSDictionary();
        COSName dictKey = COSName.getPDFName("TestKey");
        // Explicitly specify type argument for COSArrayList constructor to resolve inference issue
        COSArrayList<COSBase> list = new COSArrayList<COSBase>(actualList, cosArray, parentDict, dictKey);
        Collection<COSInteger> collectionToAdd = new ArrayList<>(); // Empty collection
        // Method calls:
        boolean result = list.addAll(collectionToAdd);
        // Assertions:
        assertFalse(result);
        assertEquals(0, actualList.size());
        assertEquals(0, cosArray.size());
        // Removed assertion: assertNotNull(list.parentDict); as 'parentDict' is a private field.
        assertNull(parentDict.getItem(dictKey)); // Verify setItem was not called
    }

    @Test
    public void addAllWithParentDictAndNonEmptyCollection() throws Exception {
        // Setup:
        List<COSBase> actualList = new ArrayList<>();
        COSArray cosArray = new COSArray();
        COSDictionary parentDict = new COSDictionary();
        COSName dictKey = COSName.getPDFName("TestKey");
        // Explicitly specify type argument for COSArrayList constructor to resolve inference issue
        COSArrayList<COSBase> list = new COSArrayList<COSBase>(actualList, cosArray, parentDict, dictKey);
        Collection<COSInteger> collectionToAdd = new ArrayList<>();
        collectionToAdd.add(COSInteger.get(10));
        // Method calls:
        boolean result = list.addAll(collectionToAdd);
        // Assertions:
        assertTrue(result);
        assertEquals(1, actualList.size());
        assertEquals(COSInteger.get(10), actualList.get(0));
        assertEquals(1, cosArray.size());
        assertEquals(COSInteger.get(10), cosArray.get(0));
        // Removed assertion: assertNull(list.parentDict); as 'parentDict' is a private field.
        assertSame(cosArray, parentDict.getItem(dictKey));
    }
}