package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class COSDictionary_getCOSArray_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testGetCOSArray_ReturnsCOSArray_WhenKeyExists() {
        // Arrange
        COSName key = COSName.getPDFName("arrayKey");
        COSArray expectedArray = new COSArray();
        expectedArray.add(COSInteger.get(1L)); // Use the public method to create COSInteger
        expectedArray.add(COSInteger.get(2L)); // Use the public method to create COSInteger
        expectedArray.add(COSInteger.get(3L)); // Use the public method to create COSInteger
        cosDictionary.setItem(key, expectedArray);

        // Act
        COSArray actualArray = cosDictionary.getCOSArray(key);

        // Assert
        assertEquals(expectedArray, actualArray, "The returned COSArray should match the expected COSArray.");
    }

    @Test
    void testGetCOSArray_ReturnsNull_WhenKeyDoesNotExist() {
        // Arrange
        COSName nonExistentKey = COSName.getPDFName("nonExistentKey");

        // Act
        COSArray actualArray = cosDictionary.getCOSArray(nonExistentKey);

        // Assert
        assertNull(actualArray, "The returned COSArray should be null when the key does not exist.");
    }

    @Test
    void testGetCOSArray_ReturnsNull_WhenValueIsNotCOSArray() {
        // Arrange
        COSName key = COSName.getPDFName("nonArrayKey");
        COSInteger nonArrayValue = COSInteger.get(42L); // Use the public method to create COSInteger
        cosDictionary.setItem(key, nonArrayValue);

        // Act
        COSArray actualArray = cosDictionary.getCOSArray(key);

        // Assert
        assertNull(actualArray, "The returned COSArray should be null when the value is not a COSArray.");
    }
}