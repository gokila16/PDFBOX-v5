package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.COSDictionary;
import org.apache.pdfbox.pdmodel.common.COSString;
import org.apache.pdfbox.pdmodel.common.COSBase;
import org.apache.pdfbox.pdmodel.common.COSInteger;

class COSArrayList_set_Test {

    private COSArrayList<COSObjectable> cosArrayList;
    private COSDictionary parentDictionary;
    private final String dictKey = "testKey";

    @BeforeEach
    void setUp() {
        parentDictionary = new COSDictionary();
        cosArrayList = new COSArrayList<>(new ArrayList<>(), parentDictionary, dictKey);
    }

    @Test
    void testSet_ValidElement_UpdatesElement() {
        COSString initialElement = new COSString("Initial");
        cosArrayList.add(initialElement);

        COSString newElement = new COSString("Updated");
        cosArrayList.set(0, newElement);

        assertEquals(newElement, cosArrayList.get(0), "The element at index 0 should be updated to the new element.");
    }

    @Test
    void testSet_EmptyList_ThrowsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
            cosArrayList.set(0, new COSString("ShouldFail"));
        }, "Setting an element in an empty list should throw an exception.");
    }

    @Test
    void testSet_NonStringElement_UpdatesElement() {
        COSObjectable initialElement = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return new COSInteger(1);
            }
        };
        cosArrayList.add(initialElement);

        COSObjectable newElement = new COSObjectable() {
            @Override
            public COSBase getCOSObject() {
                return new COSInteger(2);
            }
        };
        cosArrayList.set(0, newElement);

        assertEquals(newElement.getCOSObject(), cosArrayList.get(0).getCOSObject(), "The element at index 0 should be updated to the new non-string element.");
    }

    @Test
    void testSet_ParentDictionaryUpdates() {
        COSString initialElement = new COSString("Initial");
        cosArrayList.add(initialElement);

        COSString newElement = new COSString("Updated");
        cosArrayList.set(0, newElement);

        assertEquals(newElement, parentDictionary.getItem(dictKey), "The parent dictionary should be updated with the new element at index 0.");
    }
}