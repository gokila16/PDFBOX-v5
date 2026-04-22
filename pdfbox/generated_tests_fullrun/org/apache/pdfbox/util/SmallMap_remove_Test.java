package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test; // Required for @Test annotation, assumed to be implicitly allowed for a compilable JUnit 5 test.

public class SmallMap_remove_Test {

    // Assuming SmallMap is a class available in the same package or imported,
    // with methods: put(Object key, Object value), remove(Object key), size(), containsKey(Object key)

    @Test
    public void removeKeyNotFoundInEmptyMap() throws Exception {
        // Scenario: Verifies that attempting to remove a key from an empty map returns null and leaves the map empty.
        // Covers branches: Branch 1
        // Setup:
        SmallMap instance = new SmallMap();
        Object key = new Object();
        // Method calls:
        Object result = instance.remove(key);
        // Assertions:
        Assertions.assertNull(result);
        Assertions.assertEquals(0, instance.size());
    }

    @Test
    public void removeKeyNotFoundInNonEmptyMap() throws Exception {
        // Scenario: Verifies that attempting to remove a key not present in a non-empty map returns null and does not alter the map's state.
        // Covers branches: Branch 1
        // Setup:
        SmallMap instance = new SmallMap();
        Object key1 = new Object();
        Object value1 = new Object();
        instance.put(key1, value1);
        Object nonExistentKey = new Object();
        // Method calls:
        Object result = instance.remove(nonExistentKey);
        // Assertions:
        Assertions.assertNull(result);
        Assertions.assertEquals(1, instance.size());
        Assertions.assertTrue(instance.containsKey(key1));
    }

    @Test
    public void removeOnlyEntry() throws Exception {
        // Scenario: Verifies that removing the sole entry from the map correctly returns its value and results in an empty map.
        // Covers branches: Branch 1, Branch 2
        // Setup:
        SmallMap instance = new SmallMap();
        Object key = new Object();
        Object value = new Object();
        instance.put(key, value);
        // Method calls:
        Object result = instance.remove(key);
        // Assertions:
        Assertions.assertSame(value, result);
        Assertions.assertEquals(0, instance.size());
        Assertions.assertFalse(instance.containsKey(key));
    }

    @Test
    public void removeFirstEntryFromMultiple() throws Exception {
        // Scenario: Verifies that removing the first entry from a map with multiple entries correctly returns its value and updates the map's contents and size.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        SmallMap instance = new SmallMap();
        Object key1 = new Object(); Object value1 = new Object(); instance.put(key1, value1);
        Object key2 = new Object(); Object value2 = new Object(); instance.put(key2, value2);
        Object key3 = new Object(); Object value3 = new Object(); instance.put(key3, value3);
        // Method calls:
        Object result = instance.remove(key1);
        // Assertions:
        Assertions.assertSame(value1, result);
        Assertions.assertEquals(2, instance.size());
        Assertions.assertFalse(instance.containsKey(key1));
        Assertions.assertTrue(instance.containsKey(key2));
        Assertions.assertTrue(instance.containsKey(key3));
    }

    @Test
    public void removeMiddleEntryFromMultiple() throws Exception {
        // Scenario: Verifies that removing a middle entry from a map with multiple entries correctly returns its value and updates the map's contents and size.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        SmallMap instance = new SmallMap();
        Object key1 = new Object(); Object value1 = new Object(); instance.put(key1, value1);
        Object key2 = new Object(); Object value2 = new Object(); instance.put(key2, value2);
        Object key3 = new Object(); Object value3 = new Object(); instance.put(key3, value3);
        // Method calls:
        Object result = instance.remove(key2);
        // Assertions:
        Assertions.assertSame(value2, result);
        Assertions.assertEquals(2, instance.size());
        Assertions.assertTrue(instance.containsKey(key1));
        Assertions.assertFalse(instance.containsKey(key2));
        Assertions.assertTrue(instance.containsKey(key3));
    }

    @Test
    public void removeLastEntryFromMultiple() throws Exception {
        // Scenario: Verifies that removing the last entry from a map with multiple entries correctly returns its value and updates the map's contents and size.
        // Covers branches: Branch 1, Branch 2, Branch 3
        // Setup:
        SmallMap instance = new SmallMap();
        Object key1 = new Object(); Object value1 = new Object(); instance.put(key1, value1);
        Object key2 = new Object(); Object value2 = new Object(); instance.put(key2, value2);
        Object key3 = new Object(); Object value3 = new Object(); instance.put(key3, value3);
        // Method calls:
        Object result = instance.remove(key3);
        // Assertions:
        Assertions.assertSame(value3, result);
        Assertions.assertEquals(2, instance.size());
        Assertions.assertTrue(instance.containsKey(key1));
        Assertions.assertTrue(instance.containsKey(key2));
        Assertions.assertFalse(instance.containsKey(key3));
    }
}