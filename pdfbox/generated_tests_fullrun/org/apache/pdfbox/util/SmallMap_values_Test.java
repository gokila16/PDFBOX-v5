package org.apache.pdfbox.util;

import java.util.ArrayList;
import java.util.Arrays; // Added import for Arrays
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmallMap_values_Test {

    // Assuming SmallMap is a class defined elsewhere,
    // for the purpose of this test, we'll use a placeholder
    // or assume it's available in the classpath.
    // Example placeholder (DO NOT INCLUDE IN FINAL OUTPUT):
    /*
    static class SmallMap<K, V> {
        private Object[] mapArr;
        private int size;

        public SmallMap() {
            this.mapArr = new Object[0];
            this.size = 0;
        }

        public void put(K key, V value) {
            // Simple put for testing purposes, not a real map implementation
            // This will just append, not handle existing keys
            Object[] newArr = new Object[mapArr.length + 2];
            System.arraycopy(mapArr, 0, newArr, 0, mapArr.length);
            newArr[mapArr.length] = key;
            newArr[mapArr.length + 1] = value;
            mapArr = newArr;
            size++;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }

        public Collection<V> values() {
            if (isEmpty()) {
                return Collections.emptySet();
            }
            List<V> values = new ArrayList<>(mapArr.length >> 1);
            for (int vIdx = 1; vIdx < mapArr.length; vIdx += 2) {
                values.add((V) mapArr[vIdx]);
            }
            return Collections.unmodifiableList(values);
        }
    }
    */

    @Test
    public void values_emptyMap_returnsEmptySet() throws Exception {
        SmallMap<String, String> instance = new SmallMap();
        Collection<String> result = instance.values();
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertSame(Collections.emptySet(), result);
    }

    @Test
    public void values_singleEntryMap_returnsCollectionWithSingleValue() throws Exception {
        SmallMap<String, String> instance = new SmallMap();
        // Assuming SmallMap has a put method for adding elements.
        instance.put("key1", "value1");
        Collection<String> result = instance.values();
        Assertions.assertEquals(1, result.size());
        Assertions.assertTrue(result.contains("value1"));
        Assertions.assertTrue(result instanceof List);
    }

    @Test
    public void values_multipleEntryMap_returnsCollectionWithAllValuesInOrder() throws Exception {
        SmallMap<String, String> instance = new SmallMap();
        // Assuming SmallMap has a put method for adding elements.
        instance.put("key1", "value1");
        instance.put("key2", "value2");
        instance.put("key3", "value3");
        Collection<String> result = instance.values();
        Assertions.assertEquals(3, result.size());
        Assertions.assertTrue(result.contains("value1"));
        Assertions.assertTrue(result.contains("value2"));
        Assertions.assertTrue(result.contains("value3"));
        Assertions.assertEquals(new ArrayList<>(Arrays.asList("value1", "value2", "value3")), new ArrayList<>(result));
    }

    @Test
    public void values_returnedCollectionIsUnmodifiable_throwsUnsupportedOperationException() {
        SmallMap<String, String> instance = new SmallMap();
        // Assuming SmallMap has a put method for adding elements.
        instance.put("key1", "value1");
        Collection<String> result = instance.values();
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.add("newValue"));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.remove("value1"));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.clear());
    }
}