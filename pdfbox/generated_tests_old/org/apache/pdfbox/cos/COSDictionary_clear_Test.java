package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertTrue;

class COSDictionary_clear_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        // Initialize the COSDictionary with some items
        cosDictionary = new COSDictionary();
        cosDictionary.items = new HashMap<>();
        cosDictionary.items.put(COSName.getPDFName("key1"), new COSString("value1"));
        cosDictionary.items.put(COSName.getPDFName("key2"), new COSString("value2"));
    }

    @Test
    void testClearRemovesAllItems() {
        // Ensure the dictionary is not empty before clearing
        assertTrue(!cosDictionary.items.isEmpty(), "COSDictionary should have items before clear() is called.");

        // Call the clear method
        cosDictionary.clear();

        // Assert that the items map is empty after calling clear()
        assertTrue(cosDictionary.items.isEmpty(), "COSDictionary should be empty after clear() is called.");
    }
}