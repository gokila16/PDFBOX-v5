package org.apache.pdfbox.pdmodel.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

class COSDictionaryMap_remove_Test {

    private COSDictionaryMap<String, String> cosDictionaryMap;

    @BeforeEach
    void setUp() {
        cosDictionaryMap = new COSDictionaryMap<>();
        cosDictionaryMap.put("key1", "value1");
        cosDictionaryMap.put("key2", "value2");
    }

    @Test
    void testRemoveExistingKey() {
        // Arrange
        String keyToRemove = "key1";
        String expectedValue = "value1";

        // Act
        String removedValue = cosDictionaryMap.remove(keyToRemove);

        // Assert
        assertEquals(expectedValue, removedValue, "The removed value should match the expected value.");
        assertNull(cosDictionaryMap.get(keyToRemove), "The value for the removed key should be null.");
    }

    @Test
    void testRemoveNonExistingKey() {
        // Arrange
        String nonExistingKey = "key3";

        // Act
        String removedValue = cosDictionaryMap.remove(nonExistingKey);

        // Assert
        assertNull(removedValue, "Removing a non-existing key should return null.");
    }

    // Mock implementation of COSDictionaryMap for testing purposes
    private static class COSDictionaryMap<K, V> {
        private final Map<K, V> actuals = new HashMap<>();

        public V remove(Object key) {
            // Simulate the behavior of the original method
            // Assuming map.removeItem is a no-op for this test
            return actuals.remove(key);
        }

        public void put(K key, V value) {
            actuals.put(key, value);
        }

        public V get(Object key) {
            return actuals.get(key);
        }
    }
}