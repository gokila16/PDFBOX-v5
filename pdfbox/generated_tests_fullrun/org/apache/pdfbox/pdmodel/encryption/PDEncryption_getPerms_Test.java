package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import java.util.Arrays;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDEncryption_getPerms_Test {

    @Test
    void getPerms_dictionaryContainsValidPermsString() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // Create the dictionary first
        PDEncryption instance = new PDEncryption(dictionary); // Pass the dictionary to the PDEncryption constructor
        byte[] expectedBytes = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16 };
        COSString cosString = new COSString(expectedBytes);
        dictionary.setItem(COSName.PERMS, cosString); // Now put values into the created dictionary

        // Method calls:
        byte[] result = instance.getPerms();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    void getPerms_dictionaryDoesNotContainPerms() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // Create the dictionary first
        PDEncryption instance = new PDEncryption(dictionary); // Pass the dictionary to the PDEncryption constructor

        // Method calls:
        byte[] result = instance.getPerms();

        // Assertions:
        Assertions.assertNull(result);
    }

    @Test
    void getPerms_dictionaryContainsEmptyPermsString() throws IOException {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // Create the dictionary first
        PDEncryption instance = new PDEncryption(dictionary); // Pass the dictionary to the PDEncryption constructor
        byte[] expectedBytes = new byte[] {};
        COSString cosString = new COSString(expectedBytes);
        dictionary.setItem(COSName.PERMS, cosString); // Now put values into the created dictionary

        // Method calls:
        byte[] result = instance.getPerms();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertArrayEquals(expectedBytes, result);
    }

    @Test
    void getPerms_dictionaryContainsNonStringPerms_throwsClassCastException() {
        // Setup:
        COSDictionary dictionary = new COSDictionary(); // Create the dictionary first
        PDEncryption instance = new PDEncryption(dictionary); // Pass the dictionary to the PDEncryption constructor
        COSArray cosArray = new COSArray();
        dictionary.setItem(COSName.PERMS, cosArray); // Now put values into the created dictionary

        // Method calls & Assertions:
        Assertions.assertThrows(ClassCastException.class, () -> instance.getPerms());
    }
}