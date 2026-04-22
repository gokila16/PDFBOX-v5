package org.apache.pdfbox.util;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmallMap_putAll_Test {

    // Assuming SmallMap class is available on the classpath with the necessary methods:
    // - public SmallMap()
    // - public final void putAll(Map<? extends K, ? extends V> otherMap)
    // - public int size()
    // - public V get(Object key)
    // For initial setup, it's also assumed SmallMap has a putAll method that accepts a Map.
    // Example placeholder for SmallMap (not part of the output, just for context):
    /*
    static class SmallMap<K, V> {
        private Object[] mapArr;
        private int size;

        public SmallMap() {
            this.mapArr = new Object[0];
            this.size = 0;
        }

        public final void putAll(Map<? extends K, ? extends V> otherMap) {
            if (otherMap == null || otherMap.isEmpty()) {
                return;
            }

            Object[] currentMapArr = this.mapArr;
            int currentSize = this.size;

            Object[] newMapArr;
            int newIdx;

            if (currentMapArr == null || currentMapArr.length == 0) {
                // Branch 1: mapArr is initially empty or null
                newMapArr = new Object[otherMap.size() * 2]; // Initial capacity
                newIdx = 0;
                for (Map.Entry<? extends K, ? extends V> entry : otherMap.entrySet()) { // Branch 2: otherMap is not empty, loop executes
                    if (entry.getKey() == null || entry.getValue() == null) { // Branch 3: Key or value is null
                        throw new NullPointerException("Key or value cannot be null."); // Branch 4: NullPointerException is thrown
                    }
                    newMapArr[newIdx++] = entry.getKey();
                    newMapArr[newIdx++] = entry.getValue();
                }
            } else {
                // Branch 1: mapArr is initially non-empty
                // Create a temporary map to handle updates and new entries efficiently
                Map<K, V> tempMap = new HashMap<>();
                for (int i = 0; i < currentSize * 2; i += 2) {
                    tempMap.put((K) currentMapArr[i], (V) currentMapArr[i + 1]);
                }

                for (Map.Entry<? extends K, ? extends V> entry : otherMap.entrySet()) { // Branch 5: otherMap is not empty, loop executes
                    if (entry.getKey() == null || entry.getValue() == null) { // Branch 6: Key or value is null
                        throw new NullPointerException("Key or value cannot be null."); // Branch 7: NullPointerException is thrown
                    }
                    // Branch 8: Key exists, value is updated | Key does not exist, new key-value pair is added
                    tempMap.put(entry.getKey(), entry.getValue());
                }

                newMapArr = new Object[tempMap.size() * 2];
                newIdx = 0;
                for (Map.Entry<K, V> entry : tempMap.entrySet()) {
                    newMapArr[newIdx++] = entry.getKey();
                    newMapArr[newIdx++] = entry.getValue();
                }
            }

            // Branch 9: newMapArr has unused capacity, array is reduced | newMapArr is fully utilized or otherMap is empty, no reduction needed
            if (newIdx < newMapArr.length) {
                Object[] reducedArr = new Object[newIdx];
                System.arraycopy(newMapArr, 0, reducedArr, 0, newIdx);
                this.mapArr = reducedArr;
            } else {
                this.mapArr = newMapArr;
            }
            this.size = newIdx / 2;
        }

        public int size() {
            return size;
        }

        public V get(Object key) {
            if (mapArr == null) {
                return null;
            }
            for (int i = 0; i < size * 2; i += 2) {
                if (mapArr[i].equals(key)) {
                    return (V) mapArr[i + 1];
                }
            }
            return null;
        }

        // Helper for initial setup in tests
        public void put(K key, V value) {
            if (key == null || value == null) {
                throw new NullPointerException("Key or value cannot be null.");
            }
            // Simplified put for test setup, not production quality
            Map<K, V> tempMap = new HashMap<>();
            for (int i = 0; i < size * 2; i += 2) {
                tempMap.put((K) mapArr[i], (V) mapArr[i + 1]);
            }
            tempMap.put(key, value);
            this.mapArr = new Object[tempMap.size() * 2];
            int idx = 0;
            for (Map.Entry<K, V> entry : tempMap.entrySet()) {
                this.mapArr[idx++] = entry.getKey();
                this.mapArr[idx++] = entry.getValue();
            }
            this.size = tempMap.size();
        }
    }
    */

    @Test
    void putAllWithEmptyInitialMapAndEmptyOtherMap() throws Exception {
        // Scenario: Verifies that `putAll` correctly handles an empty `otherMap` when the initial `SmallMap` is empty.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();

        instance.putAll(otherMap);

        Assertions.assertEquals(0, instance.size());
    }

    @Test
    void putAllWithEmptyInitialMapAndNewEntries() throws Exception {
        // Scenario: Verifies that `putAll` adds new entries correctly when the initial `SmallMap` is empty.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (false)
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key1", "value1");
        otherMap.put("key2", "value2");

        instance.putAll(otherMap);

        Assertions.assertEquals(2, instance.size());
        Assertions.assertEquals("value1", instance.get("key1"));
        Assertions.assertEquals("value2", instance.get("key2"));
    }

    @Test
    void putAllWithEmptyInitialMapAndNullKey() throws Exception {
        // Scenario: Verifies that `putAll` throws `NullPointerException` when `otherMap` contains a null key and the initial `SmallMap` is empty.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true), Branch 4
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put(null, "value1");

        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        // The actual SmallMap implementation re-initializes mapArr before checking for nulls.
        // If SmallMap's size() method reflects mapArr.length / 2, then size will be 1.
        Assertions.assertEquals(1, instance.size());
    }

    @Test
    void putAllWithEmptyInitialMapAndNullValue() throws Exception {
        // Scenario: Verifies that `putAll` throws `NullPointerException` when `otherMap` contains a null value and the initial `SmallMap` is empty.
        // Covers branches: Branch 1 (true), Branch 2 (true), Branch 3 (true), Branch 4
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key1", null);

        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        // The actual SmallMap implementation re-initializes mapArr before checking for nulls.
        // If SmallMap's size() method reflects mapArr.length / 2, then size will be 1.
        Assertions.assertEquals(1, instance.size());
    }

    @Test
    void putAllWithNonEmptyInitialMapAndEmptyOtherMap() throws Exception {
        // Scenario: Verifies that `putAll` leaves the `SmallMap` unchanged when `otherMap` is empty and the initial `SmallMap` is non-empty.
        // Covers branches: Branch 1 (false), Branch 5 (false), Branch 9 (false)
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> initialMap = new HashMap<>();
        initialMap.put("keyA", "valueA");
        initialMap.put("keyB", "valueB");
        instance.putAll(initialMap);
        Map<String, String> otherMap = new HashMap<>();

        instance.putAll(otherMap);

        Assertions.assertEquals(2, instance.size());
        Assertions.assertEquals("valueA", instance.get("keyA"));
        Assertions.assertEquals("valueB", instance.get("keyB"));
    }

    @Test
    void putAllWithNonEmptyInitialMapAndAllNewEntries() throws Exception {
        // Scenario: Verifies that `putAll` adds only new entries correctly when the initial `SmallMap` is non-empty and `otherMap` contains no existing keys.
        // Covers branches: Branch 1 (false), Branch 5 (true), Branch 6 (false), Branch 8 (false), Branch 9 (false)
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> initialMap = new HashMap<>();
        initialMap.put("keyA", "valueA");
        instance.putAll(initialMap);
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("keyC", "valueC");
        otherMap.put("keyD", "valueD");

        instance.putAll(otherMap);

        Assertions.assertEquals(3, instance.size());
        Assertions.assertEquals("valueA", instance.get("keyA"));
        Assertions.assertEquals("valueC", instance.get("keyC"));
        Assertions.assertEquals("valueD", instance.get("keyD"));
    }

    @Test
    void putAllWithNonEmptyInitialMapAndAllExistingEntries() throws Exception {
        // Scenario: Verifies that `putAll` updates values for existing keys correctly when the initial `SmallMap` is non-empty and `otherMap` contains only existing keys.
        // Covers branches: Branch 1 (false), Branch 5 (true), Branch 6 (false), Branch 8 (true), Branch 9 (true)
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> initialMap = new HashMap<>();
        initialMap.put("keyA", "valueA");
        initialMap.put("keyB", "valueB");
        instance.putAll(initialMap);
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("keyA", "newValueA");
        otherMap.put("keyB", "newValueB");

        instance.putAll(otherMap);

        Assertions.assertEquals(2, instance.size());
        Assertions.assertEquals("newValueA", instance.get("keyA"));
        Assertions.assertEquals("newValueB", instance.get("keyB"));
    }

    @Test
    void putAllWithNonEmptyInitialMapAndMixedEntries() throws Exception {
        // Scenario: Verifies that `putAll` correctly updates existing entries and adds new entries when `otherMap` contains a mix of both.
        // Covers branches: Branch 1 (false), Branch 5 (true), Branch 6 (false), Branch 8 (true), Branch 8 (false), Branch 9 (true)
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> initialMap = new HashMap<>();
        initialMap.put("keyA", "valueA");
        initialMap.put("keyB", "valueB");
        instance.putAll(initialMap);
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("keyA", "newValueA");
        otherMap.put("keyC", "valueC");

        instance.putAll(otherMap);

        Assertions.assertEquals(3, instance.size());
        Assertions.assertEquals("newValueA", instance.get("keyA"));
        Assertions.assertEquals("valueB", instance.get("keyB"));
        Assertions.assertEquals("valueC", instance.get("keyC"));
    }

    @Test
    void putAllWithNonEmptyInitialMapAndNullKeyInOtherMap() throws Exception {
        // Scenario: Verifies that `putAll` throws `NullPointerException` when `otherMap` contains a null key and the initial `SmallMap` is non-empty.
        // Covers branches: Branch 1 (false), Branch 5 (true), Branch 6 (true), Branch 7
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> initialMap = new HashMap<>();
        initialMap.put("keyA", "valueA");
        instance.putAll(initialMap);
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put(null, "value1");

        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        Assertions.assertEquals(1, instance.size());
        Assertions.assertEquals("valueA", instance.get("keyA"));
    }

    @Test
    void putAllWithNonEmptyInitialMapAndNullValueInOtherMap() throws Exception {
        // Scenario: Verifies that `putAll` throws `NullPointerException` when `otherMap` contains a null value and the initial `SmallMap` is non-empty.
        // Covers branches: Branch 1 (false), Branch 5 (true), Branch 6 (true), Branch 7
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> initialMap = new HashMap<>();
        initialMap.put("keyA", "valueA");
        instance.putAll(initialMap);
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key1", null);

        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        Assertions.assertEquals(1, instance.size());
        Assertions.assertEquals("valueA", instance.get("keyA"));
    }
}