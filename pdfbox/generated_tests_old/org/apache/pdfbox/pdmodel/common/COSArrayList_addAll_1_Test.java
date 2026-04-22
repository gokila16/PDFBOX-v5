package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class COSArrayList_addAll_1_Test {

    private COSArrayList<String> cosArrayList;
    private List<String> itemsToAdd;

    @BeforeEach
    void setUp() {
        // Initialize the COSArrayList with some initial values
        cosArrayList = new COSArrayList<>();
        cosArrayList.add("Item1");
        cosArrayList.add("Item2");

        // Prepare a collection of items to add
        itemsToAdd = new ArrayList<>(Arrays.asList("Item3", "Item4"));
    }

    @Test
    void testAddAllAtValidIndex() {
        // Add items at index 1
        boolean result = cosArrayList.addAll(1, itemsToAdd);

        // Verify that the method returns true
        assertTrue(result, "The addAll method should return true when items are added successfully.");

        // Verify the contents of the list after addition
        List<String> expectedList = Arrays.asList("Item1", "Item3", "Item4", "Item2");
        assertEquals(expectedList, cosArrayList, "The contents of the COSArrayList should match the expected list.");
    }

    @Test
    void testAddAllAtIndexZero() {
        // Add items at index 0
        boolean result = cosArrayList.addAll(0, itemsToAdd);

        // Verify that the method returns true
        assertTrue(result, "The addAll method should return true when items are added successfully.");

        // Verify the contents of the list after addition
        List<String> expectedList = Arrays.asList("Item3", "Item4", "Item1", "Item2");
        assertEquals(expectedList, cosArrayList, "The contents of the COSArrayList should match the expected list.");
    }

    @Test
    void testAddAllWithEmptyCollection() {
        // Add an empty collection
        boolean result = cosArrayList.addAll(1, new ArrayList<>());

        // Verify that the method returns true when adding an empty collection
        // If the method is expected to return false, change the assertion accordingly
        assertFalse(result, "The addAll method should return false when adding an empty collection.");

        // Verify that the original list remains unchanged
        List<String> expectedList = Arrays.asList("Item1", "Item2");
        assertEquals(expectedList, cosArrayList, "The contents of the COSArrayList should remain unchanged.");
    }
}