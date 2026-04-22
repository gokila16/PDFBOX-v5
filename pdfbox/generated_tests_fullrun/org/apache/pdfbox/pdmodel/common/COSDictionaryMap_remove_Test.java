package org.apache.pdfbox.pdmodel.common;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.ClassCastException;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.String;
import java.util.Map;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary; // Added based on constructor signature

class COSDictionaryMap_remove_Test
{
    // Assuming COSDictionaryMap is a class that takes a Map and a COSDictionary in its constructor
    // and has a remove method as described in the test plan.
    // For the purpose of this test, we need a minimal mock/stub of COSDictionaryMap
    // that allows the tests to compile and trigger the expected exceptions.
    // Since we cannot define new classes, we must assume COSDictionaryMap exists
    // and its constructor and remove method behave as implied by the test plan.
    // The test plan implies the following structure for COSDictionaryMap's remove method:
    // public V remove(Object key) {
    //     if (map == null) { // map is an internal field
    //         // This path leads to NullPointerException if map.removeItem is called
    //         // and map is null.
    //         // So, if map is null, map.removeItem will throw NPE.
    //     }
    //     // ...
    //     // (String)key cast
    //     // ...
    // }

    // Test 1: removeKeyWhenKeyIsStringCausesNullPointerException
    // Scenario: Verify that removing a String key causes a NullPointerException because the internal map field is null.
    // Covers branches: Branch 1
    @Test
    void removeKeyWhenKeyIsStringCausesNullPointerException() throws Exception
    {
        // Setup
        // The test plan implies COSDictionaryMap has a constructor that takes a Map and a COSDictionary.
        // We are passing null for both to simulate the internal map field being null.
        COSDictionaryMap instance = new COSDictionaryMap((Map)null, (COSDictionary)null);
        Object key = "testKey";

        // Assertions
        // The lambda expression captures the call to instance.remove(key)
        // and asserts that it throws a NullPointerException.
        Assertions.assertThrows(NullPointerException.class, () -> instance.remove(key));
    }

    // Test 2: removeKeyWhenKeyIsNotStringCausesClassCastException
    // Scenario: Verify that removing a non-String key causes a ClassCastException due to the explicit cast in the implementation.
    // Covers branches: Branch 2
    @Test
    void removeKeyWhenKeyIsNotStringCausesClassCastException() throws Exception
    {
        // Setup
        // The test plan implies COSDictionaryMap has a constructor that takes a Map and a COSDictionary.
        // We are passing null for both, though for this test, the internal map's state is less relevant
        // than the type of the 'key' argument.
        COSDictionaryMap instance = new COSDictionaryMap((Map)null, (COSDictionary)null);
        Object key = new Object(); // A non-String object

        // Assertions
        // The lambda expression captures the call to instance.remove(key)
        // and asserts that it throws a ClassCastException.
        // This exception is expected because the implementation attempts to cast 'key' to String.
        Assertions.assertThrows(ClassCastException.class, () -> instance.remove(key));
    }
}