package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class COSDictionaryMap_remove_Test {

    @Test
    void removeKeySuccessfully() throws Exception {
        COSDictionaryMap instance = new COSDictionaryMap((Map<String, Object>) null, (COSDictionary) null);
        String key = "testKey"; // Changed to a String key
        instance.put(key, new Object()); // Assuming a put method exists for setup
        instance.remove(key);
        Assertions.assertNull(instance.get(key)); // Assuming a get method exists to verify removal
    }

    @Test
    void removeNonExistentKey() throws Exception {
        COSDictionaryMap instance = new COSDictionaryMap((Map<String, Object>) null, (COSDictionary) null);
        String key = "nonExistentKey"; // Changed to a String key
        instance.remove(key);
        Assertions.assertThrows(NullPointerException.class, () -> instance.get(key)); // Assuming a get method exists
    }

    @Test
    void removeNullKey() throws Exception {
        COSDictionaryMap instance = new COSDictionaryMap((Map<String, Object>) null, (COSDictionary) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.remove(null));
    }
}