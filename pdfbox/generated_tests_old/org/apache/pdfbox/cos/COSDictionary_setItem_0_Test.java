package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class COSDictionary_setItem_0_Test {

    private COSDictionary cosDictionary;
    private COSName testKey;
    private COSBase testValue;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
        testKey = COSName.getPDFName("TestKey");
        testValue = new COSString("TestValue");
    }

    @Test
    void testSetItem_WithNonNullValue_ShouldAddItemToDictionary() {
        // Act
        cosDictionary.setItem(testKey, testValue);

        // Assert
        assertEquals(testValue, cosDictionary.getItem(testKey), "The item should be correctly set in the dictionary.");
    }

    @Test
    void testSetItem_WithNullValue_ShouldRemoveItemFromDictionary() {
        // Arrange
        cosDictionary.setItem(testKey, testValue); // First, add the item

        // Act
        cosDictionary.setItem(testKey, null);

        // Assert
        assertNull(cosDictionary.getItem(testKey), "The item should be removed from the dictionary when set to null.");
    }

    @Test
    void testSetItem_WithIndirectCOSObject_ShouldWrapAndAddItem() {
        // Arrange
        COSDictionary indirectDictionary = new COSDictionary();
        indirectDictionary.setItem(COSName.getPDFName("IndirectKey"), new COSString("IndirectValue"));
        
        // Act
        cosDictionary.setItem(testKey, indirectDictionary);

        // Assert
        assertNotNull(cosDictionary.getItem(testKey), "The indirect COSDictionary should be wrapped and added to the dictionary.");
        assertTrue(cosDictionary.getItem(testKey) instanceof COSObject, "The item should be wrapped in a COSObject.");
    }

    @Test
    void testSetItem_WithCOSArray_ShouldWrapAndAddItem() {
        // Arrange
        COSArray cosArray = new COSArray();
        cosArray.add(new COSString("ArrayValue"));

        // Act
        cosDictionary.setItem(testKey, cosArray);

        // Assert
        assertNotNull(cosDictionary.getItem(testKey), "The COSArray should be wrapped and added to the dictionary.");
        assertTrue(cosDictionary.getItem(testKey) instanceof COSObject, "The item should be wrapped in a COSObject.");
    }
}