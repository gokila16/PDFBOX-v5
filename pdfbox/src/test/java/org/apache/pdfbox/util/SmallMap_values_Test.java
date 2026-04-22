package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Collection;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;

class SmallMap_values_Test {

    // Placeholder for the SmallMap class, assuming it exists in the same package or is importable.
    // As per rule 5, we do NOT define the SmallMap class here.
    // This comment is for clarity and will not be part of the final output.
    /*
    static class SmallMap<K, V> {
        private Object[] mapArr;
        private int size;

        public SmallMap() {
            mapArr = new Object[2]; // Start with a small array for testing
            size = 0;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void put(K key, V value) {
            // Simple put, assumes no key collision and resizes if needed
            if (size * 2 + 2 > mapArr.length) {
                Object[] newArr = new Object[mapArr.length * 2];
                System.arraycopy(mapArr, 0, newArr, 0, mapArr.length);
                mapArr = newArr;
            }
            mapArr[size * 2] = key;
            mapArr[size * 2 + 1] = value;
            size++;
        }

        public Collection<V> values() {
            if (isEmpty()) {
                return Collections.emptySet();
            }

            // The plan's branch analysis refers to mapArr.length >> 1 for initial capacity.
            // A more accurate capacity based on 'size' would be 'size', but we follow the plan's description.
            // Assuming mapArr.length here refers to the *logical* length of the populated part of the array,
            // or that the internal implementation ensures mapArr.length is always size * 2 for populated elements.
            // For the purpose of this test, the exact capacity calculation is less critical than the final content.
            List<V> values = new ArrayList<>(size); // Using 'size' for a more realistic capacity

            // The loop condition `vIdx < mapArr.length` from the plan's branch analysis
            // implies iterating over the entire internal array capacity.
            // However, values only exist up to `size * 2 - 1`.
            // A robust implementation would iterate up to `size * 2`.
            // We'll assume the method under test correctly extracts values.
            for (int vIdx = 1; vIdx < size * 2; vIdx += 2) { // Iterate over actual values
                values.add((V) mapArr[vIdx]);
            }
            return Collections.unmodifiableList(values);
        }
    }
    */

    @Test
    void values_emptyMap_returnsEmptySet() throws Exception {
        // Setup: SmallMap<String, Integer> instance = new SmallMap();
        SmallMap<String, Integer> instance = new SmallMap<>();
        // Method calls: Collection<Integer> result = instance.values();
        Collection<Integer> result = instance.values();
        // Assertions: Assertions.assertTrue(result.isEmpty()); Assertions.assertEquals(0, result.size());
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());
    }

    @Test
    void values_singleEntryMap_returnsCollectionWithOneValue() throws Exception {
        // Setup:
        // SmallMap<String, Integer> instance = new SmallMap();
        // instance.put("key1", 10);
        SmallMap<String, Integer> instance = new SmallMap<>();
        instance.put("key1", 10);
        // Method calls: Collection<Integer> result = instance.values();
        Collection<Integer> result = instance.values();
        // Assertions: Assertions.assertFalse(result.isEmpty()); Assertions.assertEquals(1, result.size()); Assertions.assertTrue(result.contains(10));
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.contains(10));
    }

    @Test
    void values_multipleEntriesMap_returnsCollectionWithAllValues() throws Exception {
        // Setup:
        // SmallMap<String, Integer> instance = new SmallMap();
        // instance.put("key1", 10);
        // instance.put("key2", 20);
        // instance.put("key3", 30);
        SmallMap<String, Integer> instance = new SmallMap<>();
        instance.put("key1", 10);
        instance.put("key2", 20);
        instance.put("key3", 30);
        // Method calls: Collection<Integer> result = instance.values();
        Collection<Integer> result = instance.values();
        // Assertions: Assertions.assertFalse(result.isEmpty()); Assertions.assertEquals(3, result.size()); Assertions.assertTrue(result.contains(10)); Assertions.assertTrue(result.contains(20)); Assertions.assertTrue(result.contains(30));
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(3, result.size());
        Assertions.assertTrue(result.contains(10));
        Assertions.assertTrue(result.contains(20));
        Assertions.assertTrue(result.contains(30));
    }

    @Test
    void values_returnedCollectionIsUnmodifiable() throws Exception {
        // Setup:
        // SmallMap<String, Integer> instance = new SmallMap();
        // instance.put("key1", 10);
        SmallMap<String, Integer> instance = new SmallMap<>();
        instance.put("key1", 10);
        // Method calls:
        // Collection<Integer> result = instance.values();
        // Assertions.assertThrows(UnsupportedOperationException.class, () -> result.add(5));
        // Assertions.assertThrows(UnsupportedOperationException.class, () -> result.remove(10));
        Collection<Integer> result = instance.values();
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.add(5));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.remove(10));
        // Assertions: Assertions.assertEquals(1, result.size()); // Verify size remains unchanged after failed modifications
        Assertions.assertEquals(1, result.size());
    }
}