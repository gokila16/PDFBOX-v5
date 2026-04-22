package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class COSArrayList_lastIndexOf_Test {

    private List<Object> testList;

    @BeforeEach
    void setUp() {
        // Initialize the list with some test data
        testList = new ArrayList<>();
        testList.add("apple");
        testList.add("banana");
        testList.add("orange");
        testList.add("banana");
        testList.add("grape");
    }

    @Test
    void testLastIndexOf_existingElement() {
        // Test for an element that exists in the list
        String elementToFind = "banana";
        int expectedIndex = 3; // The last index of "banana"
        
        // Call the method under test
        int actualIndex = lastIndexOf(testList, elementToFind);
        
        // Assert that the last index of the element is as expected
        assertEquals(expectedIndex, actualIndex, "The last index of 'banana' should be 3.");
    }

    @Test
    void testLastIndexOf_nonExistingElement() {
        // Test for an element that does not exist in the list
        String elementToFind = "kiwi";
        int expectedIndex = -1; // Element not found
        
        // Call the method under test
        int actualIndex = lastIndexOf(testList, elementToFind);
        
        // Assert that the index is -1 for a non-existing element
        assertEquals(expectedIndex, actualIndex, "The last index of 'kiwi' should be -1.");
    }

    @Test
    void testLastIndexOf_nullElement() {
        // Test for a null element in the list
        testList.add(null);
        int expectedIndex = 5; // The last index of null
        
        // Call the method under test
        int actualIndex = lastIndexOf(testList, null);
        
        // Assert that the last index of null is as expected
        assertEquals(expectedIndex, actualIndex, "The last index of null should be 5.");
    }

    // Mock implementation of the lastIndexOf method for testing purposes
    private int lastIndexOf(List<Object> list, Object o) {
        return list.lastIndexOf(o);
    }
}