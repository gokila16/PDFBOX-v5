package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;

public class COSDictionary_removeItem_Test {

    @Test
    void removeItemExistingKey() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); COSName key = new COSName("TestKey"); COSBase value = new COSName("TestValue"); dictionary.setItem(key, value);
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSBase value = new COSName("TestValue");
        dictionary.setItem(key, value);

        // Method calls: dictionary.removeItem(key);
        dictionary.removeItem(key);

        // Assertions: assertFalse(dictionary.containsKey(key)); assertEquals(0, dictionary.size());
        assertFalse(dictionary.containsKey(key));
        assertEquals(0, dictionary.size());
    }

    @Test
    void removeItemNonExistingKey() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); COSName existingKey = new COSName("ExistingKey"); COSBase existingValue = new COSName("ExistingValue"); dictionary.setItem(existingKey, existingValue); COSName nonExistingKey = new COSName("NonExistingKey");
        COSDictionary dictionary = new COSDictionary();
        COSName existingKey = new COSName("ExistingKey");
        COSBase existingValue = new COSName("ExistingValue");
        dictionary.setItem(existingKey, existingValue);
        COSName nonExistingKey = new COSName("NonExistingKey");

        // Method calls: dictionary.removeItem(nonExistingKey);
        dictionary.removeItem(nonExistingKey);

        // Assertions: assertTrue(dictionary.containsKey(existingKey)); assertEquals(1, dictionary.size());
        assertTrue(dictionary.containsKey(existingKey));
        assertEquals(1, dictionary.size());
    }

    @Test
    void removeItemNullKeyWhenPresent() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); COSName nullKey = (COSName) null; COSBase nullValue = new COSName("NullValue"); dictionary.setItem(nullKey, nullValue); COSName existingKey = new COSName("ExistingKey"); COSBase existingValue = new COSName("ExistingValue"); dictionary.setItem(existingKey, existingValue);
        COSDictionary dictionary = new COSDictionary();
        COSName nullKey = (COSName) null;
        COSBase nullValue = new COSName("NullValue");
        dictionary.setItem(nullKey, nullValue);
        COSName existingKey = new COSName("ExistingKey");
        COSBase existingValue = new COSName("ExistingValue");
        dictionary.setItem(existingKey, existingValue);

        // Method calls: dictionary.removeItem(nullKey);
        dictionary.removeItem(nullKey);

        // Assertions: assertFalse(dictionary.containsKey(nullKey)); assertTrue(dictionary.containsKey(existingKey)); assertEquals(1, dictionary.size());
        assertFalse(dictionary.containsKey(nullKey));
        assertTrue(dictionary.containsKey(existingKey));
        assertEquals(1, dictionary.size());
    }

    @Test
    void removeItemNullKeyWhenNotPresent() throws Exception {
        // Setup: COSDictionary dictionary = new COSDictionary(); COSName existingKey = new COSName("ExistingKey"); COSBase existingValue = new COSName("ExistingValue"); dictionary.setItem(existingKey, existingValue);
        COSDictionary dictionary = new COSDictionary();
        COSName existingKey = new COSName("ExistingKey");
        COSBase existingValue = new COSName("ExistingValue");
        dictionary.setItem(existingKey, existingValue);

        // Method calls: dictionary.removeItem((COSName) null);
        dictionary.removeItem((COSName) null);

        // Assertions: assertTrue(dictionary.containsKey(existingKey)); assertEquals(1, dictionary.size());
        assertTrue(dictionary.containsKey(existingKey));
        assertEquals(1, dictionary.size());
    }
}