package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

class COSArrayList_add_1_Test {

    private COSArrayList<String> cosArrayList;
    private List<COSObjectable> mockParentDict;

    @BeforeEach
    void setUp() {
        // Initialize the COSArrayList with a mock parent dictionary
        mockParentDict = new ArrayList<>();
        cosArrayList = new COSArrayList<>(new ArrayList<>(), mockParentDict, false);
    }

    @Test
    void testAddElementAtValidIndex() {
        // Given
        String elementToAdd = "Test Element";
        int indexToAdd = 0;

        // When
        cosArrayList.add(indexToAdd, elementToAdd);

        // Then
        assertEquals(1, cosArrayList.size(), "Size of COSArrayList should be 1 after adding an element.");
        assertEquals(elementToAdd, cosArrayList.get(indexToAdd), "The element at the specified index should match the added element.");
    }

    @Test
    void testAddElementWithParentDict() {
        // Given
        String elementToAdd = "Element with Parent Dict";
        int indexToAdd = 0;

        // When
        cosArrayList.add(indexToAdd, elementToAdd);

        // Then
        assertEquals(1, cosArrayList.size(), "Size of COSArrayList should be 1 after adding an element.");
        assertNotNull(mockParentDict.get(0), "The parent dictionary should have been updated with the new element.");
    }
}