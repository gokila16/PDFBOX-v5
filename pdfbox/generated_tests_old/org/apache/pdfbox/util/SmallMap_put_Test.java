package org.apache.pdfbox.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SmallMap_put_Test {

    private SmallMap<String, String> smallMap;

    @BeforeEach
    void setUp() {
        smallMap = new SmallMap<>();
    }

    @Test
    void testPut_NewKeyValue_ShouldReturnNull() {
        String key = "key1";
        String value = "value1";

        String result = smallMap.put(key, value);

        assertNull(result, "Expected null return value when adding a new key-value pair.");
        assertEquals(value, smallMap.get(key), "The value for the new key should be retrievable.");
    }

    @Test
    void testPut_ExistingKey_ShouldReturnOldValue() {
        String key = "key1";
        String initialValue = "value1";
        String newValue = "value2";

        smallMap.put(key, initialValue);
        String oldValue = smallMap.put(key, newValue);

        assertEquals(initialValue, oldValue, "Expected to return the old value when replacing an existing key.");
        assertEquals(newValue, smallMap.get(key), "The value for the existing key should be updated.");
    }

    @Test
    void testPut_NullKey_ShouldThrowNullPointerException() {
        assertThrows(NullPointerException.class, () -> smallMap.put(null, "value"), "Expected NullPointerException for null key.");
    }

    @Test
    void testPut_NullValue_ShouldThrowNullPointerException() {
        assertThrows(NullPointerException.class, () -> smallMap.put("key", null), "Expected NullPointerException for null value.");
    }
}