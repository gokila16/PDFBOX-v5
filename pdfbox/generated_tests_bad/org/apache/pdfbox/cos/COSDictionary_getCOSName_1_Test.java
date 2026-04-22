package org.apache.pdfbox.cos;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSBase;

class COSDictionary_getCOSName_1_Test {

    @Test
    void getCOSName_keyExistsAndIsCOSName() throws Exception {
        // Scenario: The dictionary contains the key, and its value is a COSName.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSName expectedName = new COSName("ExpectedName");
        dictionary.put(key, expectedName);
        COSName defaultValue = new COSName("Default");
        // Method calls:
        COSName result = dictionary.getCOSName(key, defaultValue);
        // Assertions:
        assertEquals(expectedName, result);
    }

    @Test
    void getCOSName_keyExistsAndIsNotCOSName() throws Exception {
        // Scenario: The dictionary contains the key, but its value is not a COSName (e.g., COSString).
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("TestKey");
        COSString nonCOSNameValue = new COSString("NotAName");
        dictionary.put(key, nonCOSNameValue);
        COSName defaultValue = new COSName("Default");
        // Method calls:
        COSName result = dictionary.getCOSName(key, defaultValue);
        // Assertions:
        assertEquals(defaultValue, result);
    }

    @Test
    void getCOSName_keyDoesNotExist() throws Exception {
        // Scenario: The key does not exist in the dictionary.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("NonExistentKey");
        COSName defaultValue = new COSName("Default");
        // Method calls:
        COSName result = dictionary.getCOSName(key, defaultValue);
        // Assertions:
        assertEquals(defaultValue, result);
    }

    @Test
    void getCOSName_keyExistsAndIsNull() throws Exception {
        // Scenario: The key exists in the dictionary, and its value is null.
        // Covers branches: Branch 1
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSName key = new COSName("TestKeyWithNullValue");
        dictionary.put(key, (COSBase) null);
        COSName defaultValue = new COSName("Default");
        // Method calls:
        COSName result = dictionary.getCOSName(key, defaultValue);
        // Assertions:
        assertEquals(defaultValue, result);
    }
}