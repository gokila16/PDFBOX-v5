package org.apache.pdfbox.cos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionary_getLong_Test {

    private COSDictionary cosDictionary;

    @BeforeEach
    void setUp() {
        cosDictionary = mock(COSDictionary.class);
    }

    @Test
    void testGetLong_ReturnsDefaultValue_WhenKeyIsNotPresent() {
        // Arrange
        COSName key = COSName.getPDFName("nonExistentKey");
        long defaultValue = 42L;
        when(cosDictionary.getDictionaryObject(key)).thenReturn(null); // Simulate key not present

        // Act
        long result = cosDictionary.getLong(key, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "Expected to return the default value when key is not present.");
    }

    @Test
    void testGetLong_ReturnsLongValue_WhenKeyIsPresent() {
        // Arrange
        COSName key = COSName.getPDFName("existingKey");
        long expectedValue = 100L;
        COSNumber cosNumber = mock(COSNumber.class);
        when(cosNumber.longValue()).thenReturn(expectedValue);
        when(cosDictionary.getDictionaryObject(key)).thenReturn(cosNumber); // Simulate key present

        // Act
        long result = cosDictionary.getLong(key, 0L);

        // Assert
        assertEquals(expectedValue, result, "Expected to return the long value from the dictionary.");
    }

    @Test
    void testGetLong_ReturnsDefaultValue_WhenKeyIsNull() {
        // Arrange
        COSName key = COSName.getPDFName("nullKey");
        long defaultValue = 99L;
        when(cosDictionary.getDictionaryObject(key)).thenReturn(null); // Simulate key's value is null

        // Act
        long result = cosDictionary.getLong(key, defaultValue);

        // Assert
        assertEquals(defaultValue, result, "Expected to return the default value when the key's value is null.");
    }
}