package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class SmallMap_remove_Test {

    private SmallMap<String, String> smallMap;

    @BeforeEach
    void setUp() {
        smallMap = new SmallMap<>();
        smallMap.put("key1", "value1");
        smallMap.put("key2", "value2");
        smallMap.put("key3", "value3");
    }

    @Test
    void testRemoveExistingKey() {
        // Arrange
        String keyToRemove = "key2";
        
        // Act
        String removedValue = smallMap.remove(keyToRemove);
        
        // Assert
        assertEquals("value2", removedValue, "The removed value should match the expected value.");
        assertNull(smallMap.get(keyToRemove), "The value for the removed key should be null.");
    }

    @Test
    void testRemoveNonExistingKey() {
        // Arrange
        String nonExistingKey = "key4";
        
        // Act
        String removedValue = smallMap.remove(nonExistingKey);
        
        // Assert
        assertNull(removedValue, "Removing a non-existing key should return null.");
    }

    @Test
    void testRemoveLastEntry() {
        // Arrange
        smallMap.remove("key1"); // Remove one entry
        smallMap.remove("key2"); // Remove another entry
        
        // Act
        String removedValue = smallMap.remove("key3"); // This should remove the last entry
        
        // Assert
        assertEquals("value3", removedValue, "The removed value should match the expected value.");
        assertNull(smallMap.get("key3"), "The value for the removed key should be null.");
    }
}