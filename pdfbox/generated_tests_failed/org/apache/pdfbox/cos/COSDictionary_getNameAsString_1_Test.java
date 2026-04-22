package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;
import java.lang.NullPointerException;

public class COSDictionary_getNameAsString_1_Test {

    @Test
    public void getNameAsString_keyNotFound_returnsDefaultValue() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // A COSDictionary instance (assumed to be empty or not containing the key).
        // Replaced hallucinated COSName.getPDFName with COSName constructor
        COSName keyCOSName = new COSName("nonExistentKey");
        String defaultValue = "fallbackString";

        // Method calls:
        String result = dictionary.getNameAsString(keyCOSName, defaultValue);

        // Assertions:
        Assertions.assertEquals("fallbackString", result);
    }

    @Test
    public void getNameAsString_keyNotFound_defaultIsNull_returnsNull() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // A COSDictionary instance (assumed to be empty or not containing the key).
        // Replaced hallucinated COSName.getPDFName with COSName constructor
        COSName keyCOSName = new COSName("nonExistentKey");
        String defaultValue = null;

        // Method calls:
        String result = dictionary.getNameAsString(keyCOSName, defaultValue);

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    public void getNameAsString_keyFound_returnsActualValue() throws Exception {
        // Setup:
        // A COSDictionary instance containing an entry where keyCOSName maps to valueCOSName.
        // (Note: The dictionary is assumed to be pre-populated for this test.
        // Using setItem to achieve this state as it's the public API for COSDictionary.)
        COSDictionary dictionary = new COSDictionary();
        // Replaced hallucinated COSName.getPDFName with COSName constructor
        COSName keyCOSName = new COSName("existingKey");
        // Replaced hallucinated COSName.getPDFName with COSName constructor
        COSName valueCOSName = new COSName("actualValue");
        dictionary.setItem(keyCOSName, valueCOSName); // Populating the dictionary
        String defaultValue = "fallbackString";

        // Method calls:
        String result = dictionary.getNameAsString(keyCOSName, defaultValue);

        // Assertions:
        Assertions.assertEquals("actualValue", result);
    }

    @Test
    public void getNameAsString_keyFound_defaultIsNull_returnsActualValue() throws Exception {
        // Setup:
        // A COSDictionary instance containing an entry where keyCOSName maps to valueCOSName.
        // (Note: The dictionary is assumed to be pre-populated for this test.
        // Using setItem to achieve this state as it's the public API for COSDictionary.)
        COSDictionary dictionary = new COSDictionary();
        // Replaced hallucinated COSName.getPDFName with COSName constructor
        COSName keyCOSName = new COSName("anotherExistingKey");
        // Replaced hallucinated COSName.getPDFName with COSName constructor
        COSName valueCOSName = new COSName("anotherActualValue");
        dictionary.setItem(keyCOSName, valueCOSName); // Populating the dictionary
        String defaultValue = null;

        // Method calls:
        String result = dictionary.getNameAsString(keyCOSName, defaultValue);

        // Assertions:
        Assertions.assertEquals("anotherActualValue", result);
    }

    @Test
    public void getNameAsString_nullKey_throwsNullPointerException() {
        // Setup:
        COSDictionary receiver = new COSDictionary(); // A COSDictionary instance.
        COSName keyCOSName = null;
        String defaultValue = "fallbackString";

        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> receiver.getNameAsString(keyCOSName, defaultValue));
    }
}