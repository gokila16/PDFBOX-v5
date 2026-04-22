package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionary_getNameAsString_0_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = new COSDictionary();
    }

    @Test
    void testGetNameAsString_WithCOSName() {
        // Arrange
        COSName key = COSName.getPDFName("TestName");
        COSName value = COSName.getPDFName("ExpectedValue");
        cosDictionary.setItem(key, value);

        // Act
        String result = cosDictionary.getNameAsString(key);

        // Assert
        assertEquals("ExpectedValue", result, "The returned string should match the expected value from COSName.");
    }

    @Test
    void testGetNameAsString_WithCOSString() {
        // Arrange
        COSName key = COSName.getPDFName("TestStringKey");
        COSString value = new COSString("ExpectedStringValue");
        cosDictionary.setItem(key, value);

        // Act
        String result = cosDictionary.getNameAsString(key);

        // Assert
        assertEquals("ExpectedStringValue", result, "The returned string should match the expected value from COSString.");
    }

    @Test
    void testGetNameAsString_WithNonExistentKey() {
        // Arrange
        COSName nonExistentKey = COSName.getPDFName("NonExistentKey");

        // Act
        String result = cosDictionary.getNameAsString(nonExistentKey);

        // Assert
        assertNull(result, "The result should be null for a non-existent key.");
    }

    @Test
    void testGetNameAsString_WithDifferentType() {
        // Arrange
        COSName key = COSName.getPDFName("DifferentTypeKey");
        // Use a COSObject instead of COSInteger to avoid private constructor issue
        COSObject value = new COSObject(); // Assuming COSObject is a valid type
        cosDictionary.setItem(key, value);

        // Act
        String result = cosDictionary.getNameAsString(key);

        // Assert
        assertNull(result, "The result should be null when the value is not a COSName or COSString.");
    }
}