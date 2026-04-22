package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_getObjectFromPath_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        // Initialize a COSDictionary with some test data
        cosDictionary = new COSDictionary();
        
        // Create a COSArray and add it to the dictionary
        COSArray cosArray = new COSArray();
        cosArray.add(new COSString("First Element"));
        cosArray.add(new COSString("Second Element"));
        cosDictionary.setItem("ArrayKey", cosArray);
        
        // Add a nested dictionary
        COSDictionary nestedDictionary = new COSDictionary();
        nestedDictionary.setItem("NestedKey", new COSString("Nested Value"));
        cosDictionary.setItem("DictKey", nestedDictionary);
    }

    @Test
    void testGetObjectFromPath_WithArrayElement() {
        // Test retrieving an element from the array
        COSBase result = cosDictionary.getObjectFromPath("ArrayKey[1]");
        assertEquals("Second Element", result instanceof COSString ? ((COSString) result).getString() : null);
    }

    @Test
    void testGetObjectFromPath_WithNestedDictionary() {
        // Test retrieving a value from a nested dictionary
        COSBase result = cosDictionary.getObjectFromPath("DictKey/NestedKey");
        assertEquals("Nested Value", result instanceof COSString ? ((COSString) result).getString() : null);
    }

    @Test
    void testGetObjectFromPath_WithInvalidPath() {
        // Test retrieving a non-existent path
        COSBase result = cosDictionary.getObjectFromPath("InvalidKey");
        assertNull(result);
    }

    @Test
    void testGetObjectFromPath_WithInvalidArrayIndex() {
        // Test retrieving an invalid array index
        COSBase result = cosDictionary.getObjectFromPath("ArrayKey[5]");
        assertNull(result);
    }
}