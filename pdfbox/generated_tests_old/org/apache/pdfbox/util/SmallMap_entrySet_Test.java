package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.AbstractMap; // Importing AbstractMap
import java.util.Collections;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SmallMap_entrySet_Test {

    private SmallMap<Integer, String> smallMap;

    @BeforeEach
    void setUp() {
        smallMap = new SmallMap<>();
    }

    @Test
    void testEntrySetWhenMapIsEmpty() {
        // Arrange
        Set<Map.Entry<Integer, String>> entrySet = smallMap.entrySet();

        // Act & Assert
        assertTrue(entrySet.isEmpty(), "Entry set should be empty when the map is empty.");
    }

    @Test
    void testEntrySetWhenMapHasEntries() {
        // Arrange
        smallMap.put(1, "One");
        smallMap.put(2, "Two");
        smallMap.put(3, "Three");

        // Act
        Set<Map.Entry<Integer, String>> entrySet = smallMap.entrySet();

        // Assert
        assertEquals(3, entrySet.size(), "Entry set size should match the number of entries in the map.");
        assertTrue(entrySet.stream().anyMatch(entry -> entry.getKey().equals(1) && entry.getValue().equals("One")), "Entry set should contain the entry (1, 'One').");
        assertTrue(entrySet.stream().anyMatch(entry -> entry.getKey().equals(2) && entry.getValue().equals("Two")), "Entry set should contain the entry (2, 'Two').");
        assertTrue(entrySet.stream().anyMatch(entry -> entry.getKey().equals(3) && entry.getValue().equals("Three")), "Entry set should contain the entry (3, 'Three').");
    }

    @Test
    void testEntrySetIsUnmodifiable() {
        // Arrange
        smallMap.put(1, "One");
        Set<Map.Entry<Integer, String>> entrySet = smallMap.entrySet();

        // Act & Assert
        try {
            entrySet.add(new AbstractMap.SimpleEntry<>(4, "Four"));
        } catch (UnsupportedOperationException e) {
            // Expected exception
            return; // Exit the test successfully
        }
        // If we reach here, the exception was not thrown
        assertTrue(false, "Expected UnsupportedOperationException was not thrown.");
    }
}