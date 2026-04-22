package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class COSDictionary_getNameAsString_1_Test {

    @Test
    void testGetNameAsString_ReturnsValueWhenKeyExists() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName key = new COSName("exampleKey"); // Use the constructor to create a COSName
        COSString expectedValue = new COSString("exampleValue"); // Use COSString to store the value
        cosDictionary.setItem(key, expectedValue); // Set the item using COSName and COSString

        // Act
        String actualValue = cosDictionary.getNameAsString(key, "defaultValue");

        // Assert
        assertEquals(expectedValue.getString(), actualValue, "The value returned should match the expected value when the key exists.");
    }

    @Test
    void testGetNameAsString_ReturnsDefaultValueWhenKeyDoesNotExist() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName key = new COSName("nonExistentKey"); // Use the constructor to create a COSName
        String defaultValue = "defaultValue";

        // Act
        String actualValue = cosDictionary.getNameAsString(key, defaultValue);

        // Assert
        assertEquals(defaultValue, actualValue, "The value returned should be the default value when the key does not exist.");
    }

    @Test
    void testGetNameAsString_ReturnsDefaultValueWhenKeyIsNull() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName key = new COSName("nullKey"); // Use the constructor to create a COSName
        String defaultValue = "defaultValue";
        cosDictionary.setItem(key, null); // Simulate a null value for the key

        // Act
        String actualValue = cosDictionary.getNameAsString(key, defaultValue);

        // Assert
        assertEquals(defaultValue, actualValue, "The value returned should be the default value when the key's value is null.");
    }
}