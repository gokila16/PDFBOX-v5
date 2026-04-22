package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class COSArrayList_addAll_0_Test {

    private COSArrayList<String> cosArrayList;
    private List<String> itemsToAdd;

    @BeforeEach
    void setUp() {
        // Initialize the COSArrayList with an empty list
        cosArrayList = new COSArrayList<>();
        itemsToAdd = new ArrayList<>();
        itemsToAdd.add("Item1");
        itemsToAdd.add("Item2");
    }

    @Test
    void testAddAll_ShouldAddItemsSuccessfully() {
        // Act
        boolean result = cosArrayList.addAll(itemsToAdd);

        // Assert
        assertTrue(result, "The addAll method should return true when items are added successfully.");
        assertEquals(2, cosArrayList.size(), "The size of the COSArrayList should be 2 after adding two items.");
        assertTrue(cosArrayList.contains("Item1"), "COSArrayList should contain 'Item1'.");
        assertTrue(cosArrayList.contains("Item2"), "COSArrayList should contain 'Item2'.");
    }
}