package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SmallMap_values_Test {

    private SmallMap<String, String> smallMap;

    @BeforeEach
    void setUp() {
        smallMap = new SmallMap<>();
    }

    @Test
    void testValuesWhenMapIsEmpty() {
        // Test when the map is empty
        Collection<String> values = smallMap.values();
        assertTrue(values.isEmpty(), "Expected values collection to be empty for an empty map.");
    }

    @Test
    void testValuesWhenMapHasEntries() {
        // Test when the map has entries
        smallMap.put("key1", "value1");
        smallMap.put("key2", "value2");
        smallMap.put("key3", "value3");

        Collection<String> values = smallMap.values();
        assertEquals(3, values.size(), "Expected values collection size to be 3.");
        assertTrue(values.contains("value1"), "Expected values collection to contain 'value1'.");
        assertTrue(values.contains("value2"), "Expected values collection to contain 'value2'.");
        assertTrue(values.contains("value3"), "Expected values collection to contain 'value3'.");
    }

    @Test
    void testValuesReturnsUnmodifiableCollection() {
        // Test that the returned collection is unmodifiable
        smallMap.put("key1", "value1");
        Collection<String> values = smallMap.values();

        // Attempt to modify the collection
        try {
            values.add("value4");
        } catch (UnsupportedOperationException e) {
            // Expected exception
        }

        assertEquals(1, values.size(), "Expected values collection size to remain 1 after modification attempt.");
    }
}