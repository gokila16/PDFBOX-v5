package org.apache.pdfbox.util;

import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.HashMap;
import static org.junit.jupiter.api.Assertions;

class SmallMap_put_Test {

    @Test
    void putHappyPathTest() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        String key = "key1";
        String value = "value1";
        Assertions.assertNull(instance.put(key, value));
    }

    @Test
    void putReplaceValueTest() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        String key = "key1";
        String initialValue = "value1";
        String newValue = "value2";
        instance.put(key, initialValue);
        Assertions.assertEquals(initialValue, instance.put(key, newValue));
    }

    @Test
    void putNullKeyOrValueTest() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        String value = "value1";
        Assertions.assertThrows(NullPointerException.class, () -> instance.put(null, value));
    }

    @Test
    void putNullValueTest() throws Exception {
        SmallMap<String, String> instance = new SmallMap<>();
        String key = "key1";
        Assertions.assertThrows(NullPointerException.class, () -> instance.put(key, null));
    }
}