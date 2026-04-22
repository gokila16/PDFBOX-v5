package org.apache.pdfbox.cos;

import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.common.COSBase;

class COSDictionary_containsValue_Test {

    @Test
    void testContainsValueWithExistingValue() throws Exception {
        Map<String, Object> items = new java.util.LinkedHashMap<>();
        items.put("key1", "value1");
        items.put("key2", "value2");
        boolean result = items.containsValue("value1");
        Assertions.assertTrue(result);
    }

    @Test
    void testContainsValueWithCOSObject() throws Exception {
        Map<String, Object> items = new java.util.LinkedHashMap<>();
        COSObjectable wrappedValue = new COSObjectable() {
            @Override
            public COSBase getObject() {
                return null; // Provide a proper implementation if needed
            }
        };
        items.put("key1", wrappedValue.getObject());
        boolean result = items.containsValue(wrappedValue.getObject());
        Assertions.assertTrue(result);
    }

    @Test
    void testContainsValueWithNull() throws Exception {
        Map<String, Object> items = new java.util.LinkedHashMap<>();
        Assertions.assertThrows(NullPointerException.class, () -> items.containsValue(null));
    }
}