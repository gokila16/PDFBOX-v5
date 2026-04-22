package org.apache.pdfbox.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SmallMap_values_Test {

    @Test
    void happyPathTest() throws Exception {
        SmallMap instance = new SmallMap(); 
        instance.put("key1", "value1");
        instance.put("key2", "value2");
        instance.put("key3", "value3");
        Collection<String> result = instance.values();
        Assertions.assertEquals(new LinkedHashSet<>(Set.of("value1", "value2", "value3")), new LinkedHashSet<>(result));
    }

    @Test
    void emptyMapTest() throws Exception {
        SmallMap instance = new SmallMap();
        Collection<String> result = instance.values();
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    void unmodifiableCollectionTest() throws Exception {
        SmallMap instance = new SmallMap(); 
        instance.put("key1", "value1");
        Collection<String> result = instance.values();
        Assertions.assertThrows(UnsupportedOperationException.class, () -> result.add("newValue"));
    }
}