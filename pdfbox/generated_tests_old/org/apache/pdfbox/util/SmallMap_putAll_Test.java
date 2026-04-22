package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class SmallMap_putAll_Test {

    private SmallMap<String, String> smallMap;

    @BeforeEach
    void setUp() {
        smallMap = new SmallMap<>();
    }

    @Test
    void testPutAllWithEmptyMap() {
        Map<String, String> inputMap = new HashMap<>();
        inputMap.put("key1", "value1");
        inputMap.put("key2", "value2");

        smallMap.putAll(inputMap);

        assertEquals(2, smallMap.size(), "Size of smallMap should be 2 after putting all entries from inputMap.");
        assertEquals("value1", smallMap.get("key1"), "Value for 'key1' should be 'value1'.");
        assertEquals("value2", smallMap.get("key2"), "Value for 'key2' should be 'value2'.");
    }

    @Test
    void testPutAllWithExistingKeys() {
        smallMap.put("key1", "initialValue1");
        smallMap.put("key2", "initialValue2");

        Map<String, String> inputMap = new HashMap<>();
        inputMap.put("key1", "updatedValue1");
        inputMap.put("key3", "value3");

        smallMap.putAll(inputMap);

        assertEquals(3, smallMap.size(), "Size of smallMap should be 3 after putting all entries from inputMap.");
        assertEquals("updatedValue1", smallMap.get("key1"), "Value for 'key1' should be updated to 'updatedValue1'.");
        assertEquals("initialValue2", smallMap.get("key2"), "Value for 'key2' should remain 'initialValue2'.");
        assertEquals("value3", smallMap.get("key3"), "Value for 'key3' should be 'value3'.");
    }

    @Test
    void testPutAllWithNullKeyOrValue() {
        Map<String, String> inputMap = new HashMap<>();
        inputMap.put(null, "value"); // null key
        inputMap.put("key", null); // null value

        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            smallMap.putAll(inputMap);
        });

        assertEquals("Key or value must not be null.", exception.getMessage());
    }
}