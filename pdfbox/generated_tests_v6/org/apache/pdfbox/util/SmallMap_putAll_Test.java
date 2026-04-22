package org.apache.pdfbox.util;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmallMap_putAll_Test {

    @Test
    public void putAll_happyPath() throws Exception {
        SmallMap instance = new SmallMap();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key1", "value1");
        otherMap.put("key2", "value2");
        instance.putAll(otherMap);
        Assertions.assertEquals(2, instance.size());
        Assertions.assertEquals("value1", instance.get("key1"));
        Assertions.assertEquals("value2", instance.get("key2"));
    }

    @Test
    public void putAll_existingKey_updatesValue() throws Exception {
        SmallMap instance = new SmallMap();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put("key1", "value1");
        instance.putAll(otherMap);
        otherMap.put("key1", "newValue1");
        instance.putAll(otherMap);
        Assertions.assertEquals(1, instance.size());
        Assertions.assertEquals("newValue1", instance.get("key1"));
    }

    @Test
    public void putAll_nullKeyOrValue_throwsNullPointerException() {
        SmallMap instance = new SmallMap();
        Map<String, String> otherMap = new HashMap<>();
        otherMap.put(null, "value1");
        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
        otherMap.clear();
        otherMap.put("key1", null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.putAll(otherMap));
    }
}