package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmallMap_put_Test {

    @Test
    public void putNullKeyThrowsException() throws Exception {
        // Scenario: Calling put with a null key throws NullPointerException.
        // Covers branches: Branch 1 (true)
        // Setup: SmallMap instance = new SmallMap();
        SmallMap instance = new SmallMap();
        // Method calls: Assertions.assertThrows(NullPointerException.class, () -> instance.put((String) null, (Integer) 1));
        Assertions.assertThrows(NullPointerException.class, () -> instance.put((String) null, (Integer) 1));
        // Assertions: The NullPointerException is thrown as expected.
    }

    @Test
    public void putNullValueThrowsException() throws Exception {
        // Scenario: Calling put with a null value throws NullPointerException.
        // Covers branches: Branch 1 (true)
        // Setup: SmallMap instance = new SmallMap();
        SmallMap instance = new SmallMap();
        // Method calls: Assertions.assertThrows(NullPointerException.class, () -> instance.put("key1", (Integer) null));
        Assertions.assertThrows(NullPointerException.class, () -> instance.put("key1", (Integer) null));
        // Assertions: The NullPointerException is thrown as expected.
    }

    @Test
    public void putIntoEmptyMap() throws Exception {
        // Scenario: Putting a new key-value pair into an empty map initializes mapArr and returns null.
        // Covers branches: Branch 1 (false), Branch 2 (true)
        // Setup: SmallMap instance = new SmallMap();
        SmallMap instance = new SmallMap();
        // Method calls: Object result = instance.put("key1", 10);
        Object result = instance.put("key1", 10);
        // Assertions: Assertions.assertNull(result);
        Assertions.assertNull(result);
    }

    @Test
    public void putNewKeyIntoNonEmptyMap() throws Exception {
        // Scenario: Putting a new key-value pair into a non-empty map adds the pair and returns null.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (true)
        // Setup: SmallMap instance = new SmallMap();
        SmallMap instance = new SmallMap();
        instance.put("key1", 10); // Pre-populate the map
        // Method calls: Object result = instance.put("key2", 20);
        Object result = instance.put("key2", 20);
        // Assertions: Assertions.assertNull(result);
        Assertions.assertNull(result);
    }

    @Test
    public void putExistingKeyIntoNonEmptyMap() throws Exception {
        // Scenario: Putting an existing key with a new value replaces the old value and returns the old value.
        // Covers branches: Branch 1 (false), Branch 2 (false), Branch 3 (false)
        // Setup: SmallMap instance = new SmallMap();
        SmallMap instance = new SmallMap();
        instance.put("key1", 10); // Pre-populate the map
        // Method calls: Object result = instance.put("key1", 100);
        Object result = instance.put("key1", 100);
        // Assertions: Assertions.assertEquals(10, result);
        Assertions.assertEquals(10, result);
    }
}