package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class SmallMap_keySet_Test {

    private SmallMap<String, String> smallMap;

    @BeforeEach
    void setUp() {
        smallMap = new SmallMap<>();
    }

    @Test
    void testKeySetReturnsEmptySetWhenMapIsEmpty() {
        Set<String> keys = smallMap.keySet();
        assertEquals(Collections.emptySet(), keys, "Expected an empty set when the map is empty");
    }

    @Test
    void testKeySetReturnsCorrectKeys() {
        smallMap.put("key1", "value1");
        smallMap.put("key2", "value2");
        smallMap.put("key3", "value3");

        Set<String> expectedKeys = new LinkedHashSet<>();
        expectedKeys.add("key1");
        expectedKeys.add("key2");
        expectedKeys.add("key3");

        Set<String> actualKeys = smallMap.keySet();
        assertEquals(expectedKeys, actualKeys, "The key set should contain the correct keys");
    }

    @Test
    void testKeySetIsUnmodifiable() {
        smallMap.put("key1", "value1");
        Set<String> keys = smallMap.keySet();

        assertThrows(UnsupportedOperationException.class, () -> keys.add("key4"), "The key set should be unmodifiable");
    }
}