package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

public class COSDictionary_getCOSObject_Test {

    @Test
    void getCOSObject_keyExistsAndValueIsCOSObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSString innerObject = new COSString("innerValue");
        COSObject expectedObject = new COSObject(innerObject);
        dictionary.put(key, expectedObject);

        // Method calls:
        COSObject result = dictionary.getCOSObject(key);

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertSame(expectedObject, result);
        COSBase retrievedInnerObject = result.getObject();
        Assertions.assertSame(innerObject, retrievedInnerInnerObject);
    }

    @Test
    void getCOSObject_keyDoesNotExist() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("NonExistentKey");

        // Method calls:
        COSObject result = dictionary.getCOSObject(key);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getCOSObject_keyExistsButValueIsNotCOSObject() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("AnotherKey");
        COSDictionary nonCOSObjectValue = new COSDictionary();
        dictionary.put(key, nonCOSObjectValue);

        // Method calls:
        COSObject result = dictionary.getCOSObject(key);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getCOSObject_nullKey() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = (COSName) null;

        // Method calls:
        COSObject result = dictionary.getCOSObject(key);

        // Assertions:
        Assertions.assertNull(result);
    }
}