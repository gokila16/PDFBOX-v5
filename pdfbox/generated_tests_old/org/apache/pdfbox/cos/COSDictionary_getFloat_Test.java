package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionary_getFloat_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = mock(COSDictionary.class);
    }

    @Test
    void testGetFloat_ReturnsDefaultValue_WhenKeyIsNotPresent() {
        // Arrange
        COSName key = COSName.getPDFName("nonExistentKey");
        float defaultValue = 3.14f;

        when(cosDictionary.getDictionaryObject(key)).thenReturn(null);

        // Act
        float result = cosDictionary.getFloat(key, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "Expected the result to be the default value when the key is not present.");
    }

    @Test
    void testGetFloat_ReturnsFloatValue_WhenKeyIsPresent() {
        // Arrange
        COSName key = COSName.getPDFName("existingKey");
        float expectedValue = 2.71f;
        COSNumber cosNumber = mock(COSNumber.class);

        when(cosDictionary.getDictionaryObject(key)).thenReturn(cosNumber);
        when(cosNumber.floatValue()).thenReturn(expectedValue);

        // Act
        float result = cosDictionary.getFloat(key, 0.0f);

        // Assert
        assertEquals(expectedValue, result, "Expected the result to be the float value from the dictionary.");
    }

    @Test
    void testGetFloat_ReturnsDefaultValue_WhenKeyIsPresentButNotFloat() {
        // Arrange
        COSName key = COSName.getPDFName("keyNotFloat");
        float defaultValue = 1.23f;
        COSBase nonFloatObject = mock(COSBase.class); // Not a COSNumber

        when(cosDictionary.getDictionaryObject(key)).thenReturn(nonFloatObject);

        // Act
        float result = cosDictionary.getFloat(key, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "Expected the result to be the default value when the object is not a COSNumber.");
    }
}