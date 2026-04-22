package org.apache.pdfbox.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SmallMap_keySet_Test {

    @Test
    public void keySetReturnsEmptySetWhenMapIsEmpty() throws Exception {
        // Setup:
        SmallMap instance = new SmallMap();

        // Method calls:
        Set<Object> result = instance.keySet();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertSame(Collections.emptySet(), result);
    }

    @Test
    public void keySetReturnsUnmodifiableSetWithCorrectKeysWhenMapIsNotEmpty() throws Exception {
        // Setup:
        SmallMap instance = new SmallMap();
        instance.put("key1", "value1");
        instance.put("key2", "value2");
        instance.put("key3", "value3");

        // Method calls:
        Set<Object> result = instance.keySet();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(3, result.size());
        Assertions.assertTrue(result.contains("key1"));
        Assertions.assertTrue(result.contains("key2"));
        Assertions.assertTrue(result.contains("key3"));
        List<Object> expectedOrder = new ArrayList<>();
        expectedOrder.add("key1");
        expectedOrder.add("key2");
        expectedOrder.add("key3");
        Assertions.assertEquals(expectedOrder, new ArrayList<>(result));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.add("newKey"));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.remove("key1"));
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.clear());
    }
}