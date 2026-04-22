package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionary_getKeyForValue_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
        
        // Adding items directly to the COSDictionary
        // Assuming there's a method to set individual items in COSDictionary
        cosDictionary.setItem(COSName.getPDFName("Key1"), new COSString("Value1"));
        cosDictionary.setItem(COSName.getPDFName("Key2"), new COSString("Value2"));
    }

    @Test
    void testGetKeyForValue_existingValue() {
        // Test for a direct match
        COSName resultKey = cosDictionary.getKeyForValue(new COSString("Value1"));
        assertEquals(COSName.getPDFName("Key1"), resultKey, "The key for 'Value1' should be 'Key1'.");
    }

    @Test
    void testGetKeyForValue_nonExistingValue() {
        // Test for a value that does not exist
        COSName resultKey = cosDictionary.getKeyForValue(new COSString("NonExistentValue"));
        assertNull(resultKey, "The key for a non-existent value should be null.");
    }
}