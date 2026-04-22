package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_setString_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testSetString_WithValidKeyAndValue_ShouldStoreCOSString() {
        // Arrange
        COSName key = COSName.getPDFName("TestKey");
        String value = "TestValue";

        // Act
        cosDictionary.setString(key, value);

        // Assert
        COSString storedValue = (COSString) cosDictionary.getItem(key);
        assertEquals(value, storedValue.getString(), "The stored COSString value should match the input value.");
    }

    @Test
    void testSetString_WithNullValue_ShouldRemoveItem() {
        // Arrange
        COSName key = COSName.getPDFName("TestKey");
        String value = "TestValue";
        cosDictionary.setString(key, value); // First set a value

        // Act
        cosDictionary.setString(key, null); // Now set to null

        // Assert
        assertNull(cosDictionary.getItem(key), "The item should be removed when null is set as value.");
    }

    @Test
    void testSetString_WithEmptyString_ShouldStoreEmptyCOSString() {
        // Arrange
        COSName key = COSName.getPDFName("TestKey");
        String value = "";

        // Act
        cosDictionary.setString(key, value);

        // Assert
        COSString storedValue = (COSString) cosDictionary.getItem(key);
        assertEquals(value, storedValue.getString(), "The stored COSString value should be an empty string.");
    }
}