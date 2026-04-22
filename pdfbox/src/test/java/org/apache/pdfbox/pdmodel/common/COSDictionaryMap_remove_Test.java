package org.apache.pdfbox.pdmodel.common;

import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionaryMap_remove_Test {

    @Test
    void removeExistingStringKey() throws Exception {
        // Setup:
        String testKey = "testKey";
        String testValue = "testValue";
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(new COSName(testKey), new COSString(testValue));
        Map<Object, Object> actualsMap = new HashMap<>();
        actualsMap.put(testKey, testValue);
        COSDictionaryMap instance = new COSDictionaryMap(actualsMap, cosDictionary);

        // Method calls:
        Object removedValue = instance.remove(testKey);

        // Assertions:
        Assertions.assertEquals(testValue, removedValue);
        Assertions.assertFalse(cosDictionary.containsKey(new COSName(testKey)));
        Assertions.assertFalse(actualsMap.containsKey(testKey));
    }

    @Test
    void removeNonExistentStringKey() throws Exception {
        // Setup:
        String existingKey = "existingKey";
        String existingValue = "existingValue";
        String nonExistentKey = "nonExistentKey";
        COSDictionary cosDictionary = new COSDictionary();
        cosDictionary.setItem(new COSName(existingKey), new COSString(existingValue));
        Map<Object, Object> actualsMap = new HashMap<>();
        actualsMap.put(existingKey, existingValue);
        COSDictionaryMap instance = new COSDictionaryMap(actualsMap, cosDictionary);

        // Method calls:
        Object removedValue = instance.remove(nonExistentKey);

        // Assertions:
        Assertions.assertNull(removedValue);
        Assertions.assertTrue(cosDictionary.containsKey(new COSName(existingKey)));
        Assertions.assertTrue(actualsMap.containsKey(existingKey));
    }

    @Test
    void removeNonStringKeyThrowsClassCastException() throws Exception {
        // Setup:
        Object nonStringKey = new Object();
        COSDictionary cosDictionary = new COSDictionary();
        Map<Object, Object> actualsMap = new HashMap<>();
        COSDictionaryMap instance = new COSDictionaryMap(actualsMap, cosDictionary);

        // Method calls & Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> instance.remove(nonStringKey));
    }
}