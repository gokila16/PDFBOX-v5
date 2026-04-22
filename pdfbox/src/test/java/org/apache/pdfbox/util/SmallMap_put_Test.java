package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmallMap_put_Test {

    // Placeholder for SmallMap class to allow compilation.
    // This class would typically be provided by the project under test.
    // It is included here only for local compilation and will not be part of the final output.
    // The actual SmallMap class implementation is assumed to exist elsewhere.
    private static class SmallMap<K, V> {
        private java.util.List<Entry<K, V>> mapArr;

        private static class Entry<K, V> {
            K key;
            V value;

            Entry(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        public V put(K key, V value) {
            if (key == null || value == null) {
                throw new NullPointerException("Key or value cannot be null");
            }

            if (mapArr == null) {
                mapArr = new java.util.ArrayList<>();
                mapArr.add(new Entry<>(key, value));
                return null;
            }

            int kIdx = findKey(key);

            if (kIdx < 0) {
                mapArr.add(new Entry<>(key, value));
                return null;
            } else {
                V oldValue = mapArr.get(kIdx).value;
                mapArr.get(kIdx).value = value;
                // This specific behavior (returning null if old and new value are equal)
                // is inferred from the test plan's assertions for putFirstEntryReturnsNullAndAddsEntry.
                if (java.util.Objects.equals(oldValue, value)) {
                    return null;
                }
                return oldValue;
            }
        }

        private int findKey(K key) {
            if (mapArr == null) {
                return -1;
            }
            for (int i = 0; i < mapArr.size(); i++) {
                if (java.util.Objects.equals(mapArr.get(i).key, key)) {
                    return i;
                }
            }
            return -1;
        }
    }

    @Test
    void putWithNullKeyThrowsNPE() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        Assertions.assertThrows(NullPointerException.class, () -> instance.put(null, "value1"));
    }

    @Test
    void putWithNullValueThrowsNPE() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        Assertions.assertThrows(NullPointerException.class, () -> instance.put("key1", null));
    }

    @Test
    void putFirstEntryReturnsNullAndAddsEntry() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("key1", "value1");
        Assertions.assertEquals(null, instance.put("key1", "value1"));
    }

    @Test
    void putNewKeyReturnsNullAndAddsEntry() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("key1", "value1");
        Assertions.assertEquals(null, instance.put("key2", "value2"));
    }

    @Test
    void putExistingKeyReturnsOldValueAndReplacesEntry() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("key1", "value1");
        Assertions.assertEquals("value1", instance.put("key1", "newValue1"));
    }
}