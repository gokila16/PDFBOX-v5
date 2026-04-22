package org.apache.pdfbox.cos;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class COSDictionary_getDictionaryObject_Test {

    @Test
    void testGetDictionaryObject_WithFirstKeyPresent_ReturnsValue() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName firstKey = COSName.getPDFName("FirstKey");
        COSBase expectedValue = new COSString("ExpectedValue");
        cosDictionary.setItem(firstKey, expectedValue);

        // Act
        COSBase actualValue = cosDictionary.getDictionaryObject(firstKey, null);

        // Assert
        assertEquals(expectedValue, actualValue, "The value returned should match the expected value for the first key.");
    }

    @Test
    void testGetDictionaryObject_WithSecondKeyPresent_ReturnsValue() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName firstKey = COSName.getPDFName("FirstKey");
        COSName secondKey = COSName.getPDFName("SecondKey");
        COSBase expectedValue = new COSString("ExpectedValue");
        cosDictionary.setItem(secondKey, expectedValue);

        // Act
        COSBase actualValue = cosDictionary.getDictionaryObject(firstKey, secondKey);

        // Assert
        assertEquals(expectedValue, actualValue, "The value returned should match the expected value for the second key.");
    }

    @Test
    void testGetDictionaryObject_WithBothKeysAbsent_ReturnsNull() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName firstKey = COSName.getPDFName("FirstKey");
        COSName secondKey = COSName.getPDFName("SecondKey");

        // Act
        COSBase actualValue = cosDictionary.getDictionaryObject(firstKey, secondKey);

        // Assert
        assertNull(actualValue, "The value returned should be null when both keys are absent.");
    }

    @Test
    void testGetDictionaryObject_WithFirstKeyNull_ReturnsSecondKeyValue() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();
        COSName secondKey = COSName.getPDFName("SecondKey");
        COSBase expectedValue = new COSString("ExpectedValue");
        cosDictionary.setItem(secondKey, expectedValue);

        // Act
        COSBase actualValue = cosDictionary.getDictionaryObject(null, secondKey);

        // Assert
        assertEquals(expectedValue, actualValue, "The value returned should match the expected value for the second key when the first key is null.");
    }

    @Test
    void testGetDictionaryObject_WithFirstKeyNullAndSecondKeyNull_ReturnsNull() {
        // Arrange
        COSDictionary cosDictionary = new COSDictionary();

        // Act
        COSBase actualValue = cosDictionary.getDictionaryObject(null, null);

        // Assert
        assertNull(actualValue, "The value returned should be null when both keys are null.");
    }
}