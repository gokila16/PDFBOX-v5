package org.apache.pdfbox.cos;

import java.util.LinkedHashMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSDictionary_clear_Test {

    @Test
    void clearRemovesAllItems() throws Exception {
        LinkedHashMap<String, String> items = new LinkedHashMap<>();
        items.put("key1", "value1");
        items.put("key2", "value2");
        COSDictionary myClass = new COSDictionary();
        myClass.putAll(items);
        myClass.clear();
        Assertions.assertTrue(items.isEmpty(), "The map should be empty after clear() is called.");
    }

    @Test
    void clearUpdatesState() throws Exception {
        LinkedHashMap<String, String> items = new LinkedHashMap<>();
        COSDictionary myClass = new COSDictionary();
        myClass.putAll(items);
        myClass.clear();
        Assertions.assertTrue(myClass.getUpdateState().isUpdated(), "The state should be updated after clear() is called.");
    }

    @Test
    void clearOnEmptyMap() throws Exception {
        LinkedHashMap<String, String> items = new LinkedHashMap<>();
        COSDictionary myClass = new COSDictionary();
        myClass.putAll(items);
        Assertions.assertDoesNotThrow(() -> myClass.clear(), "Calling clear() on an empty map should not throw an exception.");
    }
}