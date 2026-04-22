package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_setName_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testSetName_WithValidKeyAndValue_ShouldSetCOSName() {
        // Arrange
        COSName key = COSName.getPDFName("TestKey");
        String value = "TestValue";

        // Act
        cosDictionary.setName(key, value);

        // Assert
        COSName expectedName = COSName.getPDFName(value);
        assertEquals(expectedName, cosDictionary.getItem(key), "The COSName should be set correctly for the given key.");
    }

    @Test
    void testSetName_WithNullValue_ShouldRemoveItem() {
        // Arrange
        COSName key = COSName.getPDFName("TestKey");

        // Act
        cosDictionary.setName(key, null);

        // Assert
        assertNull(cosDictionary.getItem(key), "The item should be removed when the value is null.");
    }

    @Test
    void testSetName_WithEmptyValue_ShouldSetEmptyCOSName() {
        // Arrange
        COSName key = COSName.getPDFName("TestKey");
        String emptyValue = "";

        // Act
        cosDictionary.setName(key, emptyValue);

        // Assert
        COSName expectedName = COSName.getPDFName(emptyValue);
        assertEquals(expectedName, cosDictionary.getItem(key), "The COSName should be set to an empty name for the given key.");
    }
}