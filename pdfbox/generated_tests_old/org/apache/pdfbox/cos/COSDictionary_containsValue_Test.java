package org.apache.pdfbox.cos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class COSDictionary_containsValue_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testContainsValue_WithExistingValue_ShouldReturnTrue() {
        // Arrange
        COSString existingValue = new COSString("TestValue");
        cosDictionary.setItem("key1", existingValue);

        // Act
        boolean result = cosDictionary.containsValue(existingValue);

        // Assert
        assertTrue(result, "The COSDictionary should contain the existing value.");
    }

    @Test
    void testContainsValue_WithNonExistingValue_ShouldReturnFalse() {
        // Arrange
        COSString nonExistingValue = new COSString("NonExistentValue");

        // Act
        boolean result = cosDictionary.containsValue(nonExistingValue);

        // Assert
        assertFalse(result, "The COSDictionary should not contain a non-existing value.");
    }

    @Test
    void testContainsValue_WithCOSObjectContainingValue_ShouldReturnTrue() {
        // Arrange
        COSString existingValue = new COSString("COSObjectValue");
        cosDictionary.setItem("key2", existingValue);

        // Act
        boolean result = cosDictionary.containsValue(existingValue);

        // Assert
        assertTrue(result, "The COSDictionary should contain the value from the COSObject.");
    }

    @Test
    void testContainsValue_WithCOSObjectNotContainingValue_ShouldReturnFalse() {
        // Arrange
        COSString cosObject = new COSString("DifferentValue");

        // Act
        boolean result = cosDictionary.containsValue(cosObject);

        // Assert
        assertFalse(result, "The COSDictionary should not contain the value from the COSObject if it is not present.");
    }
}