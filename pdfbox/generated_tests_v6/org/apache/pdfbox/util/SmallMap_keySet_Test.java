package org.apache.pdfbox.util;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SmallMap_keySet_Test {

    @Test
    void testKeySetReturnsEmptySetWhenMapIsEmpty() throws Exception {
        SmallMap instance = new SmallMap();
        Set<Object> result = instance.keySet();
        Assertions.assertEquals(Collections.emptySet(), result);
    }

    @Test
    void testKeySetReturnsCorrectKeysWhenMapIsNotEmpty() throws Exception {
        SmallMap instance = new SmallMap(); 
        // TODO: Add code to populate the map with key-value pairs
        Set<Object> result = instance.keySet();
        Set<Object> expectedKeysSet = new LinkedHashSet<>(); // Define expected keys based on the populated map
        Assertions.assertEquals(expectedKeysSet, result);
    }

    @Test
    void testKeySetReturnsUnmodifiableSet() throws Exception {
        SmallMap instance = new SmallMap(); 
        // TODO: Add code to populate the map with key-value pairs
        Set<Object> result = instance.keySet();
        Object someKey = new Object(); // Define someKey based on the populated map
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.add(someKey));
    }
}