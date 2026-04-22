package org.apache.pdfbox.util;

import java.util.ArrayList;
import java.util.Arrays; // Added for Arrays.asList()
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmallMap_keySet_Test {

    // Assuming SmallMap is a generic class, e.g., SmallMap<K, V>
    // For the purpose of this test, we will use Object or String for K and V.
    // The actual SmallMap class implementation is not provided, but its API is implied.
    // A minimal mock-like structure for SmallMap to allow compilation if needed:
    /*
    static class SmallMap<K, V> {
        private final List<Object> mapArr = new ArrayList<>(); // Stores K, V, K, V...

        public void put(K key, V value) {
            mapArr.add(key);
            mapArr.add(value);
        }

        public boolean isEmpty() {
            return mapArr.isEmpty();
        }

        public Set<K> keySet() {
            if (isEmpty()) {
                return Collections.emptySet();
            }
            Set<K> keys = new LinkedHashSet<>(mapArr.size() >> 1); // mapArr.length >> 1 is equivalent to mapArr.size() / 2
            for (int kIdx = 0; kIdx < mapArr.size(); kIdx += 2) {
                keys.add((K) mapArr.get(kIdx));
            }
            return Collections.unmodifiableSet(keys);
        }
    }
    */

    @Test
    public void emptyMapKeySetReturnsEmptyUnmodifiableSet() throws Exception {
        SmallMap<Object, Object> instance = new SmallMap<>();
        Set<Object> keySet = instance.keySet();

        Assertions.assertNotNull(keySet);
        Assertions.assertTrue(keySet.isEmpty());
        Assertions.assertEquals(0, keySet.size());
        Assertions.assertThrows(UnsupportedOperationException.class, () -> keySet.add(new Object()));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> keySet.remove(new Object()));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> keySet.clear());
    }

    @Test
    public void nonEmptyMapKeySetReturnsAllKeysInInsertionOrderAndIsUnmodifiable() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        // Assuming SmallMap has a public put(K key, V value) method for populating.
        instance.put("key1", "value1");
        instance.put("key2", "value2");
        instance.put("key3", "value3");

        Set<String> keySet = instance.keySet(); // Fix 1: Changed Set<Object> to Set<String>

        Assertions.assertNotNull(keySet);
        Assertions.assertFalse(keySet.isEmpty());
        Assertions.assertEquals(3, keySet.size());
        Assertions.assertTrue(keySet.contains("key1"));
        Assertions.assertTrue(keySet.contains("key2"));
        Assertions.assertTrue(keySet.contains("key3"));
        Assertions.assertFalse(keySet.contains("nonExistentKey"));
        Assertions.assertEquals(Arrays.asList("key1", "key2", "key3"), new ArrayList<>(keySet)); // Fix 2: Changed List.of() to Arrays.asList()
        Assertions.assertThrows(UnsupportedOperationException.class, () -> keySet.add("newKey"));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> keySet.remove("key1"));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> keySet.clear());
    }
}