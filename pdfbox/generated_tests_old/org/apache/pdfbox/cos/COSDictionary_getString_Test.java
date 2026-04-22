package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionary_getString_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testGetString_ReturnsCorrectString_WhenKeyExists() {
        // Arrange
        COSName key = COSName.getPDFName("TestKey");
        COSString expectedValue = new COSString("ExpectedString");
        cosDictionary.setItem(key, expectedValue);

        // Act
        String actualValue = cosDictionary.getString(key);

        // Assert
        assertEquals("ExpectedString", actualValue, "The returned string should match the expected value.");
    }

    @Test
    void testGetString_ReturnsNull_WhenKeyDoesNotExist() {
        // Arrange
        COSName key = COSName.getPDFName("NonExistentKey");

        // Act
        String actualValue = cosDictionary.getString(key);

        // Assert
        assertNull(actualValue, "The returned value should be null when the key does not exist.");
    }

    @Test
    void testGetString_ReturnsNull_WhenValueIsNotString() {
        // Arrange
        COSName key = COSName.getPDFName("NonStringKey");
        COSBase nonStringValue = new COSInteger(123L, false); // Provide the required boolean parameter
        cosDictionary.setItem(key, nonStringValue);

        // Act
        String actualValue = cosDictionary.getString(key);

        // Assert
        assertNull(actualValue, "The returned value should be null when the value is not a COSString.");
    }
}