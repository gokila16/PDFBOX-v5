package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class COSArrayList_remove_1_Test {

    private COSArrayList<String> cosArrayList;

    @BeforeEach
    void setUp() {
        // Initialize the COSArrayList with some sample data
        cosArrayList = new COSArrayList<>();
        cosArrayList.add("Element 1");
        cosArrayList.add("Element 2");
        cosArrayList.add("Element 3");
    }

    @Test
    void testRemoveElementAtValidIndex() {
        // Remove an element at a valid index
        String removedElement = cosArrayList.remove(1);

        // Verify the removed element is correct
        assertEquals("Element 2", removedElement, "The removed element should be 'Element 2'");

        // Verify the size of the list after removal
        assertEquals(2, cosArrayList.size(), "The size of the list should be 2 after removal");

        // Verify the remaining elements
        assertEquals("Element 1", cosArrayList.get(0), "The first element should be 'Element 1'");
        assertEquals("Element 3", cosArrayList.get(1), "The second element should be 'Element 3'");
    }

    @Test
    void testRemoveElementAtInvalidIndex() {
        // Attempt to remove an element at an invalid index
        Exception exception = assertThrows(IndexOutOfBoundsException.class, () -> {
            cosArrayList.remove(3); // Index 3 is out of bounds
        });

        // Verify the exception message
        assertEquals("Index 3 out of bounds for length 3", exception.getMessage());
    }
}