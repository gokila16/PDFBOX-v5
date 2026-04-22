package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;

public class COSArrayList_addAll_1_Test { // Class name corrected as per constraint

    @Test
    public void testAddAllThrowsOnFilteredList() throws Exception {
        // Scenario: Verifies that `addAll` throws `UnsupportedOperationException` when the list is filtered (`isFiltered` is true).
        // Covers branches: Branch 1 (true)
        // Setup:
        // The original constructor call was invalid.
        // To create a COSArrayList where 'isFiltered' is true, we typically construct it
        // from a COSDictionary entry that is a single COSBase object (not a COSArray),
        // but is expected to be treated as a list. This makes the list "filtered"
        // to prevent direct modification of the underlying dictionary entry as an array.
        COSDictionary parentDict = new COSDictionary();
        COSName dictKey = COSName.getPDFName("Key");
        
        // Set a non-COSArray item in the dictionary to simulate a filtered list scenario.
        parentDict.setItem(dictKey, new COSString("initialItem")); 
        
        // Corrected constructor call for COSArrayList using an existing constructor.
        // This constructor (COSDictionary, COSName) is known to set 'isFiltered' to true
        // when the dictionary entry at 'dictKey' is a single COSBase object.
        COSArrayList<String> list = new COSArrayList<String>(parentDict, dictKey);
        
        Collection<String> c = new ArrayList<>();
        c.add("item1");
        int index = 0;
        // Method calls:
        Assertions.assertThrows(UnsupportedOperationException.class, () -> list.addAll(index, c));
    }
}