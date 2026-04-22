package org.apache.pdfbox.util;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SmallMap_putAll_Test
{
    // Assuming SmallMap is a class that needs to be available in the same package or imported.
    // For the purpose of this test, we'll assume a basic implementation of SmallMap exists
    // that supports put, get, and size methods, and a constructor.
    // A placeholder SmallMap class would look something like this (not part of the output):
    /*
    class SmallMap<K, V> {
        private Object[] mapArr;
        private int size;

        public SmallMap() {
            this.mapArr = null;
            this.size = 0;
        }

        public void put(K key, V value) {
            if (key == null || value == null) {
                throw new NullPointerException("Key or value cannot be null");
            }
            if (mapArr == null || mapArr.length == 0) {
                mapArr = new Object[2];
                mapArr[0] = key;
                mapArr[1] = value;
                size = 1;
                return;
            }

            int existingIdx = -1;
            for (int i = 0; i < mapArr.length; i += 2) {
                if (mapArr[i] != null && mapArr[i].equals(key)) {
                    existingIdx = i;
                    break;
                }
            }

            if (existingIdx >= 0) {
                mapArr[existingIdx + 1] = value;
            } else {
                // Resize if needed
                if (size * 2 == mapArr.length) {
                    Object[] newArr = new Object[mapArr.length * 2];
                    System.arraycopy(mapArr, 0, newArr, 0, mapArr.length);
                    mapArr = newArr;
                }
                mapArr[size * 2] = key;
                mapArr[size * 2 + 1] = value;
                size++;
            }
        }

        public V get(K key) {
            if (mapArr == null) {
                return null;
            }
            for (int i = 0; i < mapArr.length; i += 2) {
                if (mapArr[i] != null && mapArr[i].equals(key)) {
                    return (V) mapArr[i + 1];
                }
            }
            return null;
        }

        public int size() {
            return size;
        }

        public void putAll(Map<? extends K, ? extends V> otherMap) {
            if (otherMap == null || otherMap.isEmpty()) {
                return;
            }

            if (mapArr == null || mapArr.length == 0) { // Branch 1: mapArr is null or empty (initialization path)
                mapArr = new Object[otherMap.size() * 2];
                int i = 0;
                for (Map.Entry<? extends K, ? extends V> entry : otherMap.entrySet()) { // Branch 2: otherMap is not empty
                    if (entry.getKey() == null || entry.getValue() == null) { // Branch 3: Key or value is null
                        throw new NullPointerException("Key or value cannot be null in otherMap"); // Branch 4: Exception thrown
                    }
                    mapArr[i++] = entry.getKey();
                    mapArr[i++] = entry.getValue();
                    size++;
                }
            } else { // Branch 1: mapArr is not null and not empty (update path)
                // Estimate new size, worst case: current size + otherMap size
                Object[] newMapArr = new Object[(size + otherMap.size()) * 2];
                int newIdx = 0;

                // Copy existing entries
                for (int i = 0; i < size * 2; i += 2) {
                    newMapArr[newIdx++] = mapArr[i];
                    newMapArr[newIdx++] = mapArr[i+1];
                }

                int currentSize = size; // Keep track of original size for new entries

                for (Map.Entry<? extends K, ? extends V> entry : otherMap.entrySet()) { // Branch 5: otherMap is not empty
                    if (entry.getKey() == null || entry.getValue() == null) { // Branch 6: Key or value is null
                        throw new NullPointerException("Key or value cannot be null in otherMap"); // Branch 7: Exception thrown
                    }

                    K key = entry.getKey();
                    V value = entry.getValue();
                    int existKeyIdx = -1;

                    // Search for existing key in the newMapArr (which contains original entries)
                    for (int i = 0; i < newIdx; i += 2) {
                        if (newMapArr[i] != null && newMapArr[i].equals(key)) {
                            existKeyIdx = i;
                            break;
                        }
                    }

                    if (existKeyIdx >= 0) { // Branch 8: Key exists in mapArr (update value)
                        newMapArr[existKeyIdx + 1] = value; // Branch 9: Value updated
                    } else { // Branch 8: Key does not exist in mapArr (add new key/value)
                        if (newIdx + 2 > newMapArr.length) { // Resize if needed during addition
                            Object[] tempArr = new Object[newMapArr.length * 2];
                            System.arraycopy(newMapArr, 0, tempArr, 0, newMapArr.length);
                            newMapArr = tempArr;
                        }
                        newMapArr[newIdx++] = key; // Branch 10: New key/value added
                        newMapArr[newIdx++] = value;
                        currentSize++; // Increment size for new entries
                    }
                }
                
                this.size = currentSize;

                if (newIdx < newMapArr.length) { // Branch 11: newMapArr has unused capacity (array needs reduction)
                    Object[] reducedMapArr = new Object[newIdx]; // Branch 12: Array reduced
                    System.arraycopy(newMapArr, 0, reducedMapArr, 0, newIdx);
                    mapArr = reducedMapArr;
                } else {
                    mapArr = newMapArr; // Branch 11: newMapArr is fully utilized (no reduction needed)
                }
            }
        }
    }
    */

    @Test
    void putAll_emptyOtherMap_initialEmptySmallMap() throws Exception
    {
        // Scenario: Verifies that calling putAll with an empty map on an initially empty SmallMap results in an empty SmallMap.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();
        // Method calls:
        instance.putAll(otherMap);
        // Assertions:
        Assertions.assertEquals(0, instance.size());
    }

    @Test
    void putAll_nonEmptyOtherMap_initialEmptySmallMap() throws Exception
    {
        // Scenario: Verifies that calling putAll with a non-empty map on an initially empty SmallMap correctly adds all entries.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key1", "value1");
        otherMap.put("key2", "value2");
        // Method calls:
        instance.putAll(otherMap);
        // Assertions:
        Assertions.assertEquals(2, instance.size());
        Assertions.assertEquals("value1", instance.get("key1"));
        Assertions.assertEquals("value2", instance.get("key2"));
    }

    @Test
    void putAll_otherMapWithNullKey_initialEmptySmallMap_throwsNPE()
    {
        // Scenario: Verifies that calling putAll with a map containing a null key on an initially empty SmallMap throws NullPointerException.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put(null, "value");
        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        // Assertions:
        // Assertions.assertThrows is the assertion itself.
    }

    @Test
    void putAll_otherMapWithNullValue_initialEmptySmallMap_throwsNPE()
    {
        // Scenario: Verifies that calling putAll with a map containing a null value on an initially empty SmallMap throws NullPointerException.
        // Covers branches: Branch 1, Branch 2, Branch 3, Branch 4
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key", null);
        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        // Assertions:
        // Assertions.assertThrows is the assertion itself.
    }

    @Test
    void putAll_emptyOtherMap_initialNonEmptySmallMap() throws Exception
    {
        // Scenario: Verifies that calling putAll with an empty map on an initially non-empty SmallMap leaves the SmallMap unchanged.
        // Covers branches: Branch 1, Branch 5, Branch 11
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("existingKey", "existingValue");
        Map<String, String> otherMap = new HashMap<>();
        // Method calls:
        instance.putAll(otherMap);
        // Assertions:
        Assertions.assertEquals(1, instance.size());
        Assertions.assertEquals("existingValue", instance.get("existingKey"));
    }

    @Test
    void putAll_nonEmptyOtherMap_initialNonEmptySmallMap_allNewKeys() throws Exception
    {
        // Scenario: Verifies that calling putAll with a map containing only new keys on an initially non-empty SmallMap correctly adds all new entries.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 8, Branch 10, Branch 11
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("existingKey", "existingValue");
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("newKey1", "newValue1");
        otherMap.put("newKey2", "newValue2");
        // Method calls:
        instance.putAll(otherMap);
        // Assertions:
        Assertions.assertEquals(3, instance.size());
        Assertions.assertEquals("existingValue", instance.get("existingKey"));
        Assertions.assertEquals("newValue1", instance.get("newKey1"));
        Assertions.assertEquals("newValue2", instance.get("newKey2"));
    }

    @Test
    void putAll_nonEmptyOtherMap_initialNonEmptySmallMap_allExistingKeys() throws Exception
    {
        // Scenario: Verifies that calling putAll with a map containing only existing keys on an initially non-empty SmallMap correctly updates values.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 8, Branch 9, Branch 11, Branch 12
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("key1", "oldValue1");
        instance.put("key2", "oldValue2");
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key1", "newValue1");
        otherMap.put("key2", "newValue2");
        // Method calls:
        instance.putAll(otherMap);
        // Assertions:
        Assertions.assertEquals(2, instance.size());
        Assertions.assertEquals("newValue1", instance.get("key1"));
        Assertions.assertEquals("newValue2", instance.get("key2"));
    }

    @Test
    void putAll_nonEmptyOtherMap_initialNonEmptySmallMap_mixedNewAndExistingKeys() throws Exception
    {
        // Scenario: Verifies that calling putAll with a map containing both new and existing keys on an initially non-empty SmallMap correctly updates existing and adds new entries.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 8, Branch 9, Branch 10, Branch 11, Branch 12
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("existingKey1", "oldValue1");
        instance.put("commonKey", "oldCommonValue");
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("commonKey", "newCommonValue"); // Existing key, update
        otherMap.put("newKey", "newValue");           // New key, add
        // Method calls:
        instance.putAll(otherMap);
        // Assertions:
        Assertions.assertEquals(3, instance.size());
        Assertions.assertEquals("oldValue1", instance.get("existingKey1"));
        Assertions.assertEquals("newCommonValue", instance.get("commonKey"));
        Assertions.assertEquals("newValue", instance.get("newKey"));
    }

    @Test
    void putAll_otherMapWithNullKey_initialNonEmptySmallMap_throwsNPE()
    {
        // Scenario: Verifies that calling putAll with a map containing a null key on an initially non-empty SmallMap throws NullPointerException.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 7
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("existingKey", "existingValue");
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put(null, "value");
        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        // Assertions:
        // Assertions.assertThrows is the assertion itself.
    }

    @Test
    void putAll_otherMapWithNullValue_initialNonEmptySmallMap_throwsNPE()
    {
        // Scenario: Verifies that calling putAll with a map containing a null value on an initially non-empty SmallMap throws NullPointerException.
        // Covers branches: Branch 1, Branch 5, Branch 6, Branch 7
        // Setup:
        SmallMap<String, String> instance = new SmallMap<>();
        instance.put("existingKey", "existingValue");
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key", null);
        // Method calls:
        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        // Assertions:
        // Assertions.assertThrows is the assertion itself.
    }
}