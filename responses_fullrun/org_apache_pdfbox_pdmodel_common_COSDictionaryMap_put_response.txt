package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

// Assuming COSDictionaryMap is in the same package or implicitly available.
// Assuming COSDictionary is in org.apache.pdfbox.cos package.

class COSDictionaryMap_put_Test {

    @Test
    void put_valueIsNull_throwsNullPointerException() {
        // Scenario: Verify that calling put with a null value throws a NullPointerException when attempting to call getCOSObject() on the null object.
        // Covers branches: Branch 1.1
        // Setup:
        Map<Object, Object> actualsMap = new HashMap<>();
        COSDictionaryMap instance = new COSDictionaryMap(actualsMap, (org.apache.pdfbox.cos.COSDictionary)null);
        Object key = null; // As per construction constraints, only null is allowed for K.
        Object value = null; // As per construction constraints, only null is allowed for V.
        // Method calls:
        // instance.put(key, value)
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.put(key, value));
    }

    @Test
    void put_valueIsNotCOSObjectable_throwsClassCastException() {
        // Scenario: Verify that calling put with a value that is not assignable to COSObjectable throws a ClassCastException.
        // Covers branches: Branch 1.2
        // Setup:
        Map<Object, Object> actualsMap = new HashMap<>();
        COSDictionaryMap instance = new COSDictionaryMap(actualsMap, (org.apache.pdfbox.cos.COSDictionary)null);
        Object key = null; // As per construction constraints, only null is allowed for K.
        Object value = new Object(); // Using a basic Object to trigger ClassCastException.
        // Method calls:
        // instance.put(key, value)
        // Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> instance.put(key, value));
    }
}